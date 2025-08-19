package kotlin.jvm.internal;

import X.C0RZI;
import X.C1319610kKq;
import X.C1319820kLB;
import X.C1322930kQC;
import X.C1338020koX;
import X.C1338160kol;
import X.C2242301Cin;
import X.C2242841Cjf;
import X.C2268221DjV;
import X.C418520GMl;
import X.C432050Gq8;
import X.C559490LqC;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.album.AvAlbumConfig;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailDefaultPresenter;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailScrollListPresenter;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.VideoService_extension;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.services.external.ui.IEditService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.PoiConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.ReshootConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerDownloadConfig;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.router.AVRouterIntentParse;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash.detail.FlashMobDetailViewModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.base.TextExtra;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.SearchParams;
import com.ss.ugc.aweme.poi.POIModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes22.dex */
public class ALambdaS106S0400000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS106S0400000_28 aLambdaS106S0400000_28, Object obj) throws NumberFormatException, UnsupportedEncodingException {
        String queryParameter;
        String queryParameter2;
        Integer intOrNull;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        String queryParameter10;
        String queryParameter11;
        String queryParameter12;
        Integer intOrNull2;
        String queryParameter13;
        String queryParameter14;
        String queryParameter15;
        String queryParameter16;
        String queryParameter17;
        String queryParameter18;
        Integer intOrNull3;
        String queryParameter19;
        String queryParameter20;
        String queryParameter21;
        String queryParameter22;
        String queryParameter23;
        Integer intOrNull4;
        MainShootBizData mainShoot = (MainShootBizData) obj;
        Intrinsics.checkNotNullParameter(mainShoot, "$this$mainShoot");
        String queryParameter24 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("uid");
        String queryParameter25 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("nickname");
        if (queryParameter24 != null && queryParameter24.length() != 0 && queryParameter25 != null && queryParameter25.length() != 0) {
            mainShoot.setMentionUser(new Pair<>(queryParameter24, queryParameter25));
        }
        if (C0RZI.LIZ()) {
            mainShoot.setRecreateRecordPage(Boolean.TRUE);
        }
        Set set = (Set) aLambdaS106S0400000_28.l1;
        if (set != null && !set.isEmpty()) {
            for (String str : (Set) aLambdaS106S0400000_28.l1) {
                if (str != null) {
                    int iIntValue = -1;
                    SearchParams searchParams = null;
                    Object obj2 = null;
                    InteractStickerStruct interactStickerStruct = null;
                    switch (str.hashCode()) {
                        case -2116416774:
                            if (str.equals("track_params")) {
                                mainShoot.setTrackingParams(((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("track_params"));
                                break;
                            } else {
                                break;
                            }
                        case -1775049856:
                            if (str.equals("original_gid_distance")) {
                                String queryParameter26 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("original_gid_distance");
                                if (queryParameter26 != null && (intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter26)) != null) {
                                    iIntValue = intOrNull4.intValue();
                                }
                                mainShoot.setOriginalGidDistance(iIntValue);
                                break;
                            } else {
                                break;
                            }
                        case -1684513784:
                            if (!str.equals("translation_type") || (queryParameter23 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("translation_type")) == null) {
                                break;
                            } else {
                                try {
                                    mainShoot.setTranslationType(Integer.valueOf(Integer.parseInt(queryParameter23)));
                                    break;
                                } catch (NumberFormatException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ro.AVRouterIntentParse$resolveCommonParamsWithShootWay$1$1$6", "inv1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                    break;
                                }
                            }
                        case -1538418218:
                            if (str.equals("not_add_hash_sticker")) {
                                ((CreationParamsConfig) aLambdaS106S0400000_28.l0).setForceNotDisplayHashSticker(StringsKt__StringsJVMKt.equals("true", ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter(str), true) || Intrinsics.areEqual(ProfileManager.VERSION, ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter(str)));
                                break;
                            } else {
                                break;
                            }
                        case -1367751899:
                            if (!str.equals("camera") || (queryParameter22 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("camera")) == null) {
                                break;
                            } else {
                                try {
                                    mainShoot.setCameraComposer((CameraComposer) new Gson().fromJson(URLDecoder.decode(queryParameter22, "UTF-8"), CameraComposer.class));
                                    break;
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ro.AVRouterIntentParse$resolveCommonParamsWithShootWay$1$1$6", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("camera: ");
                                    sb.append(URLDecoder.decode(queryParameter22, "UTF-8"));
                                    sb.append(", ");
                                    sb.append(Log.getStackTraceString(e2));
                                    StringBuilderCache.release(sb);
                                    break;
                                }
                            }
                            break;
                        case -1166205093:
                            if (str.equals("lynx_debug_url")) {
                                mainShoot.setLynxDebugUrl(((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("lynx_debug_url"));
                                break;
                            } else {
                                break;
                            }
                        case -1146105769:
                            if (!str.equals("mv_page_style") || (queryParameter21 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("mv_page_style")) == null) {
                                break;
                            } else {
                                try {
                                    Integer numValueOf = Integer.valueOf(queryParameter21);
                                    Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
                                    iIntValue = numValueOf.intValue();
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.ro.AVRouterIntentParse$resolveCommonParamsWithShootWay$1$1$6", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                mainShoot.setMvTemplateStyleType(iIntValue);
                                break;
                            }
                            break;
                        case -1030713463:
                            if (str.equals("is_quick_flash")) {
                                Uri uri = (Uri) aLambdaS106S0400000_28.l2;
                                if (C432050Gq8.LIZJ(uri.getQueryParameter("is_quick_flash"))) {
                                    try {
                                        ArrayList arrayList = (ArrayList) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(uri.getQueryParameter("sync_stickers"), new TypeToken<ArrayList<InteractStickerStruct>>() { // from class: X.0Ff4
                                        }.getType());
                                        if (arrayList != null) {
                                            Iterator it = arrayList.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    Object next = it.next();
                                                    if (((InteractStickerStruct) next).getType() == 24) {
                                                        obj2 = next;
                                                    }
                                                }
                                            }
                                            interactStickerStruct = (InteractStickerStruct) obj2;
                                        }
                                        AVRouterIntentParse.LJFF(uri, mainShoot, interactStickerStruct);
                                        CreativeMonitorExperiment.LJII("quick_flash_schema_jump", AFLambdaS371S0000000_16.get$arr$(238));
                                        break;
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ro.avr", "pafla1mp", "java/lang/Throwable", ProfileManager.VERSION);
                                        CreativeMonitorExperiment.LJII("quick_flash_schema_jump", new ALambdaS912S0100000_28(uri, 356));
                                        C418520GMl c418520GMl = C418520GMl.LIZIZ;
                                        ToolsLogUtil.e(c418520GMl, "Parse flash mob error: " + th.getMessage());
                                        ToolsLogUtil.e(c418520GMl, "Uri: " + uri);
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case -982768848:
                            if (str.equals("poi_id")) {
                                String queryParameter27 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("poi_id");
                                String queryParameter28 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("poi_name");
                                if (!C432050Gq8.LIZJ(queryParameter27) || !C432050Gq8.LIZJ(queryParameter28)) {
                                    break;
                                } else {
                                    POIModel pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
                                    pOIModel.setSelectPoiId(queryParameter27);
                                    pOIModel.setSelectPoiName(queryParameter28);
                                    mainShoot.setPoiSticker(new PoiConfig(pOIModel, null, null));
                                    break;
                                }
                            } else {
                                break;
                            }
                        case -917278645:
                            if (str.equals("activity_id")) {
                                mainShoot.setActivityId(((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("activity_id"));
                                break;
                            } else {
                                break;
                            }
                        case -417293943:
                            if (str.equals("original_group_id")) {
                                mainShoot.setOriginalGroupId(((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("original_group_id"));
                                break;
                            } else {
                                break;
                            }
                        case -277665835:
                            if (!str.equals("from_special_plus") || (queryParameter20 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("from_special_plus")) == null || !(!TextUtils.isEmpty(queryParameter20))) {
                                break;
                            } else {
                                ((BizDataDsl) aLambdaS106S0400000_28.l3).setFromSpecialPlus(Boolean.valueOf(TextUtils.equals(ProfileManager.VERSION, queryParameter20)));
                                mainShoot.setTranslationType(3);
                                break;
                            }
                            break;
                        case -235365105:
                            if (!str.equals("publish") || (queryParameter19 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("publish")) == null) {
                                break;
                            } else {
                                try {
                                    String strDecode = URLDecoder.decode(queryParameter19, "UTF-8");
                                    GsonBuilder gsonBuilder = new GsonBuilder();
                                    gsonBuilder.registerTypeAdapter(TextExtra.class, new JsonDeserializer<TextExtra>() { // from class: com.ss.android.ugc.aweme.shortvideo.router.AVRouterIntentParse$resolveCommonParamsWithShootWay$1$1$6$31$gson$1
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
                                                java.lang.String r3 = "c.s.a.u.aw.sho.ro.AVRouterIntentParse$resolveCommonParamsWithShootWay$1$1$6$31$gson$1"
                                                java.lang.String r2 = "des2"
                                                java.lang.String r1 = "java/lang/Exception"
                                                java.lang.String r0 = "1"
                                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                                                return r5
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.router.AVRouterIntentParse$resolveCommonParamsWithShootWay$1$1$6$31$gson$1.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
                                        }
                                    });
                                    mainShoot.setPublishComposer((PublishComposer) gsonBuilder.create().fromJson(strDecode, PublishComposer.class));
                                    break;
                                } catch (Exception e4) {
                                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.ro.AVRouterIntentParse$resolveCommonParamsWithShootWay$1$1$6", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("publish: ");
                                    sb2.append(URLDecoder.decode(queryParameter19, "UTF-8"));
                                    sb2.append(", ");
                                    sb2.append(Log.getStackTraceString(e4));
                                    StringBuilderCache.release(sb2);
                                    break;
                                }
                            }
                        case -113210593:
                            if (str.equals("edit_page_button_style")) {
                                String queryParameter29 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter(str);
                                mainShoot.setEditPageButtonStyle((queryParameter29 == null || (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter29)) == null) ? 0 : intOrNull3.intValue());
                                break;
                            } else {
                                break;
                            }
                            break;
                        case -97146051:
                            if (!str.equals("bizdata") || (queryParameter18 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("bizdata")) == null) {
                                break;
                            } else {
                                try {
                                    mainShoot.setBizData((BizData) new Gson().fromJson(URLDecoder.decode(queryParameter18, "UTF-8"), BizData.class));
                                    break;
                                } catch (Exception e5) {
                                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sho.ro.AVRouterIntentParse$resolveCommonParamsWithShootWay$1$1$6", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("bizdata: ");
                                    sb3.append(URLDecoder.decode(queryParameter18, "UTF-8"));
                                    sb3.append(", ");
                                    sb3.append(Log.getStackTraceString(e5));
                                    StringBuilderCache.release(sb3);
                                    break;
                                }
                            }
                        case -40335985:
                            if (str.equals("auto_shoot")) {
                                mainShoot.setAutoStartRecording(Boolean.valueOf(((Uri) aLambdaS106S0400000_28.l2).getBooleanQueryParameter(str, false)));
                                break;
                            } else {
                                break;
                            }
                        case 3108362:
                            if (!str.equals("edit") || (queryParameter17 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("edit")) == null) {
                                break;
                            } else {
                                try {
                                    mainShoot.setEditComposer((VideoComposer) new Gson().fromJson(URLDecoder.decode(queryParameter17, "UTF-8"), VideoComposer.class));
                                    break;
                                } catch (Exception e6) {
                                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.sho.ro.AVRouterIntentParse$resolveCommonParamsWithShootWay$1$1$6", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("edit: ");
                                    sb4.append(URLDecoder.decode(queryParameter17, "UTF-8"));
                                    sb4.append(", ");
                                    sb4.append(Log.getStackTraceString(e6));
                                    StringBuilderCache.release(sb4);
                                    break;
                                }
                            }
                            break;
                        case 56664555:
                            if (!str.equals("present_album") || (queryParameter16 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("present_album")) == null) {
                                break;
                            } else {
                                try {
                                    Integer numValueOf2 = Integer.valueOf(queryParameter16);
                                    Intrinsics.checkNotNullExpressionValue(numValueOf2, "valueOf(...)");
                                    iIntValue = numValueOf2.intValue();
                                } catch (Exception e7) {
                                    CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.sho.ro.AVRouterIntentParse$resolveCommonParamsWithShootWay$1$1$6", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                mainShoot.setPresentAlbum(Integer.valueOf(iIntValue));
                                break;
                            }
                        case 104273777:
                            if (!str.equals("mv_id") || (queryParameter15 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("mv_id")) == null) {
                                break;
                            } else {
                                mainShoot.setMvStickerId(queryParameter15);
                                break;
                            }
                            break;
                        case 110546223:
                            if (str.equals(MiPushMessage.KEY_TOPIC)) {
                                mainShoot.setTopic(((Uri) aLambdaS106S0400000_28.l2).getQueryParameter(MiPushMessage.KEY_TOPIC));
                                break;
                            } else {
                                break;
                            }
                        case 164216614:
                            if (!str.equals("from_special_plus_v2") || (queryParameter14 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("from_special_plus_v2")) == null) {
                                break;
                            } else {
                                mainShoot.setFromSpecialPlusV2(Boolean.valueOf(Intrinsics.areEqual(ProfileManager.VERSION, queryParameter14)));
                                mainShoot.setTranslationType(3);
                                break;
                            }
                        case 165791940:
                            if (!str.equals("extra_publish_tag_names") || (queryParameter13 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("extra_publish_tag_names")) == null) {
                                break;
                            } else {
                                mainShoot.setExtraPublishTagNames(queryParameter13);
                                break;
                            }
                            break;
                        case 205704779:
                            if (str.equals("new_mention")) {
                                CreationParamsConfig creationParamsConfig = (CreationParamsConfig) aLambdaS106S0400000_28.l0;
                                String queryParameter30 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter(str);
                                creationParamsConfig.setNewMention((queryParameter30 == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter30)) == null || intOrNull2.intValue() != 1) ? false : true);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case 265693298:
                            if (!str.equals("bottom_tab_only_show") || (queryParameter12 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("bottom_tab_only_show")) == null) {
                                break;
                            } else {
                                mainShoot.setBottomTabOnlyShow(queryParameter12);
                                break;
                            }
                            break;
                        case 506361563:
                            if (!str.equals("group_id") || (queryParameter11 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("group_id")) == null) {
                                break;
                            } else {
                                mainShoot.setGroupId(queryParameter11);
                                break;
                            }
                        case 735106818:
                            if (str.equals("sticker_pannel_show")) {
                                mainShoot.setShowStickerPanel(((Uri) aLambdaS106S0400000_28.l2).getBooleanQueryParameter("sticker_pannel_show", false));
                                break;
                            } else {
                                break;
                            }
                        case 744337441:
                            if (!str.equals("prop_search_params") || (queryParameter10 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("prop_search_params")) == null) {
                                break;
                            } else {
                                mainShoot.setPropSearchParams(queryParameter10);
                                break;
                            }
                        case 747541373:
                            if (str.equals("extra_info")) {
                                mainShoot.setExtraInfo(((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("extra_info"));
                                break;
                            } else {
                                break;
                            }
                        case 871655009:
                            if (!str.equals("clue_id") || (queryParameter9 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("clue_id")) == null) {
                                break;
                            } else {
                                mainShoot.setClueId(queryParameter9);
                                break;
                            }
                            break;
                        case 1033782417:
                            if (str.equals("open_album_only")) {
                                boolean booleanQueryParameter = ((Uri) aLambdaS106S0400000_28.l2).getBooleanQueryParameter("open_album_only", false);
                                Uri uri2 = (Uri) aLambdaS106S0400000_28.l2;
                                mainShoot.setOnlyOpenAlbum(Boolean.valueOf(booleanQueryParameter));
                                AvAlbumConfig avAlbumConfig = new AvAlbumConfig();
                                String queryParameter31 = uri2.getQueryParameter("tab_name");
                                if (queryParameter31 != null) {
                                    avAlbumConfig.setTabName(queryParameter31);
                                }
                                String queryParameter32 = uri2.getQueryParameter("tab_flag");
                                if (queryParameter32 != null) {
                                    avAlbumConfig.setTabFlag(queryParameter32);
                                }
                                String queryParameter33 = uri2.getQueryParameter("only_one_key_mv");
                                if (queryParameter33 != null) {
                                    avAlbumConfig.setOnlyOneKeyMv(ProfileManager.VERSION.equals(queryParameter33));
                                }
                                String queryParameter34 = uri2.getQueryParameter("force_image_mode");
                                if (queryParameter34 != null) {
                                    avAlbumConfig.setForceLandingImageMode(StringsKt__StringsJVMKt.equals("true", queryParameter34, true) || ProfileManager.VERSION.equals(queryParameter34));
                                }
                                String queryParameter35 = uri2.getQueryParameter("is_image_album");
                                if (queryParameter35 != null) {
                                    avAlbumConfig.setForceLandingImageMode(StringsKt__StringsJVMKt.equals("true", queryParameter35, true) || ProfileManager.VERSION.equals(queryParameter35));
                                }
                                String queryParameter36 = uri2.getQueryParameter("force_image_mode_can_switch_video");
                                if (queryParameter36 != null) {
                                    avAlbumConfig.setForceImageModeCanSwitchVideo(StringsKt__StringsJVMKt.equals("true", queryParameter36, true) || ProfileManager.VERSION.equals(queryParameter36));
                                }
                                String queryParameter37 = uri2.getQueryParameter("challenge_id");
                                if (queryParameter37 != null) {
                                    avAlbumConfig.setBindChallengeId(queryParameter37);
                                }
                                String queryParameter38 = uri2.getQueryParameter("music_id");
                                if (queryParameter38 != null) {
                                    avAlbumConfig.setMusicId(queryParameter38);
                                }
                                mainShoot.setAvAlbumConfig(avAlbumConfig);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case 1046359873:
                            if (str.equals("commerce_data_in_tools_line")) {
                                mainShoot.setCommerceModel(C2268221DjV.LIZ().getCommerceService().getCommerceModelFromSchema(Intrinsics.areEqual(((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("decode"), "0") ? ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter(str) : URLDecoder.decode(((Uri) aLambdaS106S0400000_28.l2).getQueryParameter(str))));
                                break;
                            } else {
                                break;
                            }
                        case 1093508708:
                            if (str.equals("last_group_id")) {
                                mainShoot.setLastGroupId(((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("last_group_id"));
                                break;
                            } else {
                                break;
                            }
                        case 1097162188:
                            if (!str.equals("reshoot") || (queryParameter8 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("reshoot")) == null) {
                                break;
                            } else {
                                Uri uri3 = (Uri) aLambdaS106S0400000_28.l2;
                                if (Intrinsics.areEqual(ProfileManager.VERSION, queryParameter8)) {
                                    mainShoot.setReshootConfig(new ReshootConfig(true, Boolean.valueOf(Intrinsics.areEqual(ProfileManager.VERSION, uri3.getQueryParameter("reshoot_clear")))));
                                    break;
                                } else {
                                    break;
                                }
                            }
                            break;
                        case 1099603663:
                            if (!str.equals("hotspot") || (queryParameter7 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("hotspot")) == null) {
                                break;
                            } else {
                                mainShoot.setContributionHotSpot(queryParameter7);
                                break;
                            }
                            break;
                        case 1313495743:
                            if (str.equals("task_token")) {
                                mainShoot.setTaskToken(((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("task_token"));
                                break;
                            } else {
                                break;
                            }
                        case 1322824615:
                            if (!str.equals("prefered_pick_btn_title") || (queryParameter6 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("prefered_pick_btn_title")) == null) {
                                break;
                            } else {
                                mainShoot.setPreferedPickBtnTitle(queryParameter6);
                                break;
                            }
                            break;
                        case 1364878333:
                            if (!str.equals("search_params") || (queryParameter5 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("search_params")) == null) {
                                break;
                            } else {
                                try {
                                    searchParams = (SearchParams) GsonUtil.fromJson(queryParameter5, SearchParams.class);
                                } catch (Exception e8) {
                                    CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.sho.ro.AVRouterIntentParse$resolveCommonParamsWithShootWay$1$1$6", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                mainShoot.setSearchParams(searchParams);
                                break;
                            }
                        case 1405093848:
                            if (str.equals("show_effect_panel")) {
                                mainShoot.setShowEffectPanel(Boolean.valueOf(((Uri) aLambdaS106S0400000_28.l2).getBooleanQueryParameter("show_effect_panel", false)));
                                break;
                            } else {
                                break;
                            }
                        case 1482657263:
                            if (!str.equals("activity_task_token") || (queryParameter4 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("activity_task_token")) == null) {
                                break;
                            } else {
                                mainShoot.setActivityTaskToken(queryParameter4);
                                break;
                            }
                            break;
                        case 1609518091:
                            if (!str.equals("diary_activity") || (queryParameter3 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("diary_activity")) == null) {
                                break;
                            } else {
                                mainShoot.setDiaryActivity(queryParameter3);
                                break;
                            }
                            break;
                        case 1650887245:
                            if (str.equals("display_hashtag_sticker")) {
                                CreationParamsConfig creationParamsConfig2 = (CreationParamsConfig) aLambdaS106S0400000_28.l0;
                                String queryParameter39 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter(str);
                                creationParamsConfig2.setShouldDisplayHashSticker((queryParameter39 == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter39)) == null || intOrNull.intValue() != 1) ? false : true);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case 1681860737:
                            if (str.equals("last_gid_id")) {
                                mainShoot.setLastGidId(((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("last_gid_id"));
                                break;
                            } else {
                                break;
                            }
                        case 1875586238:
                            if (!str.equals("mv_show_collect") || (queryParameter2 = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("mv_show_collect")) == null) {
                                break;
                            } else {
                                Integer intOrNull5 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter2);
                                mainShoot.setMvShowCollectBtn(intOrNull5 != null && intOrNull5.intValue() == 1);
                                break;
                            }
                        case 1906211456:
                            if (!str.equals("music_origin") || (queryParameter = ((Uri) aLambdaS106S0400000_28.l2).getQueryParameter("music_origin")) == null) {
                                break;
                            } else {
                                mainShoot.setMusicOrigin(queryParameter);
                                break;
                            }
                            break;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS106S0400000_28 aLambdaS106S0400000_28, Object obj) {
        final Continuation continuation = (Continuation) obj;
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        ((StickerDownloadConfig) aLambdaS106S0400000_28.l3).setOnFail(new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion$navToMv$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                num.intValue();
                Continuation<Boolean> continuation2 = continuation;
                Boolean bool = Boolean.FALSE;
                Result.m1866constructorimpl(bool);
                continuation2.resumeWith(bool);
                return Unit.INSTANCE;
            }
        });
        ((StickerDownloadConfig) aLambdaS106S0400000_28.l3).setOnSuccess(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion$navToMv$2$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Continuation<Boolean> continuation2 = continuation;
                Boolean bool = Boolean.TRUE;
                Result.m1866constructorimpl(bool);
                continuation2.resumeWith(bool);
                return Unit.INSTANCE;
            }
        });
        ((AsyncAVService) aLambdaS106S0400000_28.l2).uiService().recordService().startRecordMV((Activity) aLambdaS106S0400000_28.l0, (RecordConfig) aLambdaS106S0400000_28.l1, (StickerDownloadConfig) aLambdaS106S0400000_28.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS106S0400000_28 aLambdaS106S0400000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS106S0400000_28.l0;
        final EditConfig.Builder builder = (EditConfig.Builder) aLambdaS106S0400000_28.l1;
        final MicroAppModel microAppModel = (MicroAppModel) aLambdaS106S0400000_28.l2;
        final BaseLibDependImpl baseLibDependImpl = (BaseLibDependImpl) aLambdaS106S0400000_28.l3;
        execute.asyncService(activity, "record_screen", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl$videoCut$1$a
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) throws JSONException {
                Intrinsics.checkNotNullParameter(service, "service");
                try {
                    IEditService iEditServiceEditService = service.uiService().editService();
                    Activity activity2 = activity;
                    EditConfig editConfigBuild = builder.build();
                    BaseLibDependImpl baseLibDependImpl2 = baseLibDependImpl;
                    MicroAppModel microAppModel2 = microAppModel;
                    String creationId = editConfigBuild.getCreationId();
                    String enterFrom = editConfigBuild.getEnterFrom();
                    String shootway = editConfigBuild.getShootway();
                    Intrinsics.checkNotNull(microAppModel2);
                    baseLibDependImpl2.getClass();
                    BaseLibDependImpl.LJIIJ(creationId, enterFrom, shootway, microAppModel2);
                    BaseLibDependImpl.LJIIJJI(editConfigBuild.getCreationId(), editConfigBuild.getEnterFrom(), editConfigBuild.getShootway(), microAppModel2);
                    VideoService_extension.startEdit(iEditServiceEditService, activity2, editConfigBuild, new OfgAppIdToken(ClientKey.MicroApp, microAppModel.getAppId()));
                } catch (OfgException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.BaseLibDependImpl$videoCut$1$1", "olo", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                    if (!activity.isFinishing()) {
                        activity.finish();
                    }
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS106S0400000_28 aLambdaS106S0400000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS106S0400000_28.l0;
        final RecordConfig.Builder builder = (RecordConfig.Builder) aLambdaS106S0400000_28.l1;
        final MicroAppModel microAppModel = (MicroAppModel) aLambdaS106S0400000_28.l2;
        final BaseLibDependImpl baseLibDependImpl = (BaseLibDependImpl) aLambdaS106S0400000_28.l3;
        execute.asyncService(activity, "mp_record", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl$videoRecordAfterLogin$1$a
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                try {
                    if (!activity.isFinishing()) {
                        activity.finish();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.BaseLibDependImpl$videoRecordAfterLogin$1$1", "ofai", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                try {
                    if (!activity.isFinishing()) {
                        activity.finish();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.BaseLibDependImpl$videoRecordAfterLogin$1$1", "onOK", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) throws JSONException {
                Intrinsics.checkNotNullParameter(service, "service");
                try {
                    IRecordService iRecordServiceRecordService = service.uiService().recordService();
                    Activity activity2 = activity;
                    RecordConfig recordConfigBuild = builder.build();
                    BaseLibDependImpl baseLibDependImpl2 = baseLibDependImpl;
                    MicroAppModel microAppModel2 = microAppModel;
                    String creationId = recordConfigBuild.getCreationId();
                    String enterFrom = recordConfigBuild.getEnterFrom();
                    String shootway = recordConfigBuild.getShootway();
                    Intrinsics.checkNotNull(microAppModel2);
                    baseLibDependImpl2.getClass();
                    BaseLibDependImpl.LJIIJ(creationId, enterFrom, shootway, microAppModel2);
                    BaseLibDependImpl.LJIIJJI(recordConfigBuild.getCreationId(), recordConfigBuild.getEnterFrom(), recordConfigBuild.getShootway(), microAppModel2);
                    VideoService_extension.startRecord(iRecordServiceRecordService, activity2, recordConfigBuild, new OfgAppIdToken(ClientKey.MicroApp, microAppModel.getAppId()));
                } catch (OfgException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.BaseLibDependImpl$videoRecordAfterLogin$1$1", "olo", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                    if (!activity.isFinishing()) {
                        activity.finish();
                    }
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS106S0400000_28 aLambdaS106S0400000_28, Object obj) {
        String uid;
        long jLongValue = ((Number) obj).longValue();
        if (jLongValue > 0) {
            ((C2242841Cjf) aLambdaS106S0400000_28.l2).LJIIJ();
            C1322930kQC.LJ((C2242841Cjf) aLambdaS106S0400000_28.l2, (C2242301Cin) aLambdaS106S0400000_28.l3, (DuxTextView) aLambdaS106S0400000_28.l0);
            User user = ((C2242301Cin) aLambdaS106S0400000_28.l3).getUser();
            String curUserId = null;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "flame_notification_message_inner_message");
            eventMapBuilderNewBuilder.appendParam("enter_way", "send_back");
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null) {
                curUserId = iAccountUserServiceUserService.getCurUserId();
            }
            eventMapBuilderNewBuilder.appendParam("user_id", curUserId);
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
            eventMapBuilderNewBuilder.appendParam("flame_cnt", jLongValue);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("flame_gift_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.delegate.FlameNoticeOptDelegate", "com.ss.android.ugc.aweme.socialnotice.view.delegate.FlameNoticeOptDelegate", "logFlameGiftSucEvent", "(Ljava/lang/String;J)V", "0");
        }
        ((Ref.BooleanRef) aLambdaS106S0400000_28.l1).element = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS106S0400000_28 aLambdaS106S0400000_28, Object obj) {
        String str;
        LiveData liveData;
        LiveData liveData2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(((FlashMobDetailCommonData) aLambdaS106S0400000_28.l0).getConfigRightButtonSchema())) {
            SmartRouter.buildRoute(((AbsFlashMobDetailBottomSheet) aLambdaS106S0400000_28.l2).getContext(), C1338160kol.LIZIZ.LIZIZ((FlashMobDetailCommonData) aLambdaS106S0400000_28.l0)).open();
        } else {
            FlashMobDetailViewModel detailModelImpl$follow_shot_impl_release = ((FlashMobDetailBottomSheet) ((AbsFlashMobDetailBottomSheet) aLambdaS106S0400000_28.l2)).getDetailModelImpl$follow_shot_impl_release();
            String str2 = null;
            if (detailModelImpl$follow_shot_impl_release != null && (liveData2 = (LiveData) detailModelImpl$follow_shot_impl_release.n.getValue()) != null) {
                str = (String) liveData2.getValue();
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                FlashMobDetailViewModel detailModelImpl$follow_shot_impl_release2 = ((FlashMobDetailBottomSheet) ((AbsFlashMobDetailBottomSheet) aLambdaS106S0400000_28.l2)).getDetailModelImpl$follow_shot_impl_release();
                if (detailModelImpl$follow_shot_impl_release2 != null && (liveData = (LiveData) detailModelImpl$follow_shot_impl_release2.n.getValue()) != null) {
                    str2 = (String) liveData.getValue();
                }
                SmartRouter.buildRoute(((AbsFlashMobDetailBottomSheet) aLambdaS106S0400000_28.l2).getContext(), C1338020koX.LIZIZ(str2, (FlashMobDetailCommonData) aLambdaS106S0400000_28.l0)).open();
            } else {
                FlashMobDetailDefaultPresenter flashMobDetailDefaultPresenter = (FlashMobDetailDefaultPresenter) aLambdaS106S0400000_28.l3;
                InteractStickerStruct interactStickerStruct = (InteractStickerStruct) aLambdaS106S0400000_28.l1;
                FlashMobDetailCommonData flashMobDetailCommonData = (FlashMobDetailCommonData) aLambdaS106S0400000_28.l0;
                flashMobDetailDefaultPresenter.getClass();
                FlashMobDetailDefaultPresenter.LIZJ(interactStickerStruct, flashMobDetailCommonData);
                C559490LqC.LIZIZ(10L);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x019e A[PHI: r7
      0x019e: PHI (r7v3 com.ss.android.ugc.aweme.discover.model.HotSearchItem) = 
      (r7v2 com.ss.android.ugc.aweme.discover.model.HotSearchItem)
      (r7v7 com.ss.android.ugc.aweme.discover.model.HotSearchItem)
     binds: [B:78:0x0175, B:85:0x019c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS106S0400000_28 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS106S0400000_28.invoke$2(kotlin.jvm.internal.ALambdaS106S0400000_28, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S0400000_28(C2242841Cjf c2242841Cjf, C2242301Cin c2242301Cin, DuxTextView duxTextView, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l2 = c2242841Cjf;
        this.l3 = c2242301Cin;
        this.l0 = duxTextView;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS106S0400000_28(Uri uri, Uri uri2, Set<String> set, CreationParamsConfig creationParamsConfig, BizDataDsl bizDataDsl) {
        super(1);
        this.$t = bizDataDsl;
        this.l2 = uri;
        this.l1 = uri2;
        this.l0 = set;
        this.l3 = creationParamsConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S0400000_28(Activity activity, EditConfig.Builder builder, MicroAppModel microAppModel, BaseLibDependImpl baseLibDependImpl, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = builder;
        this.l2 = microAppModel;
        this.l3 = baseLibDependImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S0400000_28(StickerDownloadConfig stickerDownloadConfig, AsyncAVService asyncAVService, Activity activity, RecordConfig recordConfig, int i) {
        super(1);
        this.$t = i;
        this.l3 = stickerDownloadConfig;
        this.l2 = asyncAVService;
        this.l0 = activity;
        this.l1 = recordConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S0400000_28(FlashMobDetailCommonData flashMobDetailCommonData, AbsFlashMobDetailBottomSheet absFlashMobDetailBottomSheet, FlashMobDetailDefaultPresenter flashMobDetailDefaultPresenter, InteractStickerStruct interactStickerStruct, int i) {
        super(1);
        this.$t = i;
        this.l0 = flashMobDetailCommonData;
        this.l2 = absFlashMobDetailBottomSheet;
        this.l3 = flashMobDetailDefaultPresenter;
        this.l1 = interactStickerStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S0400000_28(Activity activity, RecordConfig.Builder builder, MicroAppModel microAppModel, BaseLibDependImpl baseLibDependImpl, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = builder;
        this.l2 = microAppModel;
        this.l3 = baseLibDependImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S0400000_28(C1319820kLB c1319820kLB, HotSpotDetailScrollListPresenter hotSpotDetailScrollListPresenter, HotSpotMainViewModel hotSpotMainViewModel, C1319610kKq c1319610kKq, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1319820kLB;
        this.l3 = hotSpotDetailScrollListPresenter;
        this.l2 = hotSpotMainViewModel;
        this.l1 = c1319610kKq;
    }
}

package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.AnonymousClass0958;
import X.C1229410hzM;
import X.C1502605nh;
import X.C1561810qdU;
import X.C1690690tzM;
import X.C1700060uET;
import X.C19MP;
import X.C19ND;
import X.C19NJ;
import X.C19NM;
import X.C19NR;
import X.C19NX;
import X.C440190H7u;
import X.C8298035x;
import X.C931360aEd;
import X.InterfaceC1502805nj;
import X.InterfaceC1659530tB6;
import Y.ACallableS431S0100000_44;
import Y.AConsumerS131S0100000_44;
import Y.AObserverS235S0100000_1;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.constants.CommonConstants;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.diversion.api.IDiversionAppService;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomBarMobHelper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.experiment.XiGuaRelatedVideoBarDiversionExperiment;
import com.ss.android.ugc.aweme.feed.experiment.XiguaDialogCancelableSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionCacheHelper;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionHelper;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaMiddleRelativeVideoHelper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_api.settings.TmaMpShowConfigSettings;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.RelatedVideoStruct;
import com.ss.ugc.aweme.XiguaRelatedBarStruct;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.http.GET;
import retrofit2.http.Query;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class FeedBottomXiGuaRelativeVideoPresenter extends FeedBottomBasePresenter implements C19MP, ByteXGenericLifecycleObserver {
    public static final Companion x = new Companion();
    public static final Keva y = Keva.getRepo("diversion_xg_repo");
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10029t;
    public C1700060uET u;
    public final String v = "bottom_bar";
    public final boolean w = true;

    public interface ReportReasonService {
        @GET("coyW")
        Observable<Object> report(@Query("zlink_as_api") String str, @Query("did") String str2, @Query("dy_did") String str3, @Query("dy_gid") String str4, @Query("dy_itemid") String str5, @Query("item_id") String str6, @Query("xg_gid") String str7, @Query("xg_uid") String str8, @Query("enter_from") String str9, @Query("ancestor_item_id") String str10, @Query("ancestor_enter_from") String str11, @Query("xigua_source") String str12);

        @GET("VnP1")
        Observable<Object> reportComment(@Query("zlink_as_api") String str, @Query("did") String str2, @Query("dy_did") String str3, @Query("dy_gid") String str4, @Query("dy_itemid") String str5, @Query("item_id") String str6, @Query("xg_gid") String str7, @Query("xg_uid") String str8, @Query("enter_from") String str9);
    }

    /* loaded from: classes13.dex */
    public interface UploadBoostParamsService {
        @GET("/aweme/related_video/jump_xigua/")
        Observable<Object> uploadJumpParam(@Query("jump_xigua") Integer num, @Query("device_id") String str);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onPause() {
        this.f10029t = true;
    }

    @Override // X.C19MP
    public final void LJIIIZ(int i, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final int LJJJJZ() {
        return R.color.__res_0x7f060095;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final boolean LJJJJLL() {
        return this.w;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final String LJJJJLI() {
        if (XiGuaRelatedVideoBarDiversionExperiment.LIZ()) {
            return "related_video";
        }
        return BottomBarName.RELATED_XIGUA.getNameValue();
    }

    public static final class Companion {
        public static String LJIIIIZZ() {
            int iLIZ = BottomBarDiversionController.LIZ(1);
            if (iLIZ != 1) {
                if (iLIZ != 2) {
                    return "always_ask";
                }
                return "open_xigua";
            }
            return "stay_aweme";
        }

        public static boolean LIZJ(XiguaRelatedBarStruct xiguaRelatedBarStruct) {
            if (xiguaRelatedBarStruct != null && xiguaRelatedBarStruct.openAppSchema != null) {
                return ThirdApkUtils.isAppInstall(C440190H7u.LIZ, "com.ss.android.article.video");
            }
            return false;
        }

        public static boolean LJIIL(XiguaRelatedBarStruct xiguaRelatedBarStruct) {
            String str;
            String str2 = null;
            if (xiguaRelatedBarStruct != null) {
                str = xiguaRelatedBarStruct.videoType;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "mvideo")) {
                if (xiguaRelatedBarStruct != null) {
                    str2 = xiguaRelatedBarStruct.videoType;
                }
                if (!Intrinsics.areEqual(str2, "mvideo_aweme")) {
                    return false;
                }
                return true;
            }
            return true;
        }

        public static String LJ(XiguaRelatedBarStruct xiguaRelatedBarStruct) {
            int i;
            int iLIZ;
            if (xiguaRelatedBarStruct != null) {
                i = xiguaRelatedBarStruct.type;
            } else {
                i = 0;
            }
            if (i == 1) {
                return "launch_xigua";
            }
            if ((i != 2 && i != 3 && i != 4) || (iLIZ = BottomBarDiversionController.LIZ(1)) == 1) {
                return "go_micro_app";
            }
            if (iLIZ == 2) {
                return "launch_xigua";
            }
            if (ThirdApkUtils.isAppInstall(C440190H7u.LIZ, "com.ss.android.article.video")) {
                return "popup";
            }
            return "miniapp";
        }

        public static String LJFF(XiguaRelatedBarStruct xiguaRelatedBarStruct) {
            int i;
            if (!ThirdApkUtils.isAppInstall(C440190H7u.LIZ, "com.ss.android.article.video") || xiguaRelatedBarStruct == null || (i = xiguaRelatedBarStruct.type) == 0) {
                return "native";
            }
            if (i != 2 && i != 3 && i != 4) {
                return "";
            }
            Lazy<Keva> lazy = XiGuaMiddleRelativeVideoHelper.LIZLLL;
            int i2 = C19ND.LIZIZ().getInt("xg_native_lv_diversion_enter_type", 0);
            if (i2 != 1) {
                if (i2 != 2) {
                    return "popup";
                }
                return "launch_xigua";
            }
            return "go_native";
        }

        public static String LJIIJ(XiguaRelatedBarStruct xiguaRelatedBarStruct) {
            Uri uri;
            String queryParameter;
            String str;
            if (xiguaRelatedBarStruct != null && (str = xiguaRelatedBarStruct.openAppSchema) != null) {
                uri = Uri.parse(str);
            } else {
                uri = null;
            }
            if (uri != null && (queryParameter = uri.getQueryParameter("log_pb")) != null) {
                try {
                    return new JSONObject(queryParameter).optString("xigua_source");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee256", "gxigrel3barso", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return null;
        }

        public static void LJIILL(boolean z) {
            UploadBoostParamsService uploadBoostParamsService = (UploadBoostParamsService) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.API_URL_PREFIX_API).create(UploadBoostParamsService.class);
            Integer numLJFF = C931360aEd.LJFF(Boolean.valueOf(z));
            String deviceId = DeviceRegisterManager.getDeviceId();
            Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
            uploadBoostParamsService.uploadJumpParam(numLJFF, deviceId).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.04ZI
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                }
            }, new AConsumerS131S0100000_44((Function1) AFLambdaS356S0000000_4.get$arr$(314), 47));
        }

        public static int LJI(RelatedVideoStruct relatedVideoStruct, XiguaRelatedBarStruct xiguaRelatedBarStruct) {
            Lazy<Keva> lazy = XiGuaMiddleRelativeVideoHelper.LIZLLL;
            Triple tripleLIZ = C19ND.LIZ(relatedVideoStruct, xiguaRelatedBarStruct);
            boolean zBooleanValue = ((Boolean) tripleLIZ.getFirst()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) tripleLIZ.getThird()).booleanValue();
            if (zBooleanValue) {
                return 0;
            }
            if (zBooleanValue2) {
                return XiGuaDiversionCacheHelper.LIZIZ();
            }
            return C19ND.LIZIZ().getInt("xg_native_lv_diversion_enter_type", 0);
        }

        public static JSONObject LJII(String str, String logPb) throws JSONException {
            Intrinsics.checkNotNullParameter(logPb, "logPb");
            JSONObject jSONObject = new JSONObject(Uri.decode(logPb));
            if (TextUtils.isEmpty(jSONObject.optString("enter_from"))) {
                jSONObject.put("enter_from", str);
            }
            if (TextUtils.isEmpty(jSONObject.optString("impr_type"))) {
                jSONObject.put("impr_type", "__aweme_related_bar__");
            }
            return jSONObject;
        }

        public static String LJIILJJIL(Context context, XiguaRelatedBarStruct xiguaRelatedBarStruct) {
            String str;
            String string;
            if (xiguaRelatedBarStruct != null && (str = xiguaRelatedBarStruct.title) != null) {
                StringBuilder sb = StringBuilderCache.get();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f111c8f);
                } else {
                    string = null;
                }
                sb.append(string);
                sb.append(' ');
                if (StringsKt__StringsJVMKt.startsWith$default(str, StringBuilderCache.release(sb), false, 2, null)) {
                    String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 2, 2, (Object) null), 1);
                    if (str2 != null) {
                        return str2;
                    }
                } else {
                    return str;
                }
            }
            return "";
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0064 A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static boolean LIZLLL(com.ss.ugc.aweme.RelatedVideoStruct r7, com.ss.ugc.aweme.XiguaRelatedBarStruct r8) {
            /*
                boolean r0 = com.ss.android.ugc.aweme.feed.experiment.XiGuaRelatedVideoBarDiversionExperiment.LIZ()
                r6 = 4
                r5 = 3
                r4 = 2
                r3 = 1
                r2 = 0
                if (r0 == 0) goto L5e
                if (r8 == 0) goto L5c
                java.lang.String r1 = r8.videoType
            Lf:
                java.lang.String r0 = "mvideo"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L5e
                if (r7 == 0) goto L5e
                if (r8 == 0) goto L65
                boolean r0 = com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionCacheHelper.LIZ()
                if (r0 == 0) goto L3f
                boolean r0 = com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionCacheHelper.LIZJ()
                if (r0 == 0) goto L5a
                int r0 = com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionCacheHelper.LIZIZ()
                if (r0 != r4) goto L5a
            L2d:
                r1 = 1
            L2e:
                int r0 = r8.type
                if (r0 == r4) goto L36
                if (r0 == r5) goto L36
                if (r0 != r6) goto L60
            L36:
                if (r1 == 0) goto L60
                boolean r0 = com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionHelper.LIZJ(r7, r8)
                if (r0 != 0) goto L60
                return r3
            L3f:
                kotlin.Lazy<com.bytedance.keva.Keva> r0 = com.ss.android.ugc.aweme.feed.recommend.util.XiGuaMiddleRelativeVideoHelper.LIZLLL
                com.bytedance.keva.Keva r1 = X.C19ND.LIZIZ()
                java.lang.String r0 = "xg_native_lv_diversion_checked"
                boolean r0 = r1.getBoolean(r0, r2)
                if (r0 == 0) goto L5a
                com.bytedance.keva.Keva r1 = X.C19ND.LIZIZ()
                java.lang.String r0 = "xg_native_lv_diversion_enter_type"
                int r0 = r1.getInt(r0, r2)
                if (r0 != r4) goto L5a
                goto L2d
            L5a:
                r1 = 0
                goto L2e
            L5c:
                r1 = 0
                goto Lf
            L5e:
                if (r8 == 0) goto L65
            L60:
                int r0 = r8.type
                if (r0 != r3) goto L65
                return r3
            L65:
                boolean r0 = com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionCacheHelper.LIZ()
                if (r0 == 0) goto L8f
                boolean r0 = com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionCacheHelper.LIZJ()
                if (r0 == 0) goto La4
                int r0 = com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionCacheHelper.LIZIZ()
                if (r0 != r4) goto La4
            L77:
                r1 = 1
            L78:
                if (r8 == 0) goto La6
                int r0 = r8.type
                if (r0 == r4) goto L86
                int r0 = r8.type
                if (r0 == r5) goto L86
                int r0 = r8.type
                if (r0 != r6) goto La6
            L86:
                if (r1 == 0) goto La6
                boolean r0 = com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionHelper.LIZJ(r7, r8)
                if (r0 != 0) goto La6
                return r3
            L8f:
                java.lang.String r0 = "diversion_xg_repo"
                com.bytedance.keva.Keva r1 = com.bytedance.keva.Keva.getRepo(r0)
                java.lang.String r0 = "diversion_checked"
                boolean r0 = r1.getBoolean(r0, r2)
                if (r0 == 0) goto La4
                int r0 = com.ss.android.ugc.aweme.feed.quick.presenter.BottomBarDiversionController.LIZ(r3)
                if (r0 != r4) goto La4
                goto L77
            La4:
                r1 = 0
                goto L78
            La6:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter.Companion.LIZLLL(com.ss.ugc.aweme.RelatedVideoStruct, com.ss.ugc.aweme.XiguaRelatedBarStruct):boolean");
        }

        public static String LIZIZ(Aweme aweme, VideoItemParams videoItemParams, String str) {
            String requestId;
            String authorUid;
            String aid;
            String str2;
            String eventType;
            Map<String, String> linkedHashMap;
            String schema;
            String eventType2;
            SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
            String str3 = "";
            if (aweme == null || (requestId = aweme.getRequestId()) == null) {
                requestId = "";
            }
            builder.bdpLogField("impr_id", requestId);
            if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                authorUid = "";
            }
            builder.bdpLogField("author_id", authorUid);
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            builder.bdpLogField("group_id", aid);
            int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(aweme);
            if (iLJIIIZ != 1) {
                if (iLJIIIZ != 2) {
                    str2 = "natural";
                } else {
                    str2 = "effective_ad";
                }
            } else {
                str2 = "dou_plus";
            }
            builder.bdpLogField("is_ad_channel", str2);
            builder.bdpLogField("entrance_form", UGCMonitor.TYPE_VIDEO);
            if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
                eventType = "";
            }
            builder.bdpLogField("enter_from_merge", eventType);
            builder.bdpLogField("enter_position", "bottom_related_link");
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild != null) {
                Map<String, String> startPageQuery = schemaInfoBuild.getStartPageQuery();
                if (startPageQuery == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(startPageQuery)) == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                String schema2 = schemaInfoBuild.toSchema();
                if (videoItemParams != null && (eventType2 = videoItemParams.getEventType()) != null) {
                    str3 = eventType2;
                }
                linkedHashMap.put("microapp_enter_from", str3);
                String startPagePath = schemaInfoBuild.getStartPagePath();
                if (startPagePath != null) {
                    SchemaInfo.Builder builder2 = new SchemaInfo.Builder(schema2);
                    builder2.removeCustomField("start_page");
                    builder2.startPageAndQuery(startPagePath, linkedHashMap);
                    SchemaInfo schemaInfoBuild2 = builder2.build();
                    if (schemaInfoBuild2 != null && (schema = schemaInfoBuild2.toSchema()) != null) {
                        return schema;
                    }
                    return schema2;
                }
                String schema3 = schemaInfoBuild.toSchema();
                if (schema3 != null) {
                    return schema3;
                }
            }
            return str;
        }

        public static void LIZ(Uri.Builder builder, String str, String str2, Set set) {
            if (!set.contains(str)) {
                builder.appendQueryParameter(str, str2);
            }
        }

        public static HashMap LJIIJJI(Aweme aweme, VideoItemParams videoItemParams, XiguaRelatedBarStruct xiguaRelatedBarStruct, String gd_label) {
            boolean z;
            String strOptString;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
            Intrinsics.checkNotNullParameter(gd_label, "gd_label");
            Uri uri = Uri.parse(LJIIIZ(aweme, videoItemParams, xiguaRelatedBarStruct, gd_label));
            if (uri == null) {
                return new HashMap();
            }
            String queryParameter = uri.getQueryParameter("log_pb");
            if (queryParameter != null && queryParameter.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                strOptString = LJII(videoItemParams.getEventType(), queryParameter).optString("xigua_source");
            } else {
                strOptString = null;
            }
            HashMap map = new HashMap();
            map.put("zlink_as_api", ProfileManager.VERSION);
            map.put("did", uri.getQueryParameter("did"));
            map.put("dy_did", uri.getQueryParameter("did"));
            map.put("dy_gid", uri.getQueryParameter("dy_gid"));
            map.put("dy_itemid", uri.getQueryParameter("dy_itemid"));
            map.put("item_id", uri.getQueryParameter("dy_itemid"));
            map.put("xg_gid", uri.getQueryParameter("xg_gid"));
            map.put("xg_uid", uri.getQueryParameter("xg_uid"));
            map.put("enter_from", uri.getQueryParameter("enter_from"));
            map.put("ancestor_item_id", uri.getQueryParameter("dy_itemid"));
            map.put("ancestor_enter_from", uri.getQueryParameter("enter_from"));
            map.put("xigua_source", strOptString);
            return map;
        }

        public static void LJIILIIL(Aweme aweme, VideoItemParams videoItemParams, XiguaRelatedBarStruct xiguaRelatedBarStruct, String eventName) {
            String aid;
            String str;
            String authorUid;
            String requestId;
            String str2;
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String eventType = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            if (xiguaRelatedBarStruct != null) {
                str = xiguaRelatedBarStruct.id;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("mp_id", str);
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, MicroConstants.Scene.BOTTOM_RELATED_VIDEO);
            eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
            if (aweme != null) {
                requestId = aweme.getRequestId();
            } else {
                requestId = null;
            }
            eventMapBuilderNewBuilder.appendParam("impr_id", requestId);
            int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(aweme);
            if (iLJIIIZ != 1) {
                if (iLJIIIZ != 2) {
                    str2 = "natural";
                } else {
                    str2 = "effective_ad";
                }
            } else {
                str2 = "dou_plus";
            }
            eventMapBuilderNewBuilder.appendParam("is_ad_channel", str2);
            eventMapBuilderNewBuilder.appendParam("entrance_form", UGCMonitor.TYPE_VIDEO);
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", eventType);
            eventMapBuilderNewBuilder.appendParam("enter_position", "bottom_related_link");
            if (DetailPagePanelProxy.LJFF(videoItemParams)) {
                eventMapBuilderNewBuilder.appendParam("show_from", "title_toast");
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter$Companion", "mobMiniAppClickOrShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/ugc/aweme/XiguaRelatedBarStruct;Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;)V", "0");
        }

        public static String LJIIIZ(Aweme aweme, VideoItemParams videoItemParams, XiguaRelatedBarStruct xiguaRelatedBarStruct, String gd_label) throws JSONException {
            String str;
            String str2;
            String str3;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
            Intrinsics.checkNotNullParameter(gd_label, "gd_label");
            if (xiguaRelatedBarStruct == null || (str = xiguaRelatedBarStruct.openAppSchema) == null) {
                str = "";
            }
            Uri uri = Uri.parse(str);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Uri.Builder builderBuildUpon = uri.buildUpon();
            if (LJI(aweme.relatedVideo, xiguaRelatedBarStruct) == 2) {
                str2 = "bar_click";
            } else {
                str2 = "popup_click";
            }
            String eventType = videoItemParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            Intrinsics.checkNotNull(builderBuildUpon);
            Intrinsics.checkNotNull(queryParameterNames);
            LIZ(builderBuildUpon, "enter_from", eventType, queryParameterNames);
            LIZ(builderBuildUpon, "impr_type", "__aweme_related_bar__", queryParameterNames);
            LIZ(builderBuildUpon, "skip_from", "aweme_microapp", queryParameterNames);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("snssdk");
            sb.append(AppContextManager.INSTANCE.getAppId());
            sb.append("://");
            LIZ(builderBuildUpon, "back_schema", StringBuilderCache.release(sb), queryParameterNames);
            LIZ(builderBuildUpon, Constants.PACKAGE_NAME, "com.ss.android.ugc.aweme", queryParameterNames);
            LIZ(builderBuildUpon, "source", "rcmd_video", queryParameterNames);
            String deviceId = DeviceRegisterManager.getDeviceId();
            Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
            LIZ(builderBuildUpon, "did", deviceId, queryParameterNames);
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            LIZ(builderBuildUpon, "aweme_uid", curUserId, queryParameterNames);
            if (AccountProxyService.userService().isLogin()) {
                str3 = "12";
            } else {
                str3 = "13";
            }
            LIZ(builderBuildUpon, "aweme_ut", str3, queryParameterNames);
            LIZ(builderBuildUpon, "gd_label", gd_label, queryParameterNames);
            LIZ(builderBuildUpon, MiPushCommandMessage.KEY_REASON, str2, queryParameterNames);
            LIZ(builderBuildUpon, "flag", "lahuo", queryParameterNames);
            LIZ(builderBuildUpon, "show_back", ProfileManager.VERSION, queryParameterNames);
            LIZ(builderBuildUpon, "timestamp", String.valueOf(System.currentTimeMillis()), queryParameterNames);
            String queryParameter = uri.getQueryParameter("dy_itemid");
            if (queryParameter != null) {
                FeedBottomXiGuaRelativeVideoPresenter.x.getClass();
                LIZ(builderBuildUpon, "ancestor_item_id", queryParameter, queryParameterNames);
            }
            Uri uriBuild = builderBuildUpon.build();
            String queryParameter2 = uriBuild.getQueryParameter("log_pb");
            if (queryParameter2 != null && queryParameter2.length() != 0) {
                JSONObject jSONObjectLJII = LJII(videoItemParams.getEventType(), queryParameter2);
                Intrinsics.checkNotNull(uriBuild);
                uriBuild = SchemaUtilsKt.removeQueryParameterSafely(uriBuild, "log_pb").buildUpon().appendQueryParameter("log_pb", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJII)).build();
            }
            String string = uriBuild.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        if (this.f10029t && TmaMpShowConfigSettings.canReportMpShow()) {
            Task.call(new ACallableS431S0100000_44(this, 5), MobClickHelper.getExecutorService());
        }
        LJJLL(LJJIJLIJ());
    }

    public final XiGuaMiddleRelativeVideoHelper LJJLIIIJLLLLLLLZ() {
        return new XiGuaMiddleRelativeVideoHelper(this.h, getQContext().context(), this.v, LJJJJLI());
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJJLL() {
        long currentPosition;
        XiguaRelatedBarStruct xiguaRelatedBarStruct;
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        Integer num;
        Keva keva = y;
        boolean z = keva.getBoolean("if_clicked", false);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJJLIIIJLJLI(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("duration", ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition());
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (num = awemeLJJIJLIJ.duration) != null) {
            currentPosition = (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 100) / num.intValue();
        } else {
            currentPosition = 0;
        }
        eventMapBuilderNewBuilder.appendParam("percent", currentPosition);
        eventMapBuilderNewBuilder.appendParam("if_clicked", C931360aEd.LJFF(Boolean.valueOf(z)));
        eventMapBuilderNewBuilder.appendParam("if_shown", C931360aEd.LJFF(Boolean.valueOf(this.s)));
        x.getClass();
        eventMapBuilderNewBuilder.appendParam("open_state", Companion.LJIIIIZZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("xigua_related_video_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter", "mobClickImpl", "()V", "0");
        if (!z) {
            keva.storeBoolean("if_clicked", true);
        }
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        FragmentActivity fragmentActivity = null;
        if (awemeLJJIJLIJ3 != null) {
            xiguaRelatedBarStruct = awemeLJJIJLIJ3.xiguaRelatedBar;
        } else {
            xiguaRelatedBarStruct = null;
        }
        Companion.LJIILIIL(awemeLJJIJLIJ2, LJJIZ(), xiguaRelatedBarStruct, "mp_click");
        C1700060uET c1700060uET = this.u;
        if (c1700060uET != null && (qLiveData2 = c1700060uET.a) != null) {
            qLiveData2.postValue(LJJJJLI());
        }
        C1700060uET c1700060uET2 = this.u;
        if (c1700060uET2 != null && (qLiveData = c1700060uET2.b) != null) {
            qLiveData.postValue("xigua");
        }
        if (FeedBottomBarMobHelper.INSTANCE.shouldFixBottomBarMob(LJJJJLI())) {
            Context context = getQContext().context();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            }
            DetailPagePanelViewModel detailPagePanelViewModelLIZIZ = C1229410hzM.LIZIZ(fragmentActivity);
            if (detailPagePanelViewModelLIZIZ != null) {
                ((LiveData) detailPagePanelViewModelLIZIZ.C.getValue()).postValue(LJJJJLI());
                ((LiveData) detailPagePanelViewModelLIZIZ.D.getValue()).postValue("xigua");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJL() {
        XiguaRelatedBarStruct xiguaRelatedBarStruct;
        Keva keva = y;
        boolean z = keva.getBoolean("if_shown", false);
        this.s = z;
        boolean z2 = keva.getBoolean("if_clicked", false);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJJLIIIJLJLI(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("if_shown", C931360aEd.LJFF(Boolean.valueOf(z)));
        eventMapBuilderNewBuilder.appendParam("if_clicked", C931360aEd.LJFF(Boolean.valueOf(z2)));
        x.getClass();
        eventMapBuilderNewBuilder.appendParam("open_state", Companion.LJIIIIZZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("xigua_related_video_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter", "mobShowRealImpl", "()V", "0");
        if (!z) {
            keva.storeBoolean("if_shown", true);
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            xiguaRelatedBarStruct = awemeLJJIJLIJ2.xiguaRelatedBar;
        } else {
            xiguaRelatedBarStruct = null;
        }
        Companion.LJIILIIL(awemeLJJIJLIJ, LJJIZ(), xiguaRelatedBarStruct, "mp_show");
        IHunterPreActiveService.LIZ.getClass();
        C1561810qdU.LIZIZ.LIZ("bottom_bar_show", "xigua", new ArrayList());
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIL() {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter.LJJLIL():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        C1700060uET c1700060uET;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            c1700060uET = (C1700060uET) ViewModelProviders.of(activity).get(C1700060uET.class);
        } else {
            c1700060uET = null;
        }
        this.u = c1700060uET;
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).b.observe(fragment, new AObserverS235S0100000_1(this, 17));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJJLIIL(EventMapBuilder builder) {
        XiguaRelatedBarStruct xiguaRelatedBarStruct;
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Lazy lazy = XiGuaDiversionHelper.LIZ;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            xiguaRelatedBarStruct = awemeLJJIJLIJ2.xiguaRelatedBar;
        } else {
            xiguaRelatedBarStruct = null;
        }
        if (awemeLJJIJLIJ != null) {
            if (xiguaRelatedBarStruct != null) {
                zLIZ = XiGuaDiversionHelper.LIZIZ(xiguaRelatedBarStruct);
            } else {
                RelatedVideoStruct relatedVideoStruct = awemeLJJIJLIJ.relatedVideo;
                if (relatedVideoStruct == null) {
                    return;
                } else {
                    zLIZ = XiGuaDiversionHelper.LIZ(relatedVideoStruct);
                }
            }
            if (zLIZ) {
                builder.appendParam("if_kuaduan", 1);
            }
        }
    }

    public final void LJJLL(Aweme aweme) {
        String str;
        XiguaRelatedBarStruct xiguaRelatedBarStruct;
        if (aweme == null) {
            return;
        }
        Companion companion = x;
        XiguaRelatedBarStruct xiguaRelatedBarStruct2 = aweme.xiguaRelatedBar;
        companion.getClass();
        if (!Companion.LIZJ(xiguaRelatedBarStruct2)) {
            return;
        }
        if (Companion.LIZLLL(aweme.relatedVideo, aweme.xiguaRelatedBar) && (xiguaRelatedBarStruct = aweme.xiguaRelatedBar) != null) {
            str = xiguaRelatedBarStruct.rightDesc;
        } else {
            str = null;
        }
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.f_a);
        if (str == null) {
            str = "";
        }
        asyncQueryLJIIJ.LJJIII(str);
    }

    @Override // X.C19MP
    public final void LJIIZILJ(Aweme aweme) {
        long currentPosition;
        Integer num;
        int iIntValue;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (num = awemeLJJIJLIJ.duration) != null && (iIntValue = num.intValue()) > 0) {
            currentPosition = (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 100) / iIntValue;
        } else {
            currentPosition = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJJLIIIJLJLI(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("duration", ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition());
        eventMapBuilderNewBuilder.appendParam("percent", currentPosition);
        x.getClass();
        eventMapBuilderNewBuilder.appendParam("open_state", Companion.LJIIIIZZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("go_xigua_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter", "reportDialogShow", "()V", "0");
        LJJLIIIJLLLLLLLZ().LIZJ(aweme);
    }

    public final void LJJLIIJ(Aweme aweme) {
        XiguaRelatedBarStruct xiguaRelatedBarStruct;
        String str;
        String host;
        x.getClass();
        Companion.LJIILL(false);
        if (aweme != null && (xiguaRelatedBarStruct = aweme.xiguaRelatedBar) != null && (str = xiguaRelatedBarStruct.openUrl) != null) {
            Uri uri = Uri.parse(str);
            if (uri != null && (host = uri.getHost()) != null && StringsKt__StringsJVMKt.startsWith$default(host, "microapp", false, 2, null)) {
                SmartRouter.buildRoute(getQContext().context(), Companion.LIZIZ(LJJIJLIJ(), LJJIZ(), str)).open();
            } else {
                SmartRouter.buildRoute(getQContext().context(), AnonymousClass0958.LIZ(str, "microapp_enter_from", LJJIZ().getEventType())).open();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJLIIIIJ(View view) throws JSONException {
        String str;
        String str2;
        String queryParameter;
        final Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null) {
            return;
        }
        XiguaRelatedBarStruct xiguaRelatedBarStruct = awemeLJJIJLIJ.xiguaRelatedBar;
        Context contextP = null;
        if (xiguaRelatedBarStruct != null && (str2 = xiguaRelatedBarStruct.openUrl) != null) {
            Uri uri = Uri.parse(str2);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("new_lynx_style_mark");
            } else {
                queryParameter = null;
            }
            if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION)) {
                String strLIZ = AnonymousClass0958.LIZ(str2, "microapp_enter_from", LJJIZ().getEventType());
                InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
                if (interfaceC1659530tB6 != null) {
                    contextP = interfaceC1659530tB6.getContextP();
                }
                SmartRouter.buildRoute(contextP, strLIZ).open();
                return;
            }
        }
        boolean z = true;
        if (XiGuaRelatedVideoBarDiversionExperiment.LIZ()) {
            Companion companion = x;
            XiguaRelatedBarStruct xiguaRelatedBarStruct2 = awemeLJJIJLIJ.xiguaRelatedBar;
            companion.getClass();
            if (Companion.LJIIL(xiguaRelatedBarStruct2)) {
                XiguaRelatedBarStruct xiguaRelatedBarStruct3 = awemeLJJIJLIJ.xiguaRelatedBar;
                if (xiguaRelatedBarStruct3 == null || xiguaRelatedBarStruct3.type != 0) {
                    IDiversionAppService.LIZ.getClass();
                    if (C8298035x.LIZ().LIZIZ("com.ss.android.article.video") && Companion.LJI(awemeLJJIJLIJ.relatedVideo, awemeLJJIJLIJ.xiguaRelatedBar) != 1) {
                        XiguaRelatedBarStruct xiguaRelatedBarStruct4 = awemeLJJIJLIJ.xiguaRelatedBar;
                        if (xiguaRelatedBarStruct4 == null) {
                            return;
                        }
                        if (xiguaRelatedBarStruct4.type != 2 && 0 == 0) {
                            if (xiguaRelatedBarStruct4 == null) {
                                return;
                            }
                            if (xiguaRelatedBarStruct4.type != 3 && xiguaRelatedBarStruct4.type != 4) {
                                return;
                            }
                        }
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        IDiversionAppService.LIZ.getClass();
                        IDiversionAppService iDiversionAppServiceLIZ = C8298035x.LIZ();
                        Context context = getQContext().context();
                        final HashMap<String, String> mapLIZJ = C19NR.LIZJ(awemeLJJIJLIJ, this.v, LJJJJLI());
                        C19NX c19nx = new C19NX("bpea-feed_related_video_bottombar_jump_xigua");
                        c19nx.LIZLLL = "https://ugapk.com/coyW";
                        String strLJIIIZ = Companion.LJIIIZ(awemeLJJIJLIJ, LJJIZ(), awemeLJJIJLIJ.xiguaRelatedBar, "click_schema_lhft_xg_native_jjlh_android");
                        Intrinsics.checkNotNullParameter(strLJIIIZ, "<set-?>");
                        c19nx.LIZJ = strLJIIIZ;
                        if (Companion.LJI(awemeLJJIJLIJ.relatedVideo, awemeLJJIJLIJ.xiguaRelatedBar) != 0) {
                            z = false;
                        }
                        c19nx.LJ = z;
                        XiguaRelatedBarStruct xiguaRelatedBarStruct5 = awemeLJJIJLIJ.xiguaRelatedBar;
                        if (xiguaRelatedBarStruct5 == null || (str = xiguaRelatedBarStruct5.jumpConfirmTitle) == null) {
                            str = "打开西瓜视频观看";
                        }
                        String string = context.getString(R.string.__res_0x7f1119dd);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = context.getString(R.string.__res_0x7f1119dc);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        c19nx.LJFF = iDiversionAppServiceLIZ.LJI(context, new C1502605nh(str, string, string2, null), true, ((Boolean) XiguaDialogCancelableSettings.LIZ.getValue()).booleanValue());
                        C19NJ c19nj = new C19NJ();
                        String str3 = this.h;
                        if (str3 == null) {
                            str3 = "";
                        }
                        c19nj.LIZ = str3;
                        c19nj.LIZIZ = awemeLJJIJLIJ.getAid();
                        c19nj.LIZJ = "xigua";
                        HashMap<String, String> mapLJIIJJI = Companion.LJIIJJI(awemeLJJIJLIJ, LJJIZ(), awemeLJJIJLIJ.xiguaRelatedBar, "click_schema_lhft_xg_native_jjlh_android");
                        Intrinsics.checkNotNullParameter(mapLJIIJJI, "<set-?>");
                        c19nj.LJFF = mapLJIIJJI;
                        Intrinsics.checkNotNullParameter(mapLIZJ, "<set-?>");
                        c19nj.LIZLLL = mapLIZJ;
                        c19nx.LJIIJ = c19nj;
                        c19nx.LJIIJJI = new C19NM() { // from class: X.19NL
                            @Override // X.C05DI
                            public final void LIZ() {
                                this.LIZ.LJJLJLI(2, awemeLJJIJLIJ, booleanRef.element);
                            }

                            @Override // X.C19NM, X.C05DI
                            public final void LIZIZ() {
                                this.LIZ.LJJLJLI(1, awemeLJJIJLIJ, booleanRef.element);
                                this.LIZ.LJJLIL();
                            }
                        };
                        c19nx.LJIIL = new InterfaceC1502805nj() { // from class: X.14tc
                            @Override // X.InterfaceC1502805nj
                            public final void LIZ(boolean z2) {
                                String str4;
                                HashMap<String, String> map = mapLIZJ;
                                if (z2) {
                                    str4 = ProfileManager.VERSION;
                                } else {
                                    str4 = "0";
                                }
                                map.put("if_remind_open", str4);
                                booleanRef.element = z2;
                            }
                        };
                        iDiversionAppServiceLIZ.LJ(context, c19nx);
                        return;
                    }
                }
                LJJLIL();
                return;
            }
        }
        Companion companion2 = x;
        XiguaRelatedBarStruct xiguaRelatedBarStruct6 = awemeLJJIJLIJ.xiguaRelatedBar;
        companion2.getClass();
        if (!Companion.LIZJ(xiguaRelatedBarStruct6)) {
            LJJLIIJ(awemeLJJIJLIJ);
            return;
        }
        String strLJIILJJIL = Companion.LJIILJJIL(getQContext().context(), awemeLJJIJLIJ.xiguaRelatedBar);
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 12298);
        sb.append(strLJIILJJIL);
        sb.append((char) 12299);
        StringBuilderCache.release(sb);
        Lazy lazy = BottomBarDiversionController.LIZ;
        BottomBarDiversionController.LIZJ(getQContext().context(), 1, LJJIJLIJ(), this);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.app.event.EventMapBuilder LJJLIIIJLJLI(com.ss.android.ugc.aweme.app.event.EventMapBuilder r6) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter.LJJLIIIJLJLI(com.ss.android.ugc.aweme.app.event.EventMapBuilder):com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }

    public final void LJJLJ(boolean z, boolean z2) {
        long currentPosition;
        String str;
        Integer num;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJJLIIIJLJLI(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("duration", ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition());
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (num = awemeLJJIJLIJ.duration) != null) {
            currentPosition = (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 100) / num.intValue();
        } else {
            currentPosition = 0;
        }
        eventMapBuilderNewBuilder.appendParam("percent", currentPosition);
        if (z) {
            str = "confirm";
        } else {
            str = "cancel";
        }
        eventMapBuilderNewBuilder.appendParam("click_position", str);
        eventMapBuilderNewBuilder.appendParam("is_unshow", z2 ? 1 : 0);
        x.getClass();
        eventMapBuilderNewBuilder.appendParam("open_state", Companion.LJIIIIZZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("go_xigua_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter", "reportDialogClick", "(ZZ)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        String string;
        XiguaRelatedBarStruct xiguaRelatedBarStruct;
        String str;
        IMiniAppService service;
        XiguaRelatedBarStruct xiguaRelatedBarStruct2;
        String str2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJJIL(view, qModel);
        if (LJJIJLIJ() == null) {
            return;
        }
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kk0);
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        XiguaRelatedBarStruct xiguaRelatedBarStruct3 = null;
        if (awemeLJJIJLIJ != null && (xiguaRelatedBarStruct2 = awemeLJJIJLIJ.xiguaRelatedBar) != null && (str2 = xiguaRelatedBarStruct2.title) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getQContext().context().getString(R.string.__res_0x7f111c8f));
            sb.append(' ');
            if (StringsKt__StringsJVMKt.startsWith$default(str2, StringBuilderCache.release(sb), false, 2, null)) {
                string = (String) StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{" "}, false, 2, 2, (Object) null).get(0);
            } else {
                string = getQContext().context().getString(R.string.__res_0x7f111c9a);
                Intrinsics.checkNotNull(string);
            }
        } else {
            string = "";
        }
        asyncQueryLJIIJ.LJJIII(string);
        final RemoteImageView remoteImageView = (RemoteImageView) getQuery().LJIIJ(R.id.kj8).LJJIJL();
        if (remoteImageView != null) {
            TimonTransmit.android_view_View_post(remoteImageView, new Runnable() { // from class: X.0kZT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FrescoHelper.bindDrawableResource(remoteImageView, R.drawable.__res_0x7f08146c);
                }
            });
        }
        getQuery().LJIIJ(R.id.z0q).LJJIJLIJ(0);
        getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f0813e6);
        getQuery().LJIIJ(R.id.dl_).LJJIJLIJ(0);
        AsyncQuery asyncQueryLJIIJ2 = getQuery().LJIIJ(R.id.z0q);
        Companion companion = x;
        Context context = getQContext().context();
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            xiguaRelatedBarStruct3 = awemeLJJIJLIJ2.xiguaRelatedBar;
        }
        companion.getClass();
        asyncQueryLJIIJ2.LJJIII(Companion.LJIILJJIL(context, xiguaRelatedBarStruct3));
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null && (xiguaRelatedBarStruct = awemeLJJIJLIJ3.xiguaRelatedBar) != null && (str = xiguaRelatedBarStruct.openUrl) != null && (service = MiniAppServiceProxy.inst().getService()) != null) {
            service.preloadMiniApp(str);
        }
        getQuery().LJJ(new ALambdaS850S0100000_19(this, 464));
        LJJLL(LJJIJLIJ());
    }

    @Override // X.C19MP
    public final void LJIJJ(Aweme aweme, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJJLIIJ(aweme);
        if (z) {
            LJJLJ(false, z2);
            LJJLIIIJLLLLLLLZ().LIZ(aweme, z2);
        }
    }

    public final void LJJLJLI(int i, Aweme aweme, boolean z) {
        Lazy<Keva> lazy = XiGuaMiddleRelativeVideoHelper.LIZLLL;
        C19ND.LIZIZ().storeBoolean("xg_native_lv_diversion_checked", z);
        XiGuaDiversionCacheHelper.LJ(z);
        boolean zBooleanValue = ((Boolean) C19ND.LIZ(aweme.relatedVideo, aweme.xiguaRelatedBar).getSecond()).booleanValue();
        if (z) {
            C19ND.LIZIZ().storeInt("xg_native_lv_diversion_enter_type", i);
            XiGuaDiversionCacheHelper.LIZLLL(i);
        } else if (zBooleanValue) {
            C19ND.LIZIZ().storeInt("xg_native_lv_diversion_enter_type", 0);
            XiGuaDiversionCacheHelper.LIZLLL(0);
        }
        XiGuaDiversionHelper.LJ(zBooleanValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, android.net.Uri] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, android.net.Uri] */
    /* JADX WARN: Type inference failed for: r0v67, types: [T, android.net.Uri] */
    @Override // X.C19MP
    public final void LJ(Aweme aweme, boolean z, boolean z2) throws JSONException {
        String str;
        String str2;
        String str3;
        String strOptString;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Companion companion = x;
        XiguaRelatedBarStruct xiguaRelatedBarStruct = aweme.xiguaRelatedBar;
        companion.getClass();
        if (!Companion.LIZJ(xiguaRelatedBarStruct)) {
            LJJLIIJ(aweme);
        } else {
            Companion.LJIILL(true);
            XiguaRelatedBarStruct xiguaRelatedBarStruct2 = aweme.xiguaRelatedBar;
            if (xiguaRelatedBarStruct2 != null && (str = xiguaRelatedBarStruct2.openAppSchema) != null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? r0 = Uri.parse(str);
                objectRef.element = r0;
                Set<String> queryParameterNames = r0.getQueryParameterNames();
                Uri.Builder builderBuildUpon = ((Uri) objectRef.element).buildUpon();
                String eventType = LJJIZ().getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                Intrinsics.checkNotNull(builderBuildUpon);
                Intrinsics.checkNotNull(queryParameterNames);
                Companion.LIZ(builderBuildUpon, "enter_from", eventType, queryParameterNames);
                Companion.LIZ(builderBuildUpon, "impr_type", "__aweme_related_bar__", queryParameterNames);
                Companion.LIZ(builderBuildUpon, "skip_from", "aweme_microapp", queryParameterNames);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("snssdk");
                sb.append(AppContextManager.INSTANCE.getAppId());
                sb.append("://");
                Companion.LIZ(builderBuildUpon, "back_schema", StringBuilderCache.release(sb), queryParameterNames);
                Companion.LIZ(builderBuildUpon, Constants.PACKAGE_NAME, "com.ss.android.ugc.aweme", queryParameterNames);
                Companion.LIZ(builderBuildUpon, "source", "aweme_related_bar", queryParameterNames);
                String deviceId = DeviceRegisterManager.getDeviceId();
                Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
                Companion.LIZ(builderBuildUpon, "did", deviceId, queryParameterNames);
                String curUserId = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                Companion.LIZ(builderBuildUpon, "aweme_uid", curUserId, queryParameterNames);
                if (AccountProxyService.userService().isLogin()) {
                    str2 = "12";
                } else {
                    str2 = "13";
                }
                Companion.LIZ(builderBuildUpon, "aweme_ut", str2, queryParameterNames);
                Companion.LIZ(builderBuildUpon, "gd_label", "click_schema_lhft_xg_bar_lahuo_and", queryParameterNames);
                if (z) {
                    str3 = "popup_click";
                } else {
                    str3 = "bar_click";
                }
                Companion.LIZ(builderBuildUpon, MiPushCommandMessage.KEY_REASON, str3, queryParameterNames);
                Companion.LIZ(builderBuildUpon, "flag", "lahuo", queryParameterNames);
                Companion.LIZ(builderBuildUpon, "show_back", ProfileManager.VERSION, queryParameterNames);
                Companion.LIZ(builderBuildUpon, "timestamp", String.valueOf(System.currentTimeMillis()), queryParameterNames);
                ?? Build = builderBuildUpon.build();
                objectRef.element = Build;
                String queryParameter = Build.getQueryParameter("log_pb");
                if (!TextUtils.isEmpty(queryParameter)) {
                    String eventType2 = LJJIZ().getEventType();
                    Intrinsics.checkNotNull(queryParameter);
                    JSONObject jSONObjectLJII = Companion.LJII(eventType2, queryParameter);
                    strOptString = jSONObjectLJII.optString("xigua_source");
                    T element = objectRef.element;
                    Intrinsics.checkNotNullExpressionValue(element, "element");
                    objectRef.element = SchemaUtilsKt.removeQueryParameterSafely((Uri) element, "log_pb").buildUpon().appendQueryParameter("log_pb", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJII)).build();
                } else {
                    strOptString = null;
                }
                AppJumpEntry.checkStartActivityAuth(TokenCert.Companion.with("bpea-feed_related_video_bottombar_jump_xigua"), null, new ALambdaS492S0200000_19(objectRef, (Ref.ObjectRef<Uri>) this, (FeedBottomXiGuaRelativeVideoPresenter) 81));
                ((ReportReasonService) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://ugapk.com").create(ReportReasonService.class)).report(ProfileManager.VERSION, ((Uri) objectRef.element).getQueryParameter("did"), ((Uri) objectRef.element).getQueryParameter("did"), ((Uri) objectRef.element).getQueryParameter("dy_gid"), ((Uri) objectRef.element).getQueryParameter("dy_itemid"), ((Uri) objectRef.element).getQueryParameter("dy_itemid"), ((Uri) objectRef.element).getQueryParameter("xg_gid"), ((Uri) objectRef.element).getQueryParameter("xg_uid"), ((Uri) objectRef.element).getQueryParameter("enter_from"), ((Uri) objectRef.element).getQueryParameter("dy_itemid"), ((Uri) objectRef.element).getQueryParameter("enter_from"), strOptString).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.04ZK
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                    }
                }, new AConsumerS131S0100000_44((Function1) AFLambdaS356S0000000_4.get$arr$(315), 47));
            }
        }
        if (z) {
            LJJLJ(true, z2);
            LJJLIIIJLLLLLLLZ().LIZIZ(aweme, z2);
        }
    }
}

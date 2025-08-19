package com.ss.android.ugc.aweme.poi.anchor.poi.publish;

import X.AnonymousClass1662;
import X.C09E0;
import X.C0BNX;
import X.C1002310c54;
import X.C1183904dO;
import X.C1490100olp;
import X.C1534150pus;
import X.C1534170puu;
import X.C15LU;
import X.C160L;
import X.C16XD;
import X.C16XG;
import X.C16XR;
import X.C16XT;
import X.C16XU;
import X.C16XW;
import X.C16XY;
import X.C16Y5;
import X.C16YH;
import X.C16YZ;
import X.C1903760zX1;
import X.C1919190zvu;
import X.C2061607vf;
import X.C207613165w;
import X.C20787016Ft;
import X.C20831416Wv;
import X.C20831616Wx;
import X.C20831816Wz;
import X.C20832116Xc;
import X.C20832416Xf;
import X.C20833016Xl;
import X.C488301oU;
import X.C807910Vfu;
import X.C807920Vfv;
import X.InterfaceC20831016Wr;
import Y.AObjectS179S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ug.sdk.poi.model.PoiOperationType;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.permission.Permissions;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.AnchorPublishScene;
import com.ss.android.ugc.aweme.poi.anchor.PoiAnchorType;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension$requestAccessMediaLocationPermission$1;
import com.ss.android.ugc.aweme.poi.anchor.recommend.IPoiFrameAPI;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiRequestRecommendSetting;
import com.ss.android.ugc.aweme.poi.bean.PoiCpsInfo;
import com.ss.android.ugc.aweme.poi.bean.SearchTab;
import com.ss.android.ugc.aweme.poi.experiment.AppendExifLocationToRecommendExperiment;
import com.ss.android.ugc.aweme.poi.experiment.RequestLocationOnClickChooseLocationExperiment;
import com.ss.android.ugc.aweme.poi.experiment.RequestRecommendAfterHasPermissionExperiment;
import com.ss.android.ugc.aweme.poi.model.AnchorPostExtra;
import com.ss.android.ugc.aweme.poi.model.AnchorPostRole;
import com.ss.android.ugc.aweme.poi.model.PoiActivityStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.search.SearchPoiLynxParams;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.publish.event.VideoPublishEvent;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.flow.result.LocalLifePoinInfoResult;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IPoiExtension;
import com.ss.android.ugc.aweme.services.publish.MobParam;
import com.ss.android.ugc.aweme.services.publish.PoiPublishModel;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiPublishExtension implements IAVPublishExtension<PoiPublishModel>, IPoiExtension, LifecycleOwner {
    public static final /* synthetic */ int R = 0;
    public boolean A;
    public AVPublishContentType B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public String H;
    public ClickSource I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11664J;
    public final Lazy K;
    public final AObjectS179S0100000_42 L;
    public final AObjectS179S0100000_42 M;
    public final AObjectS179S0100000_42 N;

    /* renamed from: O, reason: collision with root package name */
    public final PoiPublishExtension$mRecommendViewClickListener$1 f11665O;
    public final C20831816Wz P;
    public final Lazy Q;
    public final C16XT a;
    public final C16XD b;
    public final String c;
    public final String d;
    public ExtensionDataRepo e;
    public ExtensionMisc f;
    public boolean g;
    public List<? extends C16XU> h;
    public PoiActivityStruct i;
    public String j;
    public final C16XY k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C16Y5 f11666m;
    public final SelectedPoi n;
    public AnchorTransData o;
    public C20832116Xc p;
    public LinearLayout q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public C0BNX f11667t;
    public AVPublishExtensionComponent u;
    public IAVPublishExtension.Callback v;
    public final POISearchLynxPlatform w;
    public final RefreshAnchorListLogic x;
    public boolean y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void hide() {
        IAVPublishExtension.DefaultImpls.hide(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onResume() {
        IAVPublishExtension.DefaultImpls.onResume(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0908  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x090b  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x090f  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0913  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0919  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x091c  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x091f  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0922  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0931  */
    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent r33, com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer r34, android.os.Bundle r35, com.ss.android.ugc.aweme.services.publish.AVPublishContentType r36, com.ss.android.ugc.aweme.services.publish.PublishOutput r37, com.ss.android.ugc.aweme.services.publish.ExtensionMisc r38, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback r39) {
        /*
            Method dump skipped, instructions count: 2362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension.onCreate(com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent, com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer, android.os.Bundle, com.ss.android.ugc.aweme.services.publish.AVPublishContentType, com.ss.android.ugc.aweme.services.publish.PublishOutput, com.ss.android.ugc.aweme.services.publish.ExtensionMisc, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension$Callback):void");
    }

    public final class SelectedPoi {
        public PoiStruct LIZ;
        public PoiStruct LIZIZ;
        public C1490100olp LIZJ;
        public String LIZLLL;
        public PoiCpsInfo LJ;
        public PoiStruct LJFF;
        public String LJI;
        public String LJIIIZ;
        public boolean LJIIJ;
        public boolean LJIIL;
        public Map<String, ? extends Object> LJIILIIL;
        public PoiStruct LJIILJJIL;
        public SearchTab LJII = SearchTab.Location;
        public PoiAnchorType LJIIIIZZ = PoiAnchorType.Location;
        public String LJIIJJI = "";

        public final String LJIIIZ() {
            String str = this.LJIIIZ;
            if (str == null) {
                return "";
            }
            return str;
        }

        public final boolean LJIIL() {
            if (this.LIZ == null && this.LIZJ == null) {
                return true;
            }
            return false;
        }

        public final void LIZ() {
            String str;
            String creationId;
            PoiStruct poiStruct = this.LIZ;
            if (poiStruct != null && (str = this.LJI) != null && !this.LJIIL) {
                this.LJIIL = true;
                C16XY c16xy = PoiPublishExtension.this.k;
                c16xy.getClass();
                MobParam mobParam = c16xy.LJIIIIZZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (mobParam != null) {
                    creationId = mobParam.getCreationId();
                } else {
                    creationId = null;
                }
                eventMapBuilderNewBuilder.appendParam("creation_id", creationId);
                eventMapBuilderNewBuilder.appendParam("default_type", str);
                eventMapBuilderNewBuilder.appendParam("poi_id", poiStruct.poiId);
                eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiStruct.getBackendTypeCode());
                eventMapBuilderNewBuilder.appendParam("poi_device_samecity", Boolean.valueOf(poiStruct.isPoiIsLocalCity()));
                C207613165w.LJ(poiStruct, "cancel_default_poi", eventMapBuilderNewBuilder);
            }
            C16XY c16xy2 = PoiPublishExtension.this.k;
            c16xy2.LIZJ = null;
            c16xy2.LJI = false;
            LJIIJ(null, null, null, PoiAnchorType.Location, null, null, null, null);
            PoiPublishExtension poiPublishExtension = PoiPublishExtension.this;
            poiPublishExtension.a.y = null;
            IPublishService.IPublishDataContainer publishDataContainer = poiPublishExtension.LJIIL().getPublishDataContainer();
            if (publishDataContainer != null) {
                publishDataContainer.xT();
            }
            this.LJIIIZ = null;
            this.LJIIJJI = "";
            this.LJIIJ = false;
            this.LIZIZ = null;
            this.LJIILJJIL = null;
        }

        public final void LIZIZ() {
            int i;
            String str;
            PoiStruct poiStruct;
            ExtensionDataRepo extensionDataRepo = PoiPublishExtension.this.e;
            if (extensionDataRepo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                extensionDataRepo = null;
            }
            extensionDataRepo.getClearAnchor().setValue(Unit.INSTANCE);
            if (PoiPublishExtension.this.I == ClickSource.REPLACE) {
                if (this.LIZJ != null) {
                    i = R.string.__res_0x7f1169b8;
                } else {
                    PoiStruct poiStruct2 = this.LIZ;
                    if (poiStruct2 != null && (str = poiStruct2.poiId) != null && StringExtKt.isNotNullOrEmpty(str) && (((poiStruct = this.LIZ) != null && poiStruct.isCommerceIntention) || this.LJII == SearchTab.Store)) {
                        i = R.string.__res_0x7f117147;
                    } else {
                        i = R.string.__res_0x7f11b46c;
                    }
                }
                PoiPublishExtension.this.LJJII(i);
                String str2 = PoiPublishExtension.this.H;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
                eventMapBuilderNewBuilder.appendParam("enter_method", str2);
                eventMapBuilderNewBuilder.appendParam("user_type", C16XT.Zk1(PoiPublishExtension.this.a).getLabel());
                eventMapBuilderNewBuilder.appendParam("creation_id", PoiPublishExtension.this.LJIIL().getMobParam().getCreationId());
                eventMapBuilderNewBuilder.appendParam("toast_type", "cancel_tag");
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("show_change_poi_tag_tips", mapBuilder);
                PoiPublishExtension.this.H = null;
            }
        }

        public SelectedPoi() {
        }

        public final void LJ(PoiStruct poiStruct) {
            C16XY c16xy = PoiPublishExtension.this.k;
            c16xy.LIZJ = poiStruct;
            c16xy.LJI = false;
            LJIIJ(poiStruct, null, null, PoiAnchorType.Location, null, null, null, null);
            this.LJIIIZ = "education";
            this.LJIIJ = false;
        }

        public final void LJIIIIZZ(PoiStruct poiStruct) {
            Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
            C16XY c16xy = PoiPublishExtension.this.k;
            c16xy.LIZJ = poiStruct;
            c16xy.LJI = false;
            LJIIJ(poiStruct, null, null, PoiAnchorType.Location, null, null, null, null);
            this.LJIIIZ = "add_poi";
        }

        public final void LJIIZILJ(PoiAnchorType tabId) {
            SearchTab searchTab;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            int i = C20831616Wx.LIZ[tabId.ordinal()];
            if (i == 1 || i == 2 || i != 3) {
                searchTab = SearchTab.Location;
            } else {
                searchTab = SearchTab.Store;
            }
            this.LJII = searchTab;
        }

        public final void LIZLLL(PoiStruct poiItem, boolean z) {
            PoiAnchorType poiAnchorType;
            Map<String, String> publishParams;
            Map<String, String> poiSelectParams;
            String str;
            Intrinsics.checkNotNullParameter(poiItem, "poiItem");
            if (poiItem.isCommerceIntention) {
                poiAnchorType = PoiAnchorType.Store;
            } else {
                poiAnchorType = PoiAnchorType.Location;
            }
            POIModel pOIModel = PoiPublishExtension.this.a.y;
            Map<String, String> poiSelectParams2 = null;
            if (pOIModel != null) {
                publishParams = pOIModel.getPublishParams();
            } else {
                publishParams = null;
            }
            POIModel pOIModel2 = PoiPublishExtension.this.a.y;
            if (pOIModel2 != null) {
                poiSelectParams = pOIModel2.getPoiSelectParams();
            } else {
                poiSelectParams = null;
            }
            LJIIJ(poiItem, null, null, poiAnchorType, "", publishParams, poiSelectParams, null);
            PoiPublishExtension poiPublishExtension = PoiPublishExtension.this;
            C16XY c16xy = poiPublishExtension.k;
            c16xy.LIZJ = poiItem;
            c16xy.LJI = false;
            if (z) {
                if (poiPublishExtension.B == AVPublishContentType.EditAweme) {
                    str = "video_edit_page";
                } else {
                    str = "video_post_page";
                }
                String label = C16XT.Zk1(poiPublishExtension.a).getLabel();
                POIModel pOIModel3 = PoiPublishExtension.this.a.y;
                if (pOIModel3 != null) {
                    poiSelectParams2 = pOIModel3.getPoiSelectParams();
                }
                c16xy.LIZIZ(poiItem, "", "", str, false, label, poiAnchorType, poiSelectParams2, this.LJFF);
            }
        }

        public final boolean LJIILIIL(String str, PoiStruct defaultPoi) {
            String creationId;
            if (str == null) {
                return false;
            }
            this.LJI = str;
            this.LJFF = defaultPoi;
            C16XY c16xy = PoiPublishExtension.this.k;
            c16xy.getClass();
            Intrinsics.checkNotNullParameter(defaultPoi, "defaultPoi");
            MobParam mobParam = c16xy.LJIIIIZZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_default_poi", 1);
            if (mobParam != null) {
                creationId = mobParam.getCreationId();
            } else {
                creationId = null;
            }
            eventMapBuilderNewBuilder.appendParam("creation_id", creationId);
            eventMapBuilderNewBuilder.appendParam("poi_id", defaultPoi.poiId);
            eventMapBuilderNewBuilder.appendParam("poi_backend_type", defaultPoi.getBackendTypeCode());
            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", Boolean.valueOf(defaultPoi.isPoiIsLocalCity()));
            eventMapBuilderNewBuilder.appendParam("default_type", str);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("default_poi_selected", mapBuilder);
            return true;
        }

        public final void LJI(PoiStruct poiItem, boolean z, String str) {
            PoiAnchorType poiAnchorType;
            String str2;
            String str3;
            String str4;
            Intrinsics.checkNotNullParameter(poiItem, "poiItem");
            if (poiItem.isCommerceIntention) {
                poiAnchorType = PoiAnchorType.Store;
            } else {
                poiAnchorType = PoiAnchorType.Location;
            }
            LJIIJ(poiItem, null, null, poiAnchorType, "", null, null, null);
            C16XY c16xy = PoiPublishExtension.this.k;
            c16xy.LIZJ = poiItem;
            c16xy.LJI = false;
            Map<String, String> params = MapsKt__MapsKt.emptyMap();
            Intrinsics.checkNotNullParameter(params, "params");
            c16xy.LJIIIZ = params;
            if (PoiPublishExtension.this.B == AVPublishContentType.EditAweme) {
                str2 = "video_edit_page";
            } else {
                str2 = "video_post_page";
            }
            if (z) {
                str3 = "poi_shoot";
            } else {
                str3 = "recommend_poi";
            }
            this.LJIIJJI = str3;
            if (LJIILIIL(str, poiItem)) {
                str4 = "add_default";
            } else {
                str4 = "add_sug";
            }
            this.LJIIIZ = str4;
            this.LJIIJ = false;
            if (!TextUtils.equals(str, "sticker")) {
                PoiPublishExtension poiPublishExtension = PoiPublishExtension.this;
                poiPublishExtension.k.LIZIZ(poiItem, "", "", str2, false, C16XT.Zk1(poiPublishExtension.a).getLabel(), poiAnchorType, null, this.LJFF);
            }
        }

        public final void LJIILL(final PoiStruct poiItem, final boolean z, final String str) {
            Intrinsics.checkNotNullParameter(poiItem, "poiItem");
            if (PoiPublishExtension.this.LJIILLIIL()) {
                PoiPublishExtension poiPublishExtension = PoiPublishExtension.this;
                final POIModel pOIModel = poiPublishExtension.a.y;
                poiPublishExtension.n.LIZ();
                AnchorChecker anchorChecker = PoiPublishExtension.this.LJIIL().getExtensionDataRepo().getUpdateAnchor().getAnchorChecker();
                if (anchorChecker != null) {
                    AnchorTransData anchorTransData = new AnchorTransData("unknown", AnchorBusinessType.POI.getTYPE(), "", "", "", 0, "", null, null);
                    AnchorChecker.ExtraData.PoiData poiDataLIZJ = LIZJ(null, null, poiItem, null);
                    final PoiPublishExtension poiPublishExtension2 = PoiPublishExtension.this;
                    anchorChecker.LIZ(anchorTransData, poiDataLIZJ, new AnchorChecker.OnCheckStateListener() { // from class: X.16Xm
                        @Override // com.ss.android.ugc.aweme.utils.AnchorChecker.OnCheckStateListener
                        public final void onChecked(AnchorChecker.CheckState checkState) {
                            Intrinsics.checkNotNullParameter(checkState, "checkState");
                            String str2 = poiPublishExtension2.d;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("checkState: ");
                            sb.append(checkState.getClass().getName());
                            ALog.d(str2, StringBuilderCache.release(sb));
                            if (checkState instanceof AnchorChecker.CheckState.Success) {
                                C20832116Xc c20832116Xc = poiPublishExtension2.p;
                                if (c20832116Xc != null) {
                                    c20832116Xc.LIZLLL(false);
                                }
                                PoiPublishExtension.this.a.y = pOIModel;
                                this.LJI(poiItem, z, str);
                                if (poiPublishExtension2.LJIIJJI()) {
                                    this.LIZIZ();
                                    return;
                                }
                                return;
                            }
                            if (!(checkState instanceof AnchorChecker.CheckState.Cancel) && !(checkState instanceof AnchorChecker.CheckState.Fail)) {
                                if (checkState instanceof AnchorChecker.CheckState.Checking) {
                                    ALog.d(poiPublishExtension2.d, "正在鉴权");
                                    C20832116Xc c20832116Xc2 = poiPublishExtension2.p;
                                    if (c20832116Xc2 == null) {
                                        return;
                                    }
                                    c20832116Xc2.LIZLLL(true);
                                    return;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            ALog.d(poiPublishExtension2.d, "鉴权失败");
                            poiPublishExtension2.LJIIZILJ(true);
                        }
                    });
                    return;
                }
                return;
            }
            LJI(poiItem, z, str);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static com.ss.android.ugc.aweme.utils.AnchorChecker.ExtraData.PoiData LIZJ(com.ss.android.ugc.aweme.poi.anchor.PoiAnchorType r7, com.ss.android.ugc.aweme.poi.bean.SearchTab r8, com.ss.android.ugc.aweme.poi.model.PoiStruct r9, X.C1490100olp r10) {
            /*
                com.ss.android.ugc.aweme.utils.AnchorChecker$ExtraData$PoiData r1 = new com.ss.android.ugc.aweme.utils.AnchorChecker$ExtraData$PoiData
                r4 = 0
                if (r10 == 0) goto L2e
                X.0bD8 r0 = r10.LIZ()
                if (r0 == 0) goto L46
                java.util.List r2 = r0.LIZIZ()
                if (r2 == 0) goto L46
                java.lang.String r3 = ","
                r6 = 0
                r0 = 105(0x69, float:1.47E-43)
                kotlin.jvm.internal.AFLambdaS389S0000000_31 r8 = kotlin.jvm.internal.AFLambdaS389S0000000_31.get$arr$(r0)
                kotlin.jvm.internal.AFLambdaS389S0000000_31 r8 = (kotlin.jvm.internal.AFLambdaS389S0000000_31) r8
                r9 = 30
                r5 = r4
                r7 = r4
                r10 = r4
                java.lang.String r2 = kotlin.collections.CollectionsKt.joinToString$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            L25:
                r0 = 3
                java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            L2a:
                r1.<init>(r2, r4)
                return r1
            L2e:
                if (r9 == 0) goto L46
                java.lang.String r2 = r9.poiId
            L32:
                com.ss.android.ugc.aweme.poi.anchor.PoiAnchorType r0 = com.ss.android.ugc.aweme.poi.anchor.PoiAnchorType.Store
                if (r7 == r0) goto L44
                com.ss.android.ugc.aweme.poi.bean.SearchTab r0 = com.ss.android.ugc.aweme.poi.bean.SearchTab.Store
                if (r8 == r0) goto L44
                boolean r0 = r9.isCommerceIntention
                if (r0 != 0) goto L44
                r0 = 1
            L3f:
                java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
                goto L2a
            L44:
                r0 = 2
                goto L3f
            L46:
                r2 = r4
                if (r10 != 0) goto L25
                if (r9 == 0) goto L2a
                goto L32
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension.SelectedPoi.LIZJ(com.ss.android.ugc.aweme.poi.anchor.PoiAnchorType, com.ss.android.ugc.aweme.poi.bean.SearchTab, com.ss.android.ugc.aweme.poi.model.PoiStruct, X.0olp):com.ss.android.ugc.aweme.utils.AnchorChecker$ExtraData$PoiData");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:105:0x01ce  */
        /* JADX WARN: Removed duplicated region for block: B:121:0x0262  */
        /* JADX WARN: Removed duplicated region for block: B:220:0x0416  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0112  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0114  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0120  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0122  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x016b  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0172  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0176  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0184  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0186  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0188  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJIIJ(com.ss.android.ugc.aweme.poi.model.PoiStruct r45, X.C1490100olp r46, com.ss.android.ugc.aweme.poi.bean.PoiCpsInfo r47, com.ss.android.ugc.aweme.poi.anchor.PoiAnchorType r48, java.lang.String r49, java.util.Map<java.lang.String, java.lang.String> r50, java.util.Map<java.lang.String, java.lang.String> r51, java.util.Map<java.lang.String, ? extends java.lang.Object> r52) {
            /*
                Method dump skipped, instructions count: 1094
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension.SelectedPoi.LJIIJ(com.ss.android.ugc.aweme.poi.model.PoiStruct, X.0olp, com.ss.android.ugc.aweme.poi.bean.PoiCpsInfo, com.ss.android.ugc.aweme.poi.anchor.PoiAnchorType, java.lang.String, java.util.Map, java.util.Map, java.util.Map):void");
        }

        public final void LJIILLIIL(final PoiStruct poiStruct, final C1490100olp c1490100olp, final PoiCpsInfo poiCpsInfo, final SearchTab tapId, final String str, final String str2, final Map<String, String> map, final Map<String, String> map2, final Map<String, ? extends Object> map3) {
            Intrinsics.checkNotNullParameter(tapId, "tapId");
            if (PoiPublishExtension.this.LJIILLIIL()) {
                PoiPublishExtension poiPublishExtension = PoiPublishExtension.this;
                final POIModel pOIModel = poiPublishExtension.a.y;
                poiPublishExtension.n.LIZ();
                AnchorChecker anchorChecker = PoiPublishExtension.this.LJIIL().getExtensionDataRepo().getUpdateAnchor().getAnchorChecker();
                if (anchorChecker != null) {
                    AnchorTransData anchorTransData = new AnchorTransData("unknown", AnchorBusinessType.POI.getTYPE(), "", "", "", 0, "", null, null);
                    AnchorChecker.ExtraData.PoiData poiDataLIZJ = LIZJ(null, tapId, poiStruct, c1490100olp);
                    final PoiPublishExtension poiPublishExtension2 = PoiPublishExtension.this;
                    anchorChecker.LIZ(anchorTransData, poiDataLIZJ, new AnchorChecker.OnCheckStateListener() { // from class: X.16Xi
                        @Override // com.ss.android.ugc.aweme.utils.AnchorChecker.OnCheckStateListener
                        public final void onChecked(AnchorChecker.CheckState checkState) {
                            Intrinsics.checkNotNullParameter(checkState, "checkState");
                            String str3 = poiPublishExtension2.d;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("checkState: ");
                            sb.append(checkState.getClass().getName());
                            ALog.d(str3, StringBuilderCache.release(sb));
                            if (checkState instanceof AnchorChecker.CheckState.Success) {
                                C20832116Xc c20832116Xc = poiPublishExtension2.p;
                                if (c20832116Xc != null) {
                                    c20832116Xc.LIZLLL(false);
                                }
                                PoiPublishExtension.this.a.y = pOIModel;
                                this.LJII(poiStruct, c1490100olp, poiCpsInfo, tapId, str, str2, map, map2, map3);
                                this.LJIILJJIL = null;
                                if (poiPublishExtension2.LJIIJJI()) {
                                    this.LIZIZ();
                                    return;
                                }
                                return;
                            }
                            if (!(checkState instanceof AnchorChecker.CheckState.Cancel) && !(checkState instanceof AnchorChecker.CheckState.Fail)) {
                                if (checkState instanceof AnchorChecker.CheckState.Checking) {
                                    ALog.d(poiPublishExtension2.d, "正在鉴权");
                                    C20832116Xc c20832116Xc2 = poiPublishExtension2.p;
                                    if (c20832116Xc2 != null) {
                                        c20832116Xc2.LIZLLL(true);
                                    }
                                    this.LJIILJJIL = poiStruct;
                                    return;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            ALog.d(poiPublishExtension2.d, "鉴权失败");
                            poiPublishExtension2.LJIIZILJ(true);
                            this.LJIILJJIL = null;
                        }
                    });
                    return;
                }
                return;
            }
            LJII(poiStruct, c1490100olp, poiCpsInfo, tapId, str, str2, map, map2, map3);
        }

        public final void LJII(PoiStruct poiStruct, C1490100olp c1490100olp, PoiCpsInfo poiCpsInfo, SearchTab tapId, String str, String str2, Map<String, String> map, Map<String, String> map2, Map<String, ? extends Object> map3) {
            PoiAnchorType poiAnchorType;
            String str3;
            Object obj;
            String str4;
            Intrinsics.checkNotNullParameter(tapId, "tapId");
            if (c1490100olp != null) {
                poiAnchorType = PoiAnchorType.Category;
            } else if (tapId == SearchTab.Store) {
                poiAnchorType = PoiAnchorType.Store;
            } else if (tapId == SearchTab.Location) {
                poiAnchorType = PoiAnchorType.Location;
            } else {
                poiAnchorType = PoiAnchorType.Other;
            }
            LJIIJ(poiStruct, c1490100olp, poiCpsInfo, poiAnchorType, str, map, map2, map3);
            String strLIZ = C1903760zX1.LIZ("keyword", poiStruct);
            String str5 = "";
            if (strLIZ == null) {
                strLIZ = "";
            }
            if (TextUtils.isEmpty(strLIZ)) {
                str3 = "default_search_poi";
            } else {
                str3 = "search_poi";
            }
            this.LJIIJJI = str3;
            C16XY c16xy = PoiPublishExtension.this.k;
            c16xy.LIZJ = poiStruct;
            c16xy.LJI = true;
            String str6 = null;
            if (map3 != null) {
                obj = map3.get("anchor_add_method");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str6 = (String) obj;
            }
            if (poiAnchorType == PoiAnchorType.Category && c1490100olp != null && c1490100olp.LJI) {
                str6 = "add_default";
            } else if (str6 == null || !StringExtKt.isNotNullOrEmpty(str6)) {
                str6 = "add_poi";
            }
            this.LJIIIZ = str6;
            this.LJIIJ = false;
            if (poiStruct == null) {
                return;
            }
            PoiPublishExtension poiPublishExtension = PoiPublishExtension.this;
            C16XY c16xy2 = poiPublishExtension.k;
            if (str != null) {
                str5 = str;
            }
            if (poiPublishExtension.B == AVPublishContentType.EditAweme) {
                str4 = "video_edit_page";
            } else {
                str4 = "video_post_page";
            }
            c16xy2.LIZIZ(poiStruct, str5, str2, str4, true, C16XT.Zk1(poiPublishExtension.a).getLabel(), poiAnchorType, map2, this.LJFF);
            C1534150pus.LIZJ.getClass();
            C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
            String str7 = poiStruct.poiId;
            c1534150pusLIZ.getClass();
            c1534150pusLIZ.LIZ(PoiOperationType.SELECT_POI_FROM_LIST, str7);
        }

        public final void LJFF(POIModel pOIModel, PoiStruct poiStruct, C1490100olp c1490100olp, PoiCpsInfo cps, PoiAnchorType tab, String str, String str2, boolean z, String addMethod, Map<String, String> map) {
            Map<String, String> publishParams;
            Map<String, String> extra;
            String str3;
            PoiAnchorType poiAnchorType;
            Map<String, String> extra2;
            Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
            Intrinsics.checkNotNullParameter(cps, "cps");
            Intrinsics.checkNotNullParameter(tab, "tab");
            Intrinsics.checkNotNullParameter(addMethod, "addMethod");
            String str4 = null;
            if (pOIModel != null) {
                publishParams = pOIModel.getPublishParams();
            } else {
                publishParams = null;
            }
            LJIIJ(poiStruct, c1490100olp, cps, tab, str, publishParams, map, null);
            PoiPublishExtension poiPublishExtension = PoiPublishExtension.this;
            C16XY c16xy = poiPublishExtension.k;
            c16xy.LIZJ = poiStruct;
            c16xy.LJI = false;
            String str5 = poiPublishExtension.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateFromPoiModel, isFromDraft:");
            sb.append(z);
            sb.append(", defaultRule:");
            sb.append(str2);
            ALog.d(str5, StringBuilderCache.release(sb));
            String str6 = "mini_auto_add";
            boolean zAreEqual = Intrinsics.areEqual("mini_auto_add", addMethod);
            boolean zAreEqual2 = Intrinsics.areEqual("add_life_publish_tool", addMethod);
            String str7 = "open_platform_tool";
            boolean zAreEqual3 = Intrinsics.areEqual("open_platform_tool", addMethod);
            boolean zAreEqual4 = Intrinsics.areEqual("add_xingtu", addMethod);
            if (pOIModel != null && (extra2 = pOIModel.getExtra()) != null) {
                str4 = extra2.get("from_composer_schema");
            }
            boolean zAreEqual5 = Intrinsics.areEqual(str4, "true");
            boolean zAreEqual6 = Intrinsics.areEqual(PoiPublishExtension.this.a.B, "click_ugc_footprint");
            if (z) {
                str6 = "caogao";
            } else if (!zAreEqual && !zAreEqual3) {
                str6 = zAreEqual2 ? "add_life_publish_tool" : zAreEqual4 ? "add_xingtu" : zAreEqual5 ? addMethod : LJIILIIL(str2, poiStruct) ? "add_default" : zAreEqual6 ? PoiPublishExtension.this.a.B : "add_poi";
            }
            this.LJIIIZ = str6;
            this.LJIIJ = zAreEqual5;
            if (zAreEqual2) {
                this.LJIIJJI = "add_life_publish_tool";
                return;
            }
            if (zAreEqual4) {
                this.LJIIJJI = "add_xingtu_poi";
                if (poiStruct.isCommerceIntention) {
                    poiAnchorType = PoiAnchorType.Store;
                } else {
                    poiAnchorType = PoiAnchorType.Location;
                }
                PoiPublishExtension poiPublishExtension2 = PoiPublishExtension.this;
                poiPublishExtension2.k.LIZIZ(poiStruct, "", "", "video_post_page", false, C16XT.Zk1(poiPublishExtension2.a).getLabel(), poiAnchorType, null, null);
                return;
            }
            String str8 = "";
            if (zAreEqual5) {
                if (pOIModel != null && (extra = pOIModel.getExtra()) != null && (str3 = extra.get("enter_method")) != null) {
                    str8 = str3;
                }
                this.LJIIJJI = str8;
                return;
            }
            if (zAreEqual6) {
                String str9 = PoiPublishExtension.this.a.B;
                if (str9 != null) {
                    str8 = str9;
                }
                this.LJIIJJI = str8;
                return;
            }
            if (!zAreEqual3 && !zAreEqual) {
                str7 = "recommend_poi";
            }
            this.LJIIJJI = str7;
        }

        public final void LJIILJJIL(final POIModel pOIModel, final PoiStruct poiStruct, final C1490100olp c1490100olp, final PoiCpsInfo cps, final PoiAnchorType tab, final String str, final String str2, final boolean z, final String addMethod, final Map<String, String> map, boolean z2, Integer num, final boolean z3) {
            boolean z4;
            Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
            Intrinsics.checkNotNullParameter(cps, "cps");
            Intrinsics.checkNotNullParameter(tab, "tab");
            Intrinsics.checkNotNullParameter(addMethod, "addMethod");
            if (PoiPublishExtension.this.LJIILLIIL()) {
                PoiPublishExtension.this.n.LIZ();
                AnchorChecker anchorChecker = PoiPublishExtension.this.LJIIL().getExtensionDataRepo().getUpdateAnchor().getAnchorChecker();
                if (anchorChecker != null) {
                    AnchorTransData anchorTransData = new AnchorTransData("unknown", AnchorBusinessType.POI.getTYPE(), "", "", "", 0, "", null, null);
                    if (num != null && num.intValue() == 6) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    anchorTransData.setAddFromPoiTaskExtension(z4);
                    anchorTransData.setDontCheckPermission(z2);
                    AnchorChecker.ExtraData.PoiData poiDataLIZJ = LIZJ(tab, null, poiStruct, c1490100olp);
                    final PoiPublishExtension poiPublishExtension = PoiPublishExtension.this;
                    anchorChecker.LIZ(anchorTransData, poiDataLIZJ, new AnchorChecker.OnCheckStateListener() { // from class: X.16Xj
                        @Override // com.ss.android.ugc.aweme.utils.AnchorChecker.OnCheckStateListener
                        public final void onChecked(AnchorChecker.CheckState checkState) {
                            Intrinsics.checkNotNullParameter(checkState, "checkState");
                            String str3 = poiPublishExtension.d;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("checkState: ");
                            sb.append(checkState.getClass().getName());
                            ALog.d(str3, StringBuilderCache.release(sb));
                            if (checkState instanceof AnchorChecker.CheckState.Success) {
                                C20832116Xc c20832116Xc = poiPublishExtension.p;
                                if (c20832116Xc != null) {
                                    c20832116Xc.LIZLLL(false);
                                }
                                C16XT c16xt = poiPublishExtension.a;
                                POIModel pOIModel2 = pOIModel;
                                c16xt.y = pOIModel2;
                                this.LJFF(pOIModel2, poiStruct, c1490100olp, cps, tab, str, str2, z, addMethod, map);
                                poiPublishExtension.LJII("add_location_show", z3);
                                return;
                            }
                            if (!(checkState instanceof AnchorChecker.CheckState.Cancel) && !(checkState instanceof AnchorChecker.CheckState.Fail)) {
                                if (checkState instanceof AnchorChecker.CheckState.Checking) {
                                    ALog.d(poiPublishExtension.d, "正在鉴权");
                                    C20832116Xc c20832116Xc2 = poiPublishExtension.p;
                                    if (c20832116Xc2 == null) {
                                        return;
                                    }
                                    c20832116Xc2.LIZLLL(true);
                                    return;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            ALog.d(poiPublishExtension.d, "鉴权失败");
                            poiPublishExtension.LJIIZILJ(true);
                            poiPublishExtension.LJII("add_location_show", z3);
                        }
                    });
                    return;
                }
                return;
            }
            LJFF(pOIModel, poiStruct, c1490100olp, cps, tab, str, str2, z, addMethod, map);
            PoiPublishExtension.this.LJII("add_location_show", z3);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ClickSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ClickSource[] $VALUES;
        public static final ClickSource NORMAL;
        public static final ClickSource REPLACE;

        public static EnumEntries<ClickSource> getEntries() {
            return $ENTRIES;
        }

        public static ClickSource[] values() {
            return (ClickSource[]) $VALUES.clone();
        }

        static {
            ClickSource clickSource = new ClickSource("NORMAL", 0);
            NORMAL = clickSource;
            ClickSource clickSource2 = new ClickSource("REPLACE", 1);
            REPLACE = clickSource2;
            ClickSource[] clickSourceArr = {clickSource, clickSource2};
            $VALUES = clickSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(clickSourceArr);
        }

        public static ClickSource valueOf(String str) {
            return (ClickSource) Enum.valueOf(ClickSource.class, str);
        }

        public ClickSource(String str, int i) {
        }
    }

    public final boolean LJIIJJI() {
        return ((Boolean) this.K.getValue()).booleanValue();
    }

    public final ExtensionMisc LJIIL() {
        ExtensionMisc extensionMisc = this.f;
        if (extensionMisc != null) {
            return extensionMisc;
        }
        Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
        return null;
    }

    public final Context LJIJJ() {
        AVPublishExtensionComponent aVPublishExtensionComponent = this.u;
        if (aVPublishExtensionComponent != null) {
            return aVPublishExtensionComponent.getComponentContext();
        }
        return null;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return (Lifecycle) this.Q.getValue();
    }

    public final void LJFF() {
        ExtensionDataRepo extensionDataRepo = null;
        this.o = null;
        EventBusWrapper.post(new C16YH(null));
        if (LJIIJJI()) {
            ExtensionDataRepo extensionDataRepo2 = this.e;
            if (extensionDataRepo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
            } else {
                extensionDataRepo = extensionDataRepo2;
            }
            extensionDataRepo.isPoiGoodsAdd().setValue(Boolean.FALSE);
        }
    }

    public final boolean LJIILLIIL() {
        if (LJIIL().getExtensionDataRepo().getUpdateAnchor().getAnchorChecker() != null && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsPermissionCheckOpen()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        this.a.r.removeObserver(this.L);
        this.a.s.removeObserver(this.M);
        this.a.u.removeObserver(this.N);
        this.w.LIZLLL();
        RefreshAnchorListLogic refreshAnchorListLogic = this.x;
        EventCenter.unregisterJsEventSubscriber("event_user_type_changed", refreshAnchorListLogic.LIZJ);
        EventBusWrapper.unregister(refreshAnchorListLogic);
        this.G = false;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void show() {
        if (LIZLLL() && !this.a.cl1() && !this.a.fl1()) {
            C1534150pus.LIZJ.getClass();
            C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
            c1534150pusLIZ.getClass();
            c1534150pusLIZ.LIZ(PoiOperationType.OPEN_POI_LIST, "");
            LJIILL(ClickSource.NORMAL);
            this.k.LIZJ();
        }
    }

    public final boolean LIZIZ() {
        boolean z;
        boolean z2;
        Object objLJIJJ = LJIJJ();
        if (objLJIJJ == null) {
            objLJIJJ = Boolean.FALSE;
        }
        boolean zIsExifPermissionSwitchOn = SettingServiceImpl.LIZ().isExifPermissionSwitchOn();
        IPublishService.IPublishDataContainer publishDataContainer = LJIIL().getPublishDataContainer();
        if (publishDataContainer != null && publishDataContainer.hJ()) {
            z = true;
        } else {
            z = false;
        }
        if (Build.VERSION.SDK_INT >= 29 && ContextCompat.checkSelfPermission((Context) objLJIJJ, "android.permission.ACCESS_MEDIA_LOCATION") != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (1 == ((Number) AppendExifLocationToRecommendExperiment.LIZ.getValue()).intValue() && z && zIsExifPermissionSwitchOn && ((Boolean) this.a.w.getValue()).booleanValue() && !z2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final PoiPublishModel provideExtensionData() {
        C16YZ publishExtensionDataContainer;
        CommerceModel commerceModel;
        Anchor anchor;
        Map<String, String> lifePublishFinishParams;
        String str;
        AnchorTransData anchorTransData = this.o;
        if (anchorTransData != null && anchorTransData.getBusinessType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE() && this.I != null && (publishExtensionDataContainer = LJIIL().getPublishExtensionDataContainer()) != null && (commerceModel = publishExtensionDataContainer.getCommerceModel()) != null && (anchor = commerceModel.getAnchor()) != null && (lifePublishFinishParams = anchor.getLifePublishFinishParams()) != null) {
            if (this.I == ClickSource.REPLACE) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            lifePublishFinishParams.put("is_cancel_tag_add_poi", str);
        }
        final C16XW c16xw = this.a.c;
        return new PoiPublishModel() { // from class: X.16XX
            @Override // com.ss.android.ugc.aweme.services.publish.PoiPublishModel
            public final POIModel getPoiModel() {
                return this.LIZ.LJIILIIL();
            }

            @Override // com.ss.android.ugc.aweme.services.publish.PoiPublishModel
            public final String getLatitude() {
                C16XW c16xw2 = c16xw;
                if (c16xw2 != null) {
                    return c16xw2.LIZ;
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.services.publish.PoiPublishModel
            public final String getLongitude() {
                C16XW c16xw2 = c16xw;
                if (c16xw2 != null) {
                    return c16xw2.LIZIZ;
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.services.publish.PoiPublishModel
            public final Map<String, String> getExtraParams() {
                String str2;
                C16XY c16xy = this.LIZ.k;
                c16xy.getClass();
                HashMap map = new HashMap();
                String str3 = "2";
                map.put("event", "2");
                if (c16xy.LIZJ == null && (((str2 = c16xy.LIZLLL) != null || (str2 = c16xy.LJ) != null) && !TextUtils.isEmpty(str2))) {
                    map.put("logid", new JSONObject(str2).optString("impr_id"));
                }
                PoiStruct poiStruct = c16xy.LIZJ;
                if (poiStruct != null) {
                    String str4 = poiStruct.poiId;
                    if (str4 == null) {
                        str4 = "";
                    }
                    map.put("poi_id", str4);
                    String strLIZ = C1903760zX1.LIZ("event", poiStruct);
                    if (strLIZ != null) {
                        str3 = strLIZ;
                    }
                    map.put("event", str3);
                    String strLIZ2 = C1903760zX1.LIZ("logpb", poiStruct);
                    if (strLIZ2 != null && !TextUtils.isEmpty(strLIZ2)) {
                        map.put("logid", new JSONObject(strLIZ2).optString("impr_id"));
                    }
                }
                return map;
            }

            @Override // com.ss.android.ugc.aweme.services.publish.PoiPublishModel
            public final HashMap<String, String> getServerMobParams() {
                C16XY c16xy = this.LIZ.k;
                c16xy.getClass();
                HashMap<String, String> map = new HashMap<>();
                PoiStruct poiStruct = c16xy.LIZJ;
                if (poiStruct != null) {
                    if (poiStruct.getDistance() != null) {
                        String distance = poiStruct.getDistance();
                        Intrinsics.checkNotNull(distance);
                        map.put("distance_info", distance);
                    }
                    map.put("poi_label_type", String.valueOf(poiStruct.getPoiSubTitleType()));
                    map.put("poi_type", String.valueOf(poiStruct.poiType));
                    map.put("poi_backend_type_code", poiStruct.getBackendTypeCode());
                }
                return map;
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x009b  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00a7  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00b1  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x017d  */
            /* JADX WARN: Removed duplicated region for block: B:86:0x018a  */
            /* JADX WARN: Removed duplicated region for block: B:87:0x018d  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x0190  */
            @Override // com.ss.android.ugc.aweme.services.publish.PoiPublishModel
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> getMobParams() {
                /*
                    Method dump skipped, instructions count: 439
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C16XX.getMobParams():java.util.Map");
            }
        };
    }

    public final boolean LIZLLL() {
        boolean z;
        ICommercializeGlueService iCommercializeGlueServiceLJJIFFI;
        ExtensionDataRepo extensionDataRepo = this.e;
        ExtensionDataRepo extensionDataRepo2 = null;
        if (extensionDataRepo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
            extensionDataRepo = null;
        }
        AnchorChecker anchorChecker = extensionDataRepo.getUpdateAnchor().getAnchorChecker();
        if (anchorChecker != null && anchorChecker.isChecking()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LJJII(R.string.__res_0x7f1116ec);
            return false;
        }
        C20832116Xc c20832116Xc = this.p;
        if (c20832116Xc == null) {
            return false;
        }
        if (c20832116Xc.k) {
            return true;
        }
        ExtensionDataRepo extensionDataRepo3 = this.e;
        if (extensionDataRepo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
            extensionDataRepo3 = null;
        }
        if (C20833016Xl.LIZ(extensionDataRepo3)) {
            if (!this.n.LJIIL()) {
                LJJII(R.string.__res_0x7f116ae1);
            } else {
                LJJII(R.string.__res_0x7f116ae0);
                return false;
            }
        } else {
            ExtensionDataRepo extensionDataRepo4 = this.e;
            if (extensionDataRepo4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                extensionDataRepo4 = null;
            }
            Boolean value = extensionDataRepo4.isGoodsAdd().getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool)) {
                LJJII(R.string.__res_0x7f111823);
                return false;
            }
            ExtensionDataRepo extensionDataRepo5 = this.e;
            if (extensionDataRepo5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                extensionDataRepo5 = null;
            }
            if (Intrinsics.areEqual(extensionDataRepo5.isECAnchorAdd().getValue(), bool)) {
                LJJII(R.string.__res_0x7f1116ec);
                return false;
            }
            if (this.f11666m.LIZ() || ((iCommercializeGlueServiceLJJIFFI = CommercializeGlueService.LJJIFFI()) != null && iCommercializeGlueServiceLJJIFFI.LJIIIZ())) {
                LJJII(R.string.__res_0x7f1185b0);
                return false;
            }
            ExtensionDataRepo extensionDataRepo6 = this.e;
            if (extensionDataRepo6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
            } else {
                extensionDataRepo2 = extensionDataRepo6;
            }
            if (extensionDataRepo2.getUpdateAnchor().getValue() != null) {
                LJJIII(R.string.__res_0x7f112164);
                return false;
            }
            ExtensionDataRepo extensionDataRepo7 = this.f11666m.LIZ;
            if (extensionDataRepo7 != null && Intrinsics.areEqual(extensionDataRepo7.getEnterpriseMarketingToolState().getValue(), bool) && Intrinsics.areEqual(extensionDataRepo7.getEnterpriseMarketingToolSelected().getValue(), bool)) {
                LJJIII(R.string.__res_0x7f112b8f);
                return false;
            }
        }
        return false;
    }

    public final POIModel LJIILIIL() {
        String json;
        Keva repo;
        String str;
        POIModel pOIModel = this.a.y;
        String value = null;
        if (pOIModel == null) {
            return null;
        }
        C1490100olp c1490100olp = this.n.LIZJ;
        String str2 = "";
        if (c1490100olp == null) {
            json = "";
        } else {
            json = GsonProtectorUtils.toJson(C09E0.LIZ(), c1490100olp);
        }
        pOIModel.setPoiListInfo(json);
        pOIModel.setPoiTabId(this.n.LJII.getValue());
        PoiCpsInfo poiCpsInfo = this.n.LJ;
        if (poiCpsInfo != null) {
            value = poiCpsInfo.getValue();
        }
        pOIModel.setPoiCpsInfo(value);
        pOIModel.setSearchRegionType(this.n.LIZLLL);
        Map<String, String> extra = pOIModel.getExtra();
        extra.put("add_method", this.n.LJIIIZ());
        String creationId = LJIIL().getMobParam().getCreationId();
        if (creationId != null) {
            str2 = creationId;
        }
        extra.put("creation_id", str2);
        extra.put("life_anchor_type", this.n.LJIIIIZZ.getLabel());
        extra.put("user_type", C16XT.Zk1(this.a).getLabel());
        ClickSource clickSource = this.I;
        if (clickSource != null) {
            if (clickSource == ClickSource.REPLACE) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            extra.put("is_cancel_tag_add_poi", str);
        }
        String str3 = this.a.F;
        if (str3 != null && str3.length() > 0) {
            extra.put("life_anchor_params", str3);
        }
        if ((!TextUtils.isEmpty(pOIModel.getSelectPoiId()) || !TextUtils.isEmpty(pOIModel.getSourcePoiId())) && (repo = Keva.getRepo("poi_repo")) != null) {
            repo.storeInt("video_patch_poi_count", 0);
        }
        return pOIModel;
    }

    public final boolean LJJI() {
        boolean z;
        String strOptString;
        boolean z2;
        boolean z3;
        Anchor anchor;
        if (!((Boolean) this.a.v.getValue()).booleanValue() && Intrinsics.areEqual("video_post_page", LJIIL().getMobParam().getEnterFrom())) {
            z = true;
        } else {
            z = false;
        }
        String activityExtraJson = LJIIL().getActivityExtraJson();
        AhaUtil.Companion.getClass();
        JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(activityExtraJson);
        String strOptString2 = null;
        if (jSONObjectString2JSONObject != null) {
            strOptString = jSONObjectString2JSONObject.optString("shoot_way");
            strOptString2 = jSONObjectString2JSONObject.optString("task_id");
        } else {
            strOptString = null;
        }
        POIModel pOIModel = this.a.y;
        if (pOIModel != null && (!TextUtils.isEmpty(pOIModel.getSelectPoiId()) || C20832416Xf.LIZJ(pOIModel) != null)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (TextUtils.equals(strOptString, "life_service_recruitment_task") && !TextUtils.isEmpty(strOptString2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.l = z3;
        if (!z && (((anchor = this.a.n) == null || anchor.getType() != AnchorBusinessType.ORDER_SHOW_ANCHOR.getTYPE()) && (!this.l || z2))) {
            return true;
        }
        return false;
    }

    public final void LJJIIJ() {
        String contentText;
        String str;
        String strYI;
        List<List<String>> listQp;
        Object next;
        String creationId = LJIIL().getMobParam().getCreationId();
        String str2 = "";
        if (creationId == null) {
            creationId = "";
        }
        HashMap map = new HashMap();
        C16YZ publishExtensionDataContainer = LJIIL().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (contentText = publishExtensionDataContainer.getContentText()) == null) {
            contentText = "";
        }
        map.put(MiPushMessage.KEY_TITLE, contentText);
        C16YZ publishExtensionDataContainer2 = LJIIL().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer2 == null || (listQp = publishExtensionDataContainer2.Qp()) == null) {
            str = "";
        } else {
            Iterator<T> it = listQp.iterator();
            str = "";
            while (it.hasNext()) {
                List list = (List) it.next();
                Intrinsics.checkNotNull(list);
                Iterator it2 = list.iterator();
                if (!it2.hasNext()) {
                    next = null;
                } else {
                    next = it2.next();
                    while (it2.hasNext()) {
                        String str3 = (String) it2.next();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((String) next);
                        sb.append((char) 12290);
                        sb.append(str3);
                        next = StringBuilderCache.release(sb);
                    }
                }
                String strRelease = (String) next;
                if (strRelease != null) {
                    if (!StringsKt__StringsKt.isBlank(str)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append((char) 12290);
                        sb2.append(strRelease);
                        strRelease = StringBuilderCache.release(sb2);
                        if (strRelease == null) {
                        }
                    }
                    str = strRelease;
                }
            }
        }
        map.put("auto_asr", str);
        C16YZ publishExtensionDataContainer3 = LJIIL().getPublishExtensionDataContainer();
        if (publishExtensionDataContainer3 != null && (strYI = publishExtensionDataContainer3.yI()) != null) {
            str2 = strYI;
        }
        map.put("default_video_uri", str2);
        map.put("is_image_album_style", Integer.valueOf(C1183904dO.LIZIZ(LJIIL().getContentType())));
        ((IPoiFrameAPI) this.f11664J.getValue()).LIZ(creationId, map);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreateFinish() {
        String strLJ;
        boolean zBooleanValue;
        C16YZ publishExtensionDataContainer;
        BaseShortVideoContext baseShortVideoContextSE;
        EditReportModel editReportModel;
        String activityExtraJson;
        BaseShortVideoContext baseShortVideoContextSE2;
        EditReportModel editReportModel2;
        String activityMobJson;
        String string;
        String lowerCase;
        POIModel pOIModel = this.a.y;
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateFinish, model:");
        String str2 = null;
        if (pOIModel != null) {
            strLJ = C20832416Xf.LJ(pOIModel);
        } else {
            strLJ = null;
        }
        sb.append(strLJ);
        ALog.d(str, StringBuilderCache.release(sb));
        if (pOIModel != null) {
            LJ(true);
        }
        if (!Intrinsics.areEqual(LJIIL().getFromDraft(), Boolean.TRUE)) {
            String shootWay = LJIIL().getMobParam().getShootWay();
            if (shootWay != null) {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                lowerCase = shootWay.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            boolean zAreEqual = Intrinsics.areEqual("poi_page", lowerCase);
            boolean zAreEqual2 = Intrinsics.areEqual("poi_scan", lowerCase);
            if (zAreEqual || zAreEqual2) {
                str2 = "scan";
            }
        }
        if (pOIModel != null && (publishExtensionDataContainer = LJIIL().getPublishExtensionDataContainer()) != null && (baseShortVideoContextSE = publishExtensionDataContainer.sE()) != null && (editReportModel = baseShortVideoContextSE.getEditReportModel()) != null && (activityExtraJson = editReportModel.getActivityExtraJson()) != null && !TextUtils.isEmpty(activityExtraJson)) {
            try {
                JSONObject jSONObject = new JSONObject(activityExtraJson);
                if (jSONObject.has("life_scene_type")) {
                    if (Intrinsics.areEqual("life_publish_tool", jSONObject.get("life_scene_type"))) {
                        pOIModel.getExtra().put("add_method", "add_life_publish_tool");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C16YZ publishExtensionDataContainer2 = LJIIL().getPublishExtensionDataContainer();
                        if (publishExtensionDataContainer2 != null && (baseShortVideoContextSE2 = publishExtensionDataContainer2.sE()) != null && (editReportModel2 = baseShortVideoContextSE2.getEditReportModel()) != null && (activityMobJson = editReportModel2.getActivityMobJson()) != null) {
                            try {
                                JSONObject jSONObject2 = new JSONObject(activityMobJson);
                                Iterator<String> itKeys = jSONObject2.keys();
                                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    Object objOpt = jSONObject2.opt(next);
                                    if (objOpt != null && (string = objOpt.toString()) != null) {
                                        linkedHashMap.put(next, string);
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.p.pu.poi8", "gloclifpubtoomp", "java/lang/Throwable", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(th);
                            }
                        }
                        pOIModel.setPoiSelectParams(linkedHashMap);
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.an.p.pu.poi8", "isloclifpubtoosce2", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(th2);
            }
        }
        Boolean fromDraft = LJIIL().getFromDraft();
        if (fromDraft != null) {
            zBooleanValue = fromDraft.booleanValue();
        } else {
            zBooleanValue = false;
        }
        LJJIIJZLJL(pOIModel, str2, zBooleanValue, LJIIL().getFromReedit(), null);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPoiExtension
    public final void setIsSimpleStepMode(boolean z) {
        this.k.LJII = z;
    }

    public final void LJJII(int i) {
        Context contextLJIJJ = LJIJJ();
        if (contextLJIJJ == null) {
            return;
        }
        DuxToast.showText(contextLJIJJ, i);
    }

    public static PoiAnchorType LJJIFFI(POIModel pOIModel) {
        Map<String, String> extra;
        String strLIZJ;
        PoiAnchorType poiAnchorTypeLIZ;
        if (pOIModel == null || (extra = pOIModel.getExtra()) == null || (strLIZJ = C488301oU.LIZJ(extra, "life_anchor_type")) == null || (poiAnchorTypeLIZ = C20831416Wv.LIZ(strLIZJ)) == null) {
            return PoiAnchorType.Location;
        }
        return poiAnchorTypeLIZ;
    }

    public final boolean LJ(boolean z) {
        C16XD c16xd = this.b;
        AnchorPublishScene anchorPublishScene = AnchorPublishScene.Poi;
        boolean zLIZIZ = c16xd.LIZIZ(anchorPublishScene);
        if (!zLIZIZ && z) {
            this.b.LIZJ(anchorPublishScene);
        }
        return zLIZIZ;
    }

    public final void LJIIIZ(LocalLifePoinInfoResult localLifePoinInfoResult) {
        String trackInfo;
        if (localLifePoinInfoResult == null || (trackInfo = localLifePoinInfoResult.getTrackInfo()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new PoiPublishExtension$fillEventParams$1$1(this, trackInfo, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putSerializable("poiStruct", this.n.LIZ);
        outState.putLong("destroyTime", System.currentTimeMillis());
    }

    public final void LIZ(HashMap<String, String> map) {
        C16YZ publishExtensionDataContainer;
        CommerceModel commerceModel;
        Anchor anchor;
        Map<String, String> lifePublishFinishParams;
        Map<String, String> poiSelectParams;
        if (map != null) {
            POIModel pOIModelLJIILIIL = LJIILIIL();
            if (pOIModelLJIILIIL != null && (poiSelectParams = pOIModelLJIILIIL.getPoiSelectParams()) != null) {
                poiSelectParams.putAll(map);
            }
            ExtensionMisc extensionMiscLJIIL = LJIIL();
            if (extensionMiscLJIIL != null && (publishExtensionDataContainer = extensionMiscLJIIL.getPublishExtensionDataContainer()) != null && (commerceModel = publishExtensionDataContainer.getCommerceModel()) != null && (anchor = commerceModel.getAnchor()) != null && (lifePublishFinishParams = anchor.getLifePublishFinishParams()) != null) {
                lifePublishFinishParams.putAll(map);
            }
        }
    }

    public final void LJIIZILJ(boolean z) {
        C20832116Xc c20832116Xc = this.p;
        if (c20832116Xc != null) {
            c20832116Xc.LIZLLL(false);
        }
        LJFF();
        LinearLayout linearLayout = this.q;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPoiContainer");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        this.z = false;
        this.n.LIZ();
        if (LJIIJJI() && z) {
            this.I = null;
        }
    }

    public final void LJJIII(int i) {
        Context contextLJIJJ = LJIJJ();
        if (contextLJIJJ == null) {
            return;
        }
        String string = contextLJIJJ.getString(R.string.__res_0x7f111fd7, contextLJIJJ.getString(i));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DuxToast.showText(contextLJIJJ, string);
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void doOnPublishEvent(VideoPublishEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C16XT c16xt = this.a;
        c16xt.getClass();
        if (event.isPublishSuccess()) {
            C16XR c16xr = c16xt.d;
            if (c16xr.LIZLLL) {
                boolean z = c16xr.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("display", z ? 1 : 0);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("poi_ugc_show_recommend", mapBuilder);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void refreshPoiData(C20787016Ft c20787016Ft) {
        String strLJ;
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on cps info selected, model:");
        POIModel poiModel = LJIIL().getPoiModel();
        if (poiModel != null) {
            strLJ = C20832416Xf.LJ(poiModel);
        } else {
            strLJ = null;
        }
        sb.append(strLJ);
        ALog.d(str, StringBuilderCache.release(sb));
        LJJIIJZLJL(LJIIL().getPoiModel(), null, false, false, null);
    }

    public static PoiStruct LJIIJ(POIModel pOIModel) {
        String selectPoiId;
        String sourcePoiId;
        String sourcePoiId2;
        String sourcePoiName;
        PoiBackendType poiBackendTypeLIZIZ;
        String selectPoiId2;
        String selectPoiName;
        PoiStruct poiStruct = new PoiStruct();
        String poiContentExtra = null;
        if (pOIModel != null) {
            selectPoiId = pOIModel.getSelectPoiId();
        } else {
            selectPoiId = null;
        }
        if (!TextUtils.isEmpty(selectPoiId)) {
            if (pOIModel != null) {
                selectPoiId2 = pOIModel.getSelectPoiId();
            } else {
                selectPoiId2 = null;
            }
            poiStruct.poiId = selectPoiId2;
            if (pOIModel != null) {
                selectPoiName = pOIModel.getSelectPoiName();
            } else {
                selectPoiName = null;
            }
            poiStruct.poiName = selectPoiName;
            poiStruct.address = C20832416Xf.LIZ(pOIModel);
        } else {
            if (pOIModel != null) {
                sourcePoiId = pOIModel.getSourcePoiId();
            } else {
                sourcePoiId = null;
            }
            if (!TextUtils.isEmpty(sourcePoiId)) {
                if (pOIModel != null) {
                    sourcePoiId2 = pOIModel.getSourcePoiId();
                } else {
                    sourcePoiId2 = null;
                }
                poiStruct.poiId = sourcePoiId2;
                if (pOIModel != null) {
                    sourcePoiName = pOIModel.getSourcePoiName();
                } else {
                    sourcePoiName = null;
                }
                poiStruct.poiName = sourcePoiName;
            }
        }
        if (pOIModel != null) {
            poiBackendTypeLIZIZ = C20832416Xf.LIZIZ(pOIModel);
        } else {
            poiBackendTypeLIZIZ = null;
        }
        poiStruct.setBackendType(poiBackendTypeLIZIZ);
        Boolean bool = Boolean.FALSE;
        if (pOIModel != null) {
            poiContentExtra = pOIModel.getPoiContentExtra();
        }
        poiStruct.anchorPostExtra = new AnchorPostExtra(bool, poiContentExtra);
        return poiStruct;
    }

    public final void LJI(String str) {
        String str2;
        C16XW c16xw;
        ALog.d(this.c, "searchSpeedRecommendPoi");
        C20832116Xc c20832116Xc = this.p;
        if (c20832116Xc != null) {
            c20832116Xc.setVisibility(0);
        }
        LocationResult locationFromCache = SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-PoiPublishExtension_searchSpeedRecommendPoi_get_lanti_from_cache"));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/aweme/v1/poi/recommend/");
        linkedHashMap.put("type", "send");
        LJIJJLI("anchor_api_request", linkedHashMap);
        if (this.B == AVPublishContentType.EditAweme) {
            str2 = "reedit_page";
        } else {
            str2 = "post_page";
        }
        C16XT c16xt = this.a;
        boolean zIsShootHome = LJIIL().isShootHome();
        String creationId = LJIIL().getMobParam().getCreationId();
        String shootWay = LJIIL().getMobParam().getShootWay();
        c16xt.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestRecommendPoi, createId:");
        sb.append(creationId);
        ALog.d("PoiPublishExtension", StringBuilderCache.release(sb));
        if (locationFromCache != null) {
            String[] strArrLIZ = C160L.LIZ(locationFromCache);
            String str3 = strArrLIZ[0];
            Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
            String str4 = strArrLIZ[1];
            Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
            c16xw = new C16XW(str3, str4);
        } else {
            c16xw = null;
        }
        c16xt.c = c16xw;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new PoiPublishViewModel$requestRecommendPoi$1(zIsShootHome, c16xt, creationId, shootWay, str2, str, null), 3, null);
        C16XT c16xt2 = this.a;
        String shootWay2 = LJIIL().getMobParam().getShootWay();
        C16XR c16xr = c16xt2.d;
        c16xr.getClass();
        c16xr.LIZJ = SystemClock.elapsedRealtime();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PoiPublishViewModel$requestPostPermission$1(c16xt2, shootWay2, null), 3, null);
    }

    public final void LJIJI(ClickSource clickSource) {
        boolean z;
        String str;
        String strLJ;
        String str2;
        this.I = clickSource;
        if (!LIZLLL() || LJ(false)) {
            return;
        }
        Context contextLJIJJ = LJIJJ();
        C1490100olp c1490100olp = this.n.LIZJ;
        if (contextLJIJJ != null && c1490100olp != null && (strLJ = c1490100olp.LJ()) != null && strLJ.length() != 0) {
            Integer numLIZIZ = c1490100olp.LIZIZ();
            if (numLIZIZ != null && numLIZIZ.intValue() == 1) {
                String strLJFF = c1490100olp.LJFF();
                Context contextLJIJJ2 = LJIJJ();
                if (contextLJIJJ2 != null && StringExtKt.isNotNullOrEmpty(strLJFF)) {
                    DuxToast.showText(contextLJIJJ2, strLJFF);
                    return;
                }
                return;
            }
            String strLIZJ = c1490100olp.LIZJ();
            String strLJI = c1490100olp.LJI();
            if (StringExtKt.isNotNullOrEmpty(strLIZJ) && StringExtKt.isNotNullOrEmpty(strLJI)) {
                try {
                    C807910Vfu c807910Vfu = C807920Vfv.LIZ;
                    if (TextUtils.isEmpty(c807910Vfu.LIZ(strLIZJ, ""))) {
                        c807910Vfu.LIZIZ(strLIZJ, strLJI);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.poi8", "oppoilipag", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.w(this.c, "open poi list page add web param failed", e);
                }
            }
            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("poi_list_info", FormatExtensionKtKt.toJSONString(c1490100olp));
            String creationId = LJIIL().getMobParam().getCreationId();
            if (creationId == null) {
                creationId = "";
            }
            linkedHashMap.put("creation_id", creationId);
            linkedHashMap.put("anchor_add_method", this.n.LJIIIZ());
            String shootWay = LJIIL().getMobParam().getShootWay();
            if (shootWay == null) {
                shootWay = "";
            }
            linkedHashMap.put("shoot_way", shootWay);
            if (this.B == AVPublishContentType.EditAweme) {
                str2 = "reedit";
            } else {
                str2 = "publish";
            }
            linkedHashMap.put("life_scene", str2);
            linkedHashMap.put("is_image_album_style", Integer.valueOf(C1183904dO.LIZIZ(LJIIL().getContentType())));
            linkedHashMap.put("candidate_loc_base", this.a.Yk1());
            routerOpenConfig.setGlobalProps(linkedHashMap);
            Uri uri = Uri.parse(strLJ);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            BulletSdk.INSTANCE.open(contextLJIJJ, uri, routerOpenConfig, "default_bid");
            this.w.LIZ = this.P;
            return;
        }
        if (!this.a.cl1() && !this.a.fl1()) {
            SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
            TokenCert.Companion companion = TokenCert.Companion;
            LocationResult locationFromCache = instance.getLocationFromCache(companion.with("bpea-PoiPublishExtension_searchSpeedRecommendPoi_get_lanti_from_cache"));
            if (locationFromCache != null && locationFromCache.isValid()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (1 == ((Number) RequestLocationOnClickChooseLocationExperiment.LIZ.getValue()).intValue()) {
                    Context contextLJIJJ3 = LJIJJ();
                    if (this.B == AVPublishContentType.EditAweme) {
                        str = "video_edit_page";
                    } else {
                        str = "video_post_page";
                    }
                    IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                    Intrinsics.checkNotNull(contextLJIJJ3, "null cannot be cast to non-null type android.app.Activity");
                    iPoiServiceLLJJJJLIIL.LJJJJL((Activity) contextLJIJJ3, companion.with("bpea-bpea-poi_quick_request_location_permission"), str, new C15LU() { // from class: X.16Xg
                        @Override // X.C15LU
                        public final void onPermissionGranted() {
                            final PoiPublishExtension poiPublishExtension = this.a;
                            if (poiPublishExtension.LIZIZ()) {
                                ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(poiPublishExtension, 455);
                                Context contextLJIJJ4 = poiPublishExtension.LJIJJ();
                                Intrinsics.checkNotNull(contextLJIJJ4, "null cannot be cast to non-null type android.app.Activity");
                                Permissions.requestPermissions((Activity) contextLJIJJ4, new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, new PoiPublishExtension$requestAccessMediaLocationPermission$1(poiPublishExtension, aLambdaS873S0100000_42));
                                return;
                            }
                            SimpleLocationHelper instance2 = SimpleLocationHelper.Companion.getINSTANCE();
                            TokenCert tokenCertWith = TokenCert.Companion.with("bpea-poi_detail_page_try_locate_after_user_granted");
                            tokenCertWith.auth("wwac");
                            instance2.tryToLocate(tokenCertWith, new LocationCallback() { // from class: X.16Xq
                                @Override // com.ss.android.ugc.aweme.location.LocationCallback
                                public final void onLocationError(LocationException locationException) {
                                    Intrinsics.checkNotNullParameter(locationException, "locationException");
                                    PoiPublishExtension poiPublishExtension2 = poiPublishExtension;
                                    PoiPublishExtension.ClickSource clickSource2 = PoiPublishExtension.ClickSource.NORMAL;
                                    poiPublishExtension2.getClass();
                                    C1534150pus.LIZJ.getClass();
                                    C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
                                    c1534150pusLIZ.getClass();
                                    c1534150pusLIZ.LIZ(PoiOperationType.OPEN_POI_LIST, "");
                                    poiPublishExtension2.LJIILL(clickSource2);
                                    poiPublishExtension2.k.LIZJ();
                                }

                                @Override // com.ss.android.ugc.aweme.location.LocationCallback
                                public final void onLocationSuccess(LocationResult locationResult) {
                                    List<C16XU> list;
                                    PoiPublishExtension poiPublishExtension2 = poiPublishExtension;
                                    PoiPublishExtension.ClickSource clickSource2 = PoiPublishExtension.ClickSource.NORMAL;
                                    poiPublishExtension2.getClass();
                                    C1534150pus.LIZJ.getClass();
                                    C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
                                    c1534150pusLIZ.getClass();
                                    c1534150pusLIZ.LIZ(PoiOperationType.OPEN_POI_LIST, "");
                                    poiPublishExtension2.LJIILL(clickSource2);
                                    poiPublishExtension2.k.LIZJ();
                                    C20831916Xa value = poiPublishExtension.a.r.getValue();
                                    if (value != null && (list = value.LJIIIIZZ) != null && list.isEmpty() && RequestRecommendAfterHasPermissionExperiment.LIZ()) {
                                        poiPublishExtension.LJII("location_info_change", true);
                                    }
                                }
                            });
                        }

                        @Override // X.C15LU
                        public void onPermissionEvent(int i, String str3) {
                            C20546815Lj.onPermissionEvent(this, i, str3);
                        }

                        @Override // X.C15LU
                        public final void LIZ(int i, String errorMsg) {
                            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                            PoiPublishExtension poiPublishExtension = this.a;
                            PoiPublishExtension.ClickSource clickSource2 = PoiPublishExtension.ClickSource.NORMAL;
                            poiPublishExtension.getClass();
                            C1534150pus.LIZJ.getClass();
                            C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
                            c1534150pusLIZ.getClass();
                            c1534150pusLIZ.LIZ(PoiOperationType.OPEN_POI_LIST, "");
                            poiPublishExtension.LJIILL(clickSource2);
                            poiPublishExtension.k.LIZJ();
                        }
                    }, null, Boolean.TRUE);
                    return;
                }
            } else if (LIZIZ()) {
                C16XT c16xt = this.a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c16xt.getClass();
                Keva.getRepo("poi_publish_permission_keva").storeLong("poi_exif_permission_request_time", jCurrentTimeMillis);
                Context contextLJIJJ4 = LJIJJ();
                Intrinsics.checkNotNull(contextLJIJJ4, "null cannot be cast to non-null type android.app.Activity");
                Permissions.requestPermissions((Activity) contextLJIJJ4, new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, new PoiPublishExtension$requestAccessMediaLocationPermission$1(this, null));
                return;
            }
            C1534150pus.LIZJ.getClass();
            C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
            c1534150pusLIZ.getClass();
            c1534150pusLIZ.LIZ(PoiOperationType.OPEN_POI_LIST, "");
            LJIILL(clickSource);
            this.k.LIZJ();
        }
    }

    public final void LJIILL(ClickSource clickSource) {
        boolean zLIZ;
        String strLIZIZ;
        boolean z;
        boolean z2;
        String str;
        String str2;
        String value;
        String poiContentExtra;
        String jSONString;
        String activityId;
        String str3;
        String strXb;
        String strLIZIZ2;
        Integer numValueOf;
        String coverImagePath;
        String publishTitleString;
        List<TextExtraStruct> titleTags;
        Map<String, String> publishParams;
        Map<String, String> poiSelectParams;
        String poiExtraContent;
        Object obj;
        Object obj2;
        Integer numValueOf2;
        String title;
        String str4;
        String id;
        Object obj3;
        String str5;
        Object objCreateFailure;
        Object objCreateFailure2;
        Map<String, String> finishEventParams;
        Object obj4;
        String str6;
        Object objCreateFailure3;
        Map<String, String> publishParams2;
        String videoPath;
        IPublishService.IPublishDataContainer publishDataContainer;
        String videoPath2;
        IPublishService.IPublishDataContainer publishDataContainer2;
        HashMap<String, Object> lynxCacheMap;
        String anchorContent;
        HashMap<String, Object> lynxCacheMap2;
        UrlModel anchorIcon;
        List<String> urlList;
        IPublishService.IPublishDataContainer publishDataContainer3;
        IPublishService.IPublishDataContainer publishDataContainer4;
        IPublishService.IPublishDataContainer publishDataContainer5;
        IPublishService.IPublishDataContainer publishDataContainer6;
        C1919190zvu c1919190zvuLIZJ;
        String str7;
        String str8;
        String contentType;
        this.I = clickSource;
        ALog.d(this.c, "jumpToSelectLocationDialog begin");
        if (LJ(false)) {
            return;
        }
        ALog.d(this.c, "jumpToSelectLocationDialog check pass");
        C16XY c16xy = this.k;
        MobParam mobParam = c16xy.LJIIIIZZ;
        String str9 = "";
        String str10 = "0";
        if (mobParam != null) {
            if (!SimpleLocationHelper.Companion.isLocationPermissionsGranted()) {
                str7 = "0";
            } else {
                str7 = ProfileManager.VERSION;
            }
            if (!c16xy.LJII) {
                str8 = "video_post_page";
            } else {
                str8 = "video_edit_page";
            }
            PoiPublishExtension poiPublishExtension = c16xy.LIZ;
            if (poiPublishExtension.f == null) {
                contentType = "";
            } else {
                contentType = poiPublishExtension.LJIIL().getContentType();
            }
            AnonymousClass1662.LIZIZ().LIZLLL(str8, str7, contentType, mobParam.getContentSource(), mobParam.getCreationId(), mobParam.getShootWay());
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("add_poi");
            mobClickObtain.setLabelName("edit_page");
            MobClickHelper.onEvent(mobClickObtain);
        }
        LJJIIJ();
        Context contextLJIJJ = LJIJJ();
        if (contextLJIJJ != null) {
            C16XG value2 = this.a.s.getValue();
            if (value2 != null && (c1919190zvuLIZJ = value2.LIZJ()) != null) {
                zLIZ = c1919190zvuLIZJ.LIZ();
                strLIZIZ = c1919190zvuLIZJ.LIZIZ();
            } else {
                zLIZ = false;
                strLIZIZ = "";
            }
            boolean z3 = this.r;
            boolean z4 = this.s;
            if (this.a.r.getValue() != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.a.s.getValue() != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            String shootWay = LJIIL().getMobParam().getShootWay();
            String creationId = LJIIL().getMobParam().getCreationId();
            String contentType2 = LJIIL().getContentType();
            C16XT c16xt = this.a;
            String str11 = c16xt.q;
            String strYk1 = c16xt.Yk1();
            SelectedPoi selectedPoi = this.n;
            PoiStruct poiStruct = selectedPoi.LIZ;
            String str12 = null;
            if (poiStruct != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            PoiStruct poiStruct2 = selectedPoi.LIZIZ;
            if (poiStruct2 != null) {
                str2 = poiStruct2.poiId;
            } else {
                str2 = null;
            }
            int value3 = selectedPoi.LJII.getValue();
            PoiCpsInfo poiCpsInfo = this.n.LJ;
            if (poiCpsInfo != null) {
                value = poiCpsInfo.getValue();
            } else {
                value = null;
            }
            POIModel pOIModel = this.a.y;
            if (pOIModel == null || (poiContentExtra = pOIModel.getPoiContentExtra()) == null) {
                poiContentExtra = "";
            }
            PoiActivityStruct poiActivityStruct = this.i;
            if (poiActivityStruct != null) {
                jSONString = FormatExtensionKtKt.toJSONString(poiActivityStruct);
            } else {
                jSONString = null;
            }
            PoiActivityStruct poiActivityStruct2 = this.i;
            if (poiActivityStruct2 != null) {
                activityId = poiActivityStruct2.getActivityId();
            } else {
                activityId = null;
            }
            AnchorPostRole anchorPostRole = this.a.b;
            String str13 = this.j;
            if (this.B == AVPublishContentType.EditAweme) {
                str3 = "reedit";
            } else {
                str3 = "publish";
            }
            C16YZ publishExtensionDataContainer = LJIIL().getPublishExtensionDataContainer();
            if (publishExtensionDataContainer != null) {
                strXb = publishExtensionDataContainer.xb();
            } else {
                strXb = null;
            }
            C16XG value4 = this.a.s.getValue();
            if (value4 != null) {
                strLIZIZ2 = value4.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            if (this.I == ClickSource.REPLACE) {
                str10 = ProfileManager.VERSION;
            }
            InterfaceC20831016Wr interfaceC20831016Wr = new InterfaceC20831016Wr() { // from class: X.16Xu
                @Override // X.InterfaceC20831016Wr
                public final void LIZ(String title2) {
                    IPublishService.IPublishDataContainer publishDataContainer7;
                    Intrinsics.checkNotNullParameter(title2, "title");
                    ExtensionMisc extensionMiscLJIIL = this.LIZ.LJIIL();
                    if (extensionMiscLJIIL != null && (publishDataContainer7 = extensionMiscLJIIL.getPublishDataContainer()) != null) {
                        publishDataContainer7.updateTitle(title2);
                    }
                }
            };
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ExtensionMisc extensionMiscLJIIL = LJIIL();
            if (extensionMiscLJIIL != null && (publishDataContainer6 = extensionMiscLJIIL.getPublishDataContainer()) != null) {
                numValueOf = Integer.valueOf(publishDataContainer6.getPublishType());
            } else {
                numValueOf = null;
            }
            HashMap map = new HashMap();
            ExtensionMisc extensionMiscLJIIL2 = LJIIL();
            if (extensionMiscLJIIL2 != null && (publishDataContainer5 = extensionMiscLJIIL2.getPublishDataContainer()) != null) {
                coverImagePath = publishDataContainer5.getCoverImagePath();
            } else {
                coverImagePath = null;
            }
            map.put("url", coverImagePath);
            linkedHashMap.put("preview_image", map);
            HashMap map2 = new HashMap();
            ExtensionMisc extensionMiscLJIIL3 = LJIIL();
            if (extensionMiscLJIIL3 != null && (publishDataContainer4 = extensionMiscLJIIL3.getPublishDataContainer()) != null) {
                publishTitleString = publishDataContainer4.getPublishTitleString();
            } else {
                publishTitleString = null;
            }
            map2.put("body", publishTitleString);
            ExtensionMisc extensionMiscLJIIL4 = LJIIL();
            if (extensionMiscLJIIL4 != null && (publishDataContainer3 = extensionMiscLJIIL4.getPublishDataContainer()) != null) {
                titleTags = publishDataContainer3.getTitleTags();
            } else {
                titleTags = null;
            }
            ArrayList arrayList = new ArrayList();
            if (titleTags != null) {
                for (TextExtraStruct textExtraStruct : titleTags) {
                    HashMap map3 = new HashMap();
                    map3.put("start", Integer.valueOf(textExtraStruct.getStart()));
                    map3.put("end", Integer.valueOf(textExtraStruct.getEnd()));
                    map3.put("type", Integer.valueOf(textExtraStruct.getType()));
                    if (textExtraStruct.getType() == 0) {
                        HashMap map4 = new HashMap();
                        map4.put("follow_status", Integer.valueOf(textExtraStruct.getUserFollowStatus()));
                        String secUid = textExtraStruct.getSecUid();
                        if (secUid == null) {
                            secUid = "";
                        }
                        map4.put("sec_user_id", secUid);
                        map4.put("user_id", textExtraStruct.getUserId());
                        map3.put("user", map4);
                    }
                    arrayList.add(map3);
                }
            }
            map2.put(MiPushMessage.KEY_EXTRA, arrayList);
            linkedHashMap.put("text", map2);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            POIModel pOIModelLJIILIIL = LJIILIIL();
            if (pOIModelLJIILIIL != null) {
                publishParams = pOIModelLJIILIIL.getPublishParams();
            } else {
                publishParams = null;
            }
            linkedHashMap2.put("poi_publish_param", publishParams);
            linkedHashMap2.put("poi_info", GsonProtectorUtils.toJson(GsonUtil.getGson(), this.n.LIZ));
            linkedHashMap2.put("cps_info", GsonProtectorUtils.toJson(GsonUtil.getGson(), this.n.LJ));
            linkedHashMap2.put("tab_id", Integer.valueOf(this.n.LJII.getValue()));
            POIModel pOIModelLJIILIIL2 = LJIILIIL();
            if (pOIModelLJIILIIL2 != null) {
                poiSelectParams = pOIModelLJIILIIL2.getPoiSelectParams();
            } else {
                poiSelectParams = null;
            }
            linkedHashMap2.put("poi_select_params", poiSelectParams);
            PoiCpsInfo poiCpsInfo2 = this.n.LJ;
            if (poiCpsInfo2 != null) {
                poiExtraContent = poiCpsInfo2.getPoiExtraContent();
            } else {
                poiExtraContent = null;
            }
            linkedHashMap2.put("poi_content_extra", poiExtraContent);
            linkedHashMap2.put("poi_list_info", GsonProtectorUtils.toJson(GsonUtil.getGson(), this.n.LIZJ));
            Map<String, ? extends Object> map5 = this.n.LJIILIIL;
            if (map5 != null) {
                obj = map5.get("poi_select_from");
            } else {
                obj = null;
            }
            linkedHashMap2.put("poi_select_from", obj);
            Map<String, ? extends Object> map6 = this.n.LJIILIIL;
            if (map6 != null) {
                obj2 = map6.get("poi_publish_type");
            } else {
                obj2 = null;
            }
            linkedHashMap2.put("poi_publish_type", obj2);
            linkedHashMap.put("poi_info", GsonProtectorUtils.toJson(GsonUtil.getGson(), linkedHashMap2));
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            AnchorTransData anchorTransData = this.o;
            if (anchorTransData != null) {
                numValueOf2 = Integer.valueOf(anchorTransData.getBusinessType());
            } else {
                numValueOf2 = null;
            }
            linkedHashMap3.put("type", numValueOf2);
            AnchorTransData anchorTransData2 = this.o;
            if (anchorTransData2 != null) {
                title = anchorTransData2.getTitle();
            } else {
                title = null;
            }
            linkedHashMap3.put("anchor_title", title);
            AnchorTransData anchorTransData3 = this.o;
            if (anchorTransData3 != null && (anchorIcon = anchorTransData3.getAnchorIcon()) != null && (urlList = anchorIcon.getUrlList()) != null) {
                str4 = urlList.get(0);
            } else {
                str4 = null;
            }
            linkedHashMap3.put("anchor_icon", str4);
            AnchorTransData anchorTransData4 = this.o;
            if (anchorTransData4 != null) {
                id = anchorTransData4.getId();
            } else {
                id = null;
            }
            linkedHashMap3.put("anchor_id", id);
            AnchorTransData anchorTransData5 = this.o;
            if (anchorTransData5 != null && (lynxCacheMap2 = anchorTransData5.getLynxCacheMap()) != null) {
                obj3 = lynxCacheMap2.get("spu_info");
            } else {
                obj3 = null;
            }
            if (!(obj3 instanceof String) || (str5 = (String) obj3) == null) {
                str5 = "";
            }
            try {
                objCreateFailure = (HashMap) GsonUtil.getGson().fromJson(str5, (Class) new HashMap().getClass());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.p.pu.poi8", "jutselloc1ly", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap3.put("spu_info", objCreateFailure);
            try {
                Gson gson = GsonUtil.getGson();
                AnchorTransData anchorTransData6 = this.o;
                if (anchorTransData6 == null || (anchorContent = anchorTransData6.getAnchorContent()) == null) {
                    anchorContent = "";
                }
                objCreateFailure2 = (HashMap) gson.fromJson(anchorContent, (Class) new HashMap().getClass());
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.an.p.pu.poi8", "jutselloc1ly", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                objCreateFailure2 = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap3.put(MiPushMessage.KEY_CONTENT, objCreateFailure2);
            AnchorTransData anchorTransData7 = this.o;
            if (anchorTransData7 != null) {
                finishEventParams = anchorTransData7.getFinishEventParams();
            } else {
                finishEventParams = null;
            }
            linkedHashMap3.put("life_publish_finish_params", finishEventParams);
            AnchorTransData anchorTransData8 = this.o;
            if (anchorTransData8 != null && (lynxCacheMap = anchorTransData8.getLynxCacheMap()) != null) {
                obj4 = lynxCacheMap.get("life_add_anchor_mob_params");
            } else {
                obj4 = null;
            }
            if (!(obj4 instanceof String) || (str6 = (String) obj4) == null) {
                str6 = "";
            }
            try {
                objCreateFailure3 = (HashMap) GsonUtil.getGson().fromJson(str6, (Class) new HashMap().getClass());
                Result.m1866constructorimpl(objCreateFailure3);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.p.an.p.pu.poi8", "jutselloc1ly", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure3 = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure3);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure3) != null) {
                objCreateFailure3 = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap3.put("life_add_anchor_mob_params", objCreateFailure3);
            AnchorTransData anchorTransData9 = this.o;
            if (anchorTransData9 != null) {
                publishParams2 = anchorTransData9.getPublishParams();
            } else {
                publishParams2 = null;
            }
            linkedHashMap3.put("anchor_publish_param", publishParams2);
            linkedHashMap.put("product_info", GsonProtectorUtils.toJson(GsonUtil.getGson(), linkedHashMap3));
            linkedHashMap.put("publish_type", numValueOf);
            if (numValueOf != null && numValueOf.intValue() == 1) {
                HashMap map7 = new HashMap();
                ExtensionMisc extensionMiscLJIIL5 = LJIIL();
                if (extensionMiscLJIIL5 != null && (publishDataContainer2 = extensionMiscLJIIL5.getPublishDataContainer()) != null) {
                    videoPath = publishDataContainer2.getVideoPath();
                } else {
                    videoPath = null;
                }
                map7.put("url", videoPath);
                ExtensionMisc extensionMiscLJIIL6 = LJIIL();
                if (extensionMiscLJIIL6 != null && (publishDataContainer = extensionMiscLJIIL6.getPublishDataContainer()) != null && (videoPath2 = publishDataContainer.getVideoPath()) != null) {
                    str9 = videoPath2;
                }
                map7.put("size", Long.valueOf(new File(str9).length()));
                linkedHashMap.put(UGCMonitor.TYPE_VIDEO, map7);
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            PoiStruct poiStruct3 = this.n.LIZ;
            if (poiStruct3 != null) {
                str12 = poiStruct3.postVideoSpuLynxUrl;
            }
            linkedHashMap4.put("post_video_spu_lynx_url", str12);
            linkedHashMap4.put("anchor_add_method", this.n.LJIIIZ());
            linkedHashMap4.put("enter_method", this.n.LJIIIZ());
            linkedHashMap4.put("enter_from", "video_post_page");
            this.w.LIZ(contextLJIJJ, new SearchPoiLynxParams(z3, true, z4, z, z2, shootWay, creationId, contentType2, str11, strYk1, str, str2, Integer.valueOf(value3), value, poiContentExtra, jSONString, activityId, "", "", anchorPostRole, str13, "", str3, strXb, strLIZIZ2, zLIZ, strLIZIZ, linkedHashMap, interfaceC20831016Wr, "", "", "", linkedHashMap4, str10), this.P);
        }
    }

    public static void LJIJJLI(String str, Map map) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        for (String str2 : linkedHashMap.keySet()) {
            String str3 = (String) linkedHashMap.get(str2);
            if (str3 == null) {
                str3 = "";
            }
            eventMapBuilder.appendParam(str2, str3);
        }
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    public final void LJJ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("user_type", C16XT.Zk1(this.a).getLabel());
        eventMapBuilderNewBuilder.appendParam("creation_id", LJIIL().getMobParam().getCreationId());
        eventMapBuilderNewBuilder.appendParam("click_type", str2);
        eventMapBuilderNewBuilder.appendParam("toast_type", "cancel_tag");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("click_guide_change_poi_tag_toast", mapBuilder);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPoiExtension
    public final void setCurSelectLocation(final PoiStruct poiStruct, boolean z) {
        if (z) {
            final SelectedPoi selectedPoi = this.n;
            if (PoiPublishExtension.this.LJIILLIIL()) {
                PoiPublishExtension poiPublishExtension = PoiPublishExtension.this;
                final POIModel pOIModel = poiPublishExtension.a.y;
                poiPublishExtension.n.LIZ();
                AnchorChecker anchorChecker = PoiPublishExtension.this.LJIIL().getExtensionDataRepo().getUpdateAnchor().getAnchorChecker();
                if (anchorChecker != null) {
                    AnchorTransData anchorTransData = new AnchorTransData("unknown", AnchorBusinessType.POI.getTYPE(), "", "", "", 0, "", null, null);
                    AnchorChecker.ExtraData.PoiData poiDataLIZJ = SelectedPoi.LIZJ(null, null, poiStruct, null);
                    final PoiPublishExtension poiPublishExtension2 = PoiPublishExtension.this;
                    anchorChecker.LIZ(anchorTransData, poiDataLIZJ, new AnchorChecker.OnCheckStateListener() { // from class: X.16Xo
                        @Override // com.ss.android.ugc.aweme.utils.AnchorChecker.OnCheckStateListener
                        public final void onChecked(AnchorChecker.CheckState checkState) {
                            Intrinsics.checkNotNullParameter(checkState, "checkState");
                            String str = this.LIZ.d;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("checkState: ");
                            sb.append(checkState.getClass().getName());
                            ALog.d(str, StringBuilderCache.release(sb));
                            if (checkState instanceof AnchorChecker.CheckState.Success) {
                                C20832116Xc c20832116Xc = this.LIZ.p;
                                if (c20832116Xc != null) {
                                    c20832116Xc.LIZLLL(false);
                                }
                                PoiPublishExtension.this.a.y = pOIModel;
                                selectedPoi.LJ(poiStruct);
                                return;
                            }
                            if (!(checkState instanceof AnchorChecker.CheckState.Cancel) && !(checkState instanceof AnchorChecker.CheckState.Fail)) {
                                if (checkState instanceof AnchorChecker.CheckState.Checking) {
                                    ALog.d(this.LIZ.d, "正在鉴权");
                                    C20832116Xc c20832116Xc2 = this.LIZ.p;
                                    if (c20832116Xc2 == null) {
                                        return;
                                    }
                                    c20832116Xc2.LIZLLL(true);
                                    return;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            ALog.d(this.LIZ.d, "鉴权失败");
                            this.LIZ.LJIIZILJ(true);
                        }
                    });
                    return;
                }
                return;
            }
            selectedPoi.LJ(poiStruct);
        }
    }

    public PoiPublishExtension(C16XT viewModel, C16XD notice) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(notice, "notice");
        this.a = viewModel;
        this.b = notice;
        this.c = "PoiPublishExtension";
        this.d = "anchorChecker";
        this.j = "";
        this.k = new C16XY(this, viewModel);
        this.f11666m = new C16Y5();
        this.n = new SelectedPoi();
        this.w = new POISearchLynxPlatform();
        this.x = new RefreshAnchorListLogic();
        this.f11664J = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(67));
        this.K = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(775));
        this.L = new AObjectS179S0100000_42(this, 111);
        this.M = new AObjectS179S0100000_42(this, 110);
        this.N = new AObjectS179S0100000_42(this, 112);
        this.f11665O = new PoiPublishExtension$mRecommendViewClickListener$1(this);
        this.P = new C20831816Wz(this);
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 451));
    }

    public final void LJII(String str, boolean z) {
        Boolean boolLIZIZ;
        if (!z) {
            return;
        }
        C2061607vf c2061607vf = (C2061607vf) PoiRequestRecommendSetting.LIZ.getValue();
        if (c2061607vf != null && (boolLIZIZ = c2061607vf.LIZIZ()) != null && !boolLIZIZ.booleanValue()) {
            return;
        }
        ExtensionDataRepo extensionDataRepo = null;
        LinearLayout linearLayout = null;
        if (!this.f11666m.LIZ()) {
            ExtensionDataRepo extensionDataRepo2 = this.e;
            if (extensionDataRepo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                extensionDataRepo2 = null;
            }
            if (!Intrinsics.areEqual(extensionDataRepo2.getAnchorExtensionShowPoi().getValue(), Boolean.TRUE)) {
                ALog.d(this.c, "updatePoiModel, no data,  begin request");
                LinearLayout linearLayout2 = this.q;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPoiContainer");
                } else {
                    linearLayout = linearLayout2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
                boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-PoiPublishExtension_searchSpeedRecommendPoi_get_lanti_from_cache", "");
                try {
                    LJI(str);
                    if (zTransmitTokenInfo) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (zTransmitTokenInfo) {
                        BPEATransmit.restore();
                    }
                }
            }
        }
        ALog.d(this.c, "updatePoiModel, start atlas has value");
        ExtensionDataRepo extensionDataRepo3 = this.e;
        if (extensionDataRepo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
        } else {
            extensionDataRepo = extensionDataRepo3;
        }
        extensionDataRepo.getPoiDefaultSelectedState().setValue(Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x029f  */
    /* JADX WARN: Type inference failed for: r2v6, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(final java.lang.String r42, kotlin.jvm.functions.Function0<kotlin.Unit> r43) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension.LJIJ(java.lang.String, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(com.ss.android.ugc.aweme.poi.model.PoiStruct r24, java.lang.String r25, java.util.Map<java.lang.String, java.lang.String> r26) {
        /*
            Method dump skipped, instructions count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension.LJIILJJIL(com.ss.android.ugc.aweme.poi.model.PoiStruct, java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x0442  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(com.ss.ugc.aweme.poi.POIModel r25, java.lang.String r26, boolean r27, boolean r28, java.lang.Integer r29) {
        /*
            Method dump skipped, instructions count: 1199
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension.LJJIIJZLJL(com.ss.ugc.aweme.poi.POIModel, java.lang.String, boolean, boolean, java.lang.Integer):void");
    }
}

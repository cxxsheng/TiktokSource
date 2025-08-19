package com.bytedance.android.shopping.anchorv4.schemav2;

import X.C0CU9;
import X.C0D0X;
import X.C0D4A;
import X.C0D57;
import X.C323980CgD;
import X.C328550Cna;
import X.C329560CpD;
import X.C332270Cta;
import X.C332680CuF;
import X.C333630Cvm;
import X.C333680Cvr;
import X.C333730Cvw;
import X.C333940CwH;
import X.C334280Cwp;
import X.C334320Cwt;
import X.C334970Cxw;
import X.C335030Cy2;
import X.C335120CyB;
import X.C335170CyG;
import X.C335180CyH;
import X.C335190CyI;
import X.C335340CyX;
import X.C335490Cym;
import X.C335720Cz9;
import X.C336000Czb;
import X.C337140D3l;
import X.InterfaceC321780Ccf;
import X.InterfaceC333750Cvy;
import X.InterfaceC335580Cyv;
import Y.AFunctionS441S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.LruCache;
import com.bytedance.android.ec.base.pdp.PDPPreloadStrategy;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.core.async.SimpleObserver;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.RxCompatKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.model.ECAdLogParams;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment;
import com.bytedance.android.shopping.anchorv3.guessulike.model.GuessULikeResponseDTO;
import com.bytedance.android.shopping.anchorv3.repository.AnchorV3Repository;
import com.bytedance.android.shopping.anchorv3.repository.api.SchemaPackRequest;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionProductDetailResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionRecommendResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.SearchSuggestWordResponse;
import com.bytedance.android.shopping.anchorv4.components.WindowConfig;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment;
import com.bytedance.android.shopping.anchorv4.containers.HalfScreenAnchorV4HolderActivity;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.perf.preload.PdpPreloadController;
import com.bytedance.android.shopping.api.IPdpTransitionDepend;
import com.bytedance.android.shopping.api.IVideoZoomController;
import com.bytedance.android.shopping.api.anchorv3.PdpCustomizableParams;
import com.bytedance.android.shopping.api.anchorv3.WireFrameSchemaInfo;
import com.bytedance.android.shopping.slice.PdpSliceRegister;
import com.bytedance.android.shopping.slice.PdpSliceRegister$register$1;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class PdpStarter {
    public final Context LIZ;
    public final Uri LIZIZ;
    public final PdpCustomizableParams LIZJ;
    public Activity LIZLLL;
    public PdpSchemaProcessor LJ;
    public SchemaPackRequest LJFF;
    public V4NativeParams LJI;
    public long LJII;
    public VideoZoomableToggleBottomSheetFragment LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final C334280Cwp LJIIJJI;
    public final Lazy LJIIL;

    public final C335120CyB LIZIZ() {
        return (C335120CyB) this.LJIIJ.getValue();
    }

    public final String LIZJ() {
        return (String) this.LJIIIZ.getValue();
    }

    public final void LIZLLL() {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C334970Cxw c334970Cxw = this.LJIIJJI.LIZLLL;
        if (c334970Cxw != null) {
            c334970Cxw.LIZIZ.LJIJI = Long.valueOf(System.currentTimeMillis());
            c334970Cxw.LIZ.LIZ("request_start");
        }
        AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
        String strLIZJ = LIZJ();
        C0CU9 c0cu9 = new C0CU9() { // from class: com.bytedance.android.shopping.anchorv4.schemav2.PdpStarter$performAnchorV4Fetch$1
            @Override // X.C0CU9
            public final void EC() {
            }

            @Override // X.C0CU9
            public final void w00() {
            }

            @Override // X.C0CU9
            public final void Nw(InterfaceC321780Ccf sameGoodsDTOI) {
                Intrinsics.checkNotNullParameter(sameGoodsDTOI, "sameGoodsDTOI");
            }

            @Override // X.C0CU9
            public final void W20(PromotionRecommendResponse shopRecDTO) {
                Intrinsics.checkNotNullParameter(shopRecDTO, "shopRecDTO");
            }

            @Override // X.C0CU9
            public final void f20(PromotionProductDetailResponse detailDTO) {
                Intrinsics.checkNotNullParameter(detailDTO, "detailDTO");
            }

            @Override // X.C0CU9
            public final void j80(GuessULikeResponseDTO gulDTO) {
                Intrinsics.checkNotNullParameter(gulDTO, "gulDTO");
            }

            @Override // X.C0CU9
            public final void os0(PackResponseDTO packDTO) {
                Intrinsics.checkNotNullParameter(packDTO, "packDTO");
            }

            @Override // X.C0CU9
            public final void u61(SearchSuggestWordResponse searchDTO) {
                Intrinsics.checkNotNullParameter(searchDTO, "searchDTO");
            }

            /* JADX WARN: Removed duplicated region for block: B:129:0x0265  */
            /* JADX WARN: Removed duplicated region for block: B:131:0x0268  */
            /* JADX WARN: Removed duplicated region for block: B:150:0x02df  */
            /* JADX WARN: Removed duplicated region for block: B:158:0x02f6  */
            @Override // X.C0CU9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void Up0(com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO r32, boolean r33) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 779
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.schemav2.PdpStarter$performAnchorV4Fetch$1.Up0(com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO, boolean):void");
            }
        };
        anchorV4DataManager.getClass();
        AnchorV4DataManager.LJIIL(strLIZJ, c0cu9);
        String strLIZJ2 = LIZJ();
        SchemaPackRequest schemaPackRequest = this.LJFF;
        if (schemaPackRequest == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reqParams");
            schemaPackRequest = null;
        }
        AnchorV4DataManager.LIZIZ(anchorV4DataManager, strLIZJ2, schemaPackRequest, null, new ALambdaS891S0100000_7(this, 176), 20);
    }

    public final void LJI() {
        String strOptString;
        Integer numValueOf;
        PdpSchemaProcessor pdpSchemaProcessor = this.LJ;
        if (pdpSchemaProcessor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor = null;
        }
        if (pdpSchemaProcessor.LJIIIIZZ().LIZLLL == null) {
            return;
        }
        AnchorV3Repository anchorV3Repository = AnchorV3Repository.a;
        PdpSchemaProcessor pdpSchemaProcessor2 = this.LJ;
        if (pdpSchemaProcessor2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor2 = null;
        }
        String str = pdpSchemaProcessor2.LJIIL().LIZLLL;
        PdpSchemaProcessor pdpSchemaProcessor3 = this.LJ;
        if (pdpSchemaProcessor3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor3 = null;
        }
        JSONObject jSONObject = pdpSchemaProcessor3.LJIIIIZZ().LIZLLL;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("cps_track");
        } else {
            strOptString = null;
        }
        PdpSchemaProcessor pdpSchemaProcessor4 = this.LJ;
        if (pdpSchemaProcessor4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor4 = null;
        }
        JSONObject jSONObject2 = pdpSchemaProcessor4.LJIIIIZZ().LIZLLL;
        int iIntValue = 1;
        if (jSONObject2 != null && (numValueOf = Integer.valueOf(jSONObject2.optInt("cps_report_type", 1))) != null) {
            iIntValue = numValueOf.intValue();
        }
        C328550Cna c328550Cna = new C328550Cna(str, strOptString, iIntValue);
        anchorV3Repository.getClass();
        Observable map = AnchorV3Repository.LJJ(c328550Cna).map(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(92), 8));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        RxCompatKt.retryCompat(map, 3L).subscribe(new SimpleObserver<CommerceBaseResponse>() { // from class: X.0CyO
        });
    }

    public final void LJII() throws JSONException {
        Integer intOrNull;
        boolean zBooleanValue;
        PdpSchemaProcessor pdpSchemaProcessor = this.LJ;
        PdpSchemaProcessor pdpSchemaProcessor2 = null;
        if (pdpSchemaProcessor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor = null;
        }
        C335170CyG c335170CyGLJIIL = pdpSchemaProcessor.LJIIL();
        C335340CyX c335340CyX = this.LJIIJJI.LIZIZ;
        PdpSchemaProcessor pdpSchemaProcessor3 = this.LJ;
        if (pdpSchemaProcessor3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor3 = null;
        }
        String str = pdpSchemaProcessor3.LJIIL().LJFF;
        PdpSchemaProcessor pdpSchemaProcessor4 = this.LJ;
        if (pdpSchemaProcessor4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor4 = null;
        }
        WireFrameSchemaInfo wireFrameSchemaInfo = pdpSchemaProcessor4.LJIIL().LJIIIIZZ;
        String str2 = (String) this.LJIIL.getValue();
        if (str2 != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2);
        } else {
            intOrNull = null;
        }
        PdpSchemaProcessor pdpSchemaProcessor5 = this.LJ;
        if (pdpSchemaProcessor5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor5 = null;
        }
        String str3 = pdpSchemaProcessor5.LJII().LJIJI;
        PdpSchemaProcessor pdpSchemaProcessor6 = this.LJ;
        if (pdpSchemaProcessor6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor6 = null;
        }
        Boolean bool = pdpSchemaProcessor6.LJII().LIZLLL;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c335170CyGLJIIL.LJIIIIZZ = c335340CyX.LIZ(str, wireFrameSchemaInfo, intOrNull, str3, zBooleanValue);
        PdpSchemaProcessor pdpSchemaProcessor7 = this.LJ;
        if (pdpSchemaProcessor7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor7 = null;
        }
        C335720Cz9 c335720Cz9LJ = pdpSchemaProcessor7.LJ();
        C335180CyH.LIZ.getClass();
        c335720Cz9LJ.LIZ(Integer.valueOf(C335180CyH.LIZJ), "iesec_header_style_ab");
        PdpSchemaProcessor pdpSchemaProcessor8 = this.LJ;
        if (pdpSchemaProcessor8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
        } else {
            pdpSchemaProcessor2 = pdpSchemaProcessor8;
        }
        pdpSchemaProcessor2.LJ().LIZ(Integer.valueOf(C335180CyH.LIZIZ.getAbValue()), "iesec_detail_header_size_ab_v2");
    }

    public final void LIZ() {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Object obj;
        InterfaceC333750Cvy interfaceC333750Cvy;
        String enableCommonAdTrack;
        String sessionId = LIZJ();
        C334280Cwp dataHolder = this.LJIIJJI;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        C333680Cvr.LIZ.put(sessionId, dataHolder);
        C335030Cy2 c335030Cy2 = AnchorV4Param.Companion;
        String strLIZJ = LIZJ();
        V4NativeParams v4NativeParams = this.LJI;
        V4NativeParams nativeParams = null;
        if (v4NativeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nativeParams");
            v4NativeParams = null;
        }
        c335030Cy2.getClass();
        AnchorV4Param anchorV4ParamLIZ = C335030Cy2.LIZ(strLIZJ, v4NativeParams);
        PdpSchemaProcessor pdpSchemaProcessor = this.LJ;
        if (pdpSchemaProcessor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor = null;
        }
        String str = pdpSchemaProcessor.LJI().LJIIL;
        if (str == null) {
            str = "";
        }
        C332680CuF c332680CuF = C329560CpD.p;
        V4NativeParams v4NativeParams2 = this.LJI;
        if (v4NativeParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nativeParams");
            v4NativeParams2 = null;
        }
        WindowConfig windowConfig = v4NativeParams2.getWindowConfig();
        Activity activity = this.LIZLLL;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            activity = null;
        }
        PdpSchemaProcessor pdpSchemaProcessor2 = this.LJ;
        if (pdpSchemaProcessor2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor2 = null;
        }
        Boolean bool = pdpSchemaProcessor2.LJII().LIZLLL;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        PdpSchemaProcessor pdpSchemaProcessor3 = this.LJ;
        if (pdpSchemaProcessor3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor3 = null;
        }
        String str2 = pdpSchemaProcessor3.LJII().LJIIJ;
        V4NativeParams v4NativeParams3 = this.LJI;
        if (v4NativeParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nativeParams");
            v4NativeParams3 = null;
        }
        String v3EventsAdditions = v4NativeParams3.getV3EventsAdditions();
        PdpSchemaProcessor pdpSchemaProcessor4 = this.LJ;
        if (pdpSchemaProcessor4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor4 = null;
        }
        String str3 = pdpSchemaProcessor4.LJI().LJ;
        if (str3 == null) {
            str3 = "";
        }
        PdpSchemaProcessor pdpSchemaProcessor5 = this.LJ;
        if (pdpSchemaProcessor5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor5 = null;
        }
        Boolean bool2 = pdpSchemaProcessor5.LJII().LJ;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        c332680CuF.getClass();
        C332680CuF.LIZ(windowConfig, activity, zBooleanValue, str2, v3EventsAdditions, str, str3, zBooleanValue2);
        C334970Cxw c334970Cxw = this.LJIIJJI.LIZLLL;
        if (c334970Cxw != null) {
            c334970Cxw.LIZIZ.LIZIZ = Long.valueOf(System.currentTimeMillis());
        }
        this.LIZJ.getInterceptor();
        PdpSchemaProcessor pdpSchemaProcessor6 = this.LJ;
        if (pdpSchemaProcessor6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor6 = null;
        }
        if (Intrinsics.areEqual(pdpSchemaProcessor6.LJII().LIZLLL, Boolean.TRUE)) {
            C0D57 c0d57 = AnchorV4Activity.M;
            Activity activity2 = this.LIZLLL;
            if (activity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                activity2 = null;
            }
            IPdpTransitionDepend pdpTransitionDepend = this.LIZJ.getPdpTransitionDepend();
            c0d57.getClass();
            C0D57.LIZ(activity2, anchorV4ParamLIZ, pdpTransitionDepend);
        } else {
            PdpSchemaProcessor pdpSchemaProcessor7 = this.LJ;
            if (pdpSchemaProcessor7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("schema");
                pdpSchemaProcessor7 = null;
            }
            if (pdpSchemaProcessor7.LJII().LJI) {
                C335490Cym c335490Cym = HalfScreenAnchorV4HolderActivity.a;
                Activity activity3 = this.LIZLLL;
                if (activity3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activity");
                    activity3 = null;
                }
                c335490Cym.getClass();
                C335490Cym.LIZ(activity3, anchorV4ParamLIZ, false);
            } else {
                WeakReference<Object> multiPdManager = this.LIZJ.getMultiPdManager();
                if (multiPdManager != null) {
                    obj = multiPdManager.get();
                } else {
                    obj = null;
                }
                if (obj instanceof InterfaceC333750Cvy) {
                    interfaceC333750Cvy = (InterfaceC333750Cvy) obj;
                    if (interfaceC333750Cvy != null) {
                        anchorV4ParamLIZ.getNativeParams().setFromProductList(true);
                    }
                } else {
                    interfaceC333750Cvy = null;
                }
                C333940CwH c333940CwH = AnchorV4Fragment.Companion;
                Activity activity4 = this.LIZLLL;
                if (activity4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activity");
                    activity4 = null;
                }
                IVideoZoomController videoZoomController = this.LIZJ.getVideoZoomController();
                c333940CwH.getClass();
                VideoZoomableToggleBottomSheetFragment videoZoomableToggleBottomSheetFragmentLIZ = C333940CwH.LIZ(activity4, anchorV4ParamLIZ, videoZoomController, null);
                if (videoZoomableToggleBottomSheetFragmentLIZ instanceof AnchorV4Fragment) {
                    ((AnchorV4Fragment) videoZoomableToggleBottomSheetFragmentLIZ).attachMultiPdManager(interfaceC333750Cvy);
                }
                this.LJIIIIZZ = videoZoomableToggleBottomSheetFragmentLIZ;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PdpStarter executeStartV4 cid=");
        PdpSchemaProcessor pdpSchemaProcessor8 = this.LJ;
        if (pdpSchemaProcessor8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor8 = null;
        }
        sb.append(pdpSchemaProcessor8.LJIIIIZZ().LJ());
        sb.append(" sid=");
        sb.append(LIZJ());
        sb.append(" adTrack=");
        V4NativeParams v4NativeParams4 = this.LJI;
        if (v4NativeParams4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nativeParams");
            v4NativeParams4 = null;
        }
        ECAdLogParams adLogParams = v4NativeParams4.getAdLogParams();
        if (adLogParams != null) {
            enableCommonAdTrack = adLogParams.getEnableCommonAdTrack();
        } else {
            enableCommonAdTrack = null;
        }
        sb.append(enableCommonAdTrack);
        C0D4A.LIZIZ(StringBuilderCache.release(sb), null, 6);
        C335120CyB c335120CyBLIZIZ = LIZIZ();
        PdpSchemaProcessor schema = this.LJ;
        if (schema == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            schema = null;
        }
        V4NativeParams v4NativeParams5 = this.LJI;
        if (v4NativeParams5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nativeParams");
        } else {
            nativeParams = v4NativeParams5;
        }
        c335120CyBLIZIZ.getClass();
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(nativeParams, "nativeParams");
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(schema.LJIIIIZZ().LJ());
        if (strTakeIfNotEmpty != null) {
            AdLogUtils adLogUtils = AdLogUtils.LIZ;
            String strOptString = schema.LJIIJ().LJ.optString("log_extra");
            ECAdLogParams adLogParams2 = nativeParams.getAdLogParams();
            boolean fullMode = nativeParams.getFullMode();
            adLogUtils.getClass();
            AdLogUtils.LJIIJ(strTakeIfNotEmpty, strOptString, adLogParams2, fullMode);
        }
    }

    public final void LJIIIIZZ() {
        if (ECSettingKeys.getENABLE_ECOM_PDP_SCHEMA_REPORT()) {
            ThreadUtilKt.LIZIZ(new ALambdaS838S0100000_7(this, 411));
            C0D0X.LIZJ("schema_parse", "start", null, false, null);
        }
        Map<String, ECParamTracker> map = ECParamTrackerCenter.LIZ;
        ECParamTrackerCenter.LIZLLL("Detail", LIZJ());
        C336000Czb c336000Czb = C336000Czb.LIZ;
        String key = LIZJ();
        c336000Czb.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        LruCache<String, C323980CgD> lruCache = C336000Czb.LIZJ;
        C323980CgD.LIZJ.getClass();
        Uri uri = this.LIZIZ;
        PdpCustomizableParams pdpCustomizableParams = this.LIZJ;
        boolean z = pdpCustomizableParams.activityWillFinish;
        Integer num = pdpCustomizableParams.fullMode;
        boolean z2 = pdpCustomizableParams.isPreload;
        String str = pdpCustomizableParams.liveWindowRoomId;
        String str2 = pdpCustomizableParams.followStatus;
        JSONObject jSONObject = pdpCustomizableParams.entranceInfo;
        JSONObject jSONObject2 = pdpCustomizableParams.v3EventAdditions;
        Integer num2 = pdpCustomizableParams.heightPercent;
        String str3 = pdpCustomizableParams.enterFrom;
        String str4 = pdpCustomizableParams.coverImgUrl;
        String str5 = pdpCustomizableParams.covImageUri;
        String str6 = pdpCustomizableParams.fractionListenerId;
        String str7 = pdpCustomizableParams.sceneTransitionData;
        Boolean bool = pdpCustomizableParams.clientCacheDisable;
        String str8 = pdpCustomizableParams.sourceBtmToken;
        WeakReference<Object> weakReference = pdpCustomizableParams.multiPdManager;
        pdpCustomizableParams.getClass();
        lruCache.put(key, new C323980CgD(uri, pdpCustomizableParams.copy(z, null, num, z2, str, str2, jSONObject, jSONObject2, num2, str3, null, str4, str5, str6, str7, bool, str8, weakReference, null)));
        PdpSliceRegister pdpSliceRegister = PdpSliceRegister.LIZ;
        Context context = this.LIZ;
        pdpSliceRegister.getClass();
        PdpSliceRegister.LIZ(context);
        if (ECExperiments.LJIIIZ()) {
            C335120CyB c335120CyBLIZIZ = LIZIZ();
            Pair pair = new Pair("show_retry", ProfileManager.VERSION);
            c335120CyBLIZIZ.getClass();
            C335120CyB.LIZ(pair);
        }
        C335120CyB c335120CyBLIZIZ2 = LIZIZ();
        Intrinsics.checkNotNullExpressionValue(this.LIZIZ.toString(), "toString(...)");
        c335120CyBLIZIZ2.getClass();
        C335120CyB.LIZIZ().LIZLLL();
        PdpSchemaProcessor pdpSchemaProcessor = new PdpSchemaProcessor(this.LIZ, this.LIZIZ);
        pdpSchemaProcessor.LIZ(this.LIZJ);
        this.LJ = pdpSchemaProcessor;
        InterfaceC335580Cyv interfaceC335580CyvLIZJ = ECParamTrackerCenter.LIZJ(LIZJ());
        PdpSchemaProcessor pdpSchemaProcessor2 = null;
        if (interfaceC335580CyvLIZJ != null) {
            PdpSchemaProcessor pdpSchemaProcessor3 = this.LJ;
            if (pdpSchemaProcessor3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("schema");
                pdpSchemaProcessor3 = null;
            }
            interfaceC335580CyvLIZJ.LIZJ(pdpSchemaProcessor3.LJIILIIL());
        }
        PdpSchemaProcessor pdpSchemaProcessor4 = this.LJ;
        if (pdpSchemaProcessor4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor4 = null;
        }
        pdpSchemaProcessor4.LIZLLL(LIZJ(), this.LIZJ.getActivityWillFinish());
        LJII();
        PdpSchemaProcessor pdpSchemaProcessor5 = this.LJ;
        if (pdpSchemaProcessor5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor5 = null;
        }
        this.LJFF = pdpSchemaProcessor5.LIZJ();
        PdpSchemaProcessor pdpSchemaProcessor6 = this.LJ;
        if (pdpSchemaProcessor6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor6 = null;
        }
        this.LJI = pdpSchemaProcessor6.LIZIZ(this.LJII);
        C335120CyB c335120CyBLIZIZ3 = LIZIZ();
        String strLIZJ = LIZJ();
        PdpSchemaProcessor pdpSchemaProcessor7 = this.LJ;
        if (pdpSchemaProcessor7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor7 = null;
        }
        V4NativeParams v4NativeParams = this.LJI;
        if (v4NativeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nativeParams");
            v4NativeParams = null;
        }
        c335120CyBLIZIZ3.getClass();
        C335120CyB.LIZLLL(strLIZJ, pdpSchemaProcessor7, v4NativeParams);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PdpStarter.startFromSchema cid=");
        PdpSchemaProcessor pdpSchemaProcessor8 = this.LJ;
        if (pdpSchemaProcessor8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor8 = null;
        }
        sb.append(pdpSchemaProcessor8.LJIIIIZZ().LJ());
        sb.append(" sid=");
        sb.append(LIZJ());
        C0D4A.LIZIZ(StringBuilderCache.release(sb), null, 6);
        PdpSchemaProcessor pdpSchemaProcessor9 = this.LJ;
        if (pdpSchemaProcessor9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor9 = null;
        }
        if (pdpSchemaProcessor9.LJIIL().LJ.length() == 0) {
            ECProcessMonitor.LJIIJ(ECProcessMonitor.LIZ, "ec_product_detail", "enter_page", "promotion_id is nil", null, null, null, LIZJ(), 116);
        }
        C332270Cta c332270Cta = C332270Cta.LIZ;
        Context context2 = this.LIZ;
        c332270Cta.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context2);
        if (activityLIZ == null && (activityLIZ = ECAppInfoService.INSTANCE.getCurrentActivity()) == null) {
            C0D0X.LIZJ("schema_parse", "failed", "activity is null", true, null);
            return;
        }
        PdpSchemaProcessor pdpSchemaProcessor10 = this.LJ;
        if (pdpSchemaProcessor10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor10 = null;
        }
        LJFF(pdpSchemaProcessor10.LJIIL().LJFF);
        PdpSchemaProcessor pdpSchemaProcessor11 = this.LJ;
        if (pdpSchemaProcessor11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor11 = null;
        }
        if (Intrinsics.areEqual(pdpSchemaProcessor11.LJII().LIZLLL, Boolean.FALSE)) {
            C333630Cvm.LIZ.getClass();
            C333630Cvm.LIZ(activityLIZ);
            C333730Cvw.LIZ(activityLIZ);
        }
        this.LJII = System.currentTimeMillis();
        C335190CyI c335190CyI = new C335190CyI();
        c335190CyI.LIZIZ(new ALambdaS891S0100000_7(this, 178));
        c335190CyI.LIZIZ(new ALambdaS891S0100000_7(this, 179));
        c335190CyI.LIZ(new ALambdaS891S0100000_7(this, 180));
        c335190CyI.LIZ(new ALambdaS891S0100000_7(this, 181));
        c335190CyI.LIZJ();
        boolean z3 = PdpMessageOpt.LIZ;
        String strLIZJ2 = LIZJ();
        PdpSchemaProcessor pdpSchemaProcessor12 = this.LJ;
        if (pdpSchemaProcessor12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
        } else {
            pdpSchemaProcessor2 = pdpSchemaProcessor12;
        }
        PdpMessageOpt.LJ(strLIZJ2, Intrinsics.areEqual(pdpSchemaProcessor2.LJII().LIZLLL, Boolean.TRUE));
    }

    public final void LJFF(String str) {
        if (C337140D3l.LIZIZ()) {
            ThreadUtilKt.LIZIZ(new ALambdaS838S0100000_7(this, 408));
            return;
        }
        if (str == null || !StringUtilKt.isNotNullOrEmpty(str)) {
            return;
        }
        ECUrlModel eCUrlModel = new ECUrlModel();
        eCUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(str));
        eCUrlModel.setUri(str);
        ECFrescoHelper.loadBitmapSynchronized(eCUrlModel, -1, -1, new ECFrescoHelper.ConsumerC() { // from class: X.0CyL
            @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.ConsumerC
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
            }
        });
    }

    public final void LJ(PDPPreloadStrategy preloadStrategy) {
        Intrinsics.checkNotNullParameter(preloadStrategy, "preloadStrategy");
        PdpSchemaProcessor pdpSchemaProcessor = new PdpSchemaProcessor(this.LIZ, this.LIZIZ);
        PdpCustomizableParams pdpCustomizableParams = this.LIZJ;
        pdpCustomizableParams.setPreload(true);
        pdpSchemaProcessor.LIZ(pdpCustomizableParams);
        this.LJ = pdpSchemaProcessor;
        pdpSchemaProcessor.LIZLLL(LIZJ(), this.LIZJ.getActivityWillFinish());
        LJII();
        PdpSchemaProcessor pdpSchemaProcessor2 = this.LJ;
        PdpSchemaProcessor pdpSchemaProcessor3 = null;
        if (pdpSchemaProcessor2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor2 = null;
        }
        this.LJFF = pdpSchemaProcessor2.LIZJ();
        PdpSchemaProcessor pdpSchemaProcessor4 = this.LJ;
        if (pdpSchemaProcessor4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor4 = null;
        }
        this.LJI = pdpSchemaProcessor4.LIZIZ(this.LJII);
        C335120CyB c335120CyBLIZIZ = LIZIZ();
        String strLIZJ = LIZJ();
        PdpSchemaProcessor pdpSchemaProcessor5 = this.LJ;
        if (pdpSchemaProcessor5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            pdpSchemaProcessor5 = null;
        }
        V4NativeParams v4NativeParams = this.LJI;
        if (v4NativeParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nativeParams");
            v4NativeParams = null;
        }
        c335120CyBLIZIZ.getClass();
        C335120CyB.LIZLLL(strLIZJ, pdpSchemaProcessor5, v4NativeParams);
        PdpSchemaProcessor pdpSchemaProcessor6 = this.LJ;
        if (pdpSchemaProcessor6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
        } else {
            pdpSchemaProcessor3 = pdpSchemaProcessor6;
        }
        LJFF(pdpSchemaProcessor3.LJIIL().LJFF);
        this.LJII = System.currentTimeMillis();
        C335190CyI c335190CyI = new C335190CyI();
        c335190CyI.LIZ(AFLambdaS359S0000000_7.get$arr$(91));
        c335190CyI.LIZ(new ALambdaS480S0200000_7(this, preloadStrategy, 66));
        c335190CyI.LIZJ();
    }

    public PdpStarter(Context context, Uri uri, PdpCustomizableParams pdpParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(pdpParams, "pdpParams");
        this.LIZ = context;
        this.LIZIZ = uri;
        this.LIZJ = pdpParams;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(320));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 405));
        C334280Cwp c334280Cwp = new C334280Cwp(0);
        if (C334320Cwt.LJII) {
            c334280Cwp.LIZJ = new PdpPreloadController();
        }
        this.LJIIJJI = c334280Cwp;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 404));
        PdpSliceRegister.LIZ.getClass();
        SlcOsUtils.executeOnUIThread(new PdpSliceRegister$register$1());
        PdpSliceRegister.LIZ(context);
    }
}

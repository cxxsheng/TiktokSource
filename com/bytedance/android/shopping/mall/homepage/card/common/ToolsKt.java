package com.bytedance.android.shopping.mall.homepage.card.common;

import X.C0JYJ;
import X.C0N35;
import X.C0NFK;
import X.C385701Vc;
import X.C591350N1e;
import X.InterfaceC587000MtT;
import X.InterfaceC587680MuZ;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.ability.IDataResolver;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.api.mall.ILegouMallService;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.filter.RenderScriptBlurFilter;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commerce.sdk.mall.legou.impl.LegouMallServiceDefaultImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ToolsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(281));

    public static final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setImportantForAccessibility(2);
    }

    public static final String LJJIIZ(Object obj) {
        if (obj == null) {
            return null;
        }
        return C591350N1e.LIZLLL(obj);
    }

    public static final String LJ(BaseViewHolder baseViewHolder) {
        String str;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        Object objLJII = LJII("enter_from", LJIIIZ(baseViewHolder));
        if (!(objLJII instanceof String) || (str = (String) objLJII) == null) {
            return "";
        }
        return str;
    }

    public static final int LJFF(BaseViewHolder baseViewHolder) {
        IDataResolver iDataResolver;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        AbilityManager abilityManager = baseViewHolder.getAbilityManager();
        if (abilityManager != null && (iDataResolver = (IDataResolver) abilityManager.getAbility(IDataResolver.class)) != null) {
            return iDataResolver.getIndexInSectionByPosition(baseViewHolder.getAdapterPosition());
        }
        return -1;
    }

    public static final String LJIIIIZZ(BaseViewHolder baseViewHolder) {
        String str;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        Object objLJII = LJII("page_name", LJIIIZ(baseViewHolder));
        if (!(objLJII instanceof String) || (str = (String) objLJII) == null) {
            return "";
        }
        return str;
    }

    public static final int LJIILIIL(Context context) {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels;
        }
        return UIUtils.getScreenWidth(context);
    }

    public static final int LJIILJJIL(BaseViewHolder baseViewHolder) {
        IDataResolver iDataResolver;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        AbilityManager abilityManager = baseViewHolder.getAbilityManager();
        if (abilityManager != null && (iDataResolver = (IDataResolver) abilityManager.getAbility(IDataResolver.class)) != null) {
            return iDataResolver.getSectionIndexByPosition(baseViewHolder.getAdapterPosition());
        }
        return -1;
    }

    public static final void LJJIIJ(SimpleDraweeView simpleDraweeView) {
        Animatable animatable;
        Intrinsics.checkNotNullParameter(simpleDraweeView, "<this>");
        DraweeController controller = simpleDraweeView.getController();
        if (controller != null && (animatable = controller.getAnimatable()) != null && (!animatable.isRunning())) {
            animatable.start();
        }
    }

    public static final void LJJIIJZLJL(SimpleDraweeView simpleDraweeView) {
        Animatable animatable;
        Intrinsics.checkNotNullParameter(simpleDraweeView, "<this>");
        DraweeController controller = simpleDraweeView.getController();
        if (controller != null && (animatable = controller.getAnimatable()) != null && animatable.isRunning()) {
            animatable.stop();
        }
    }

    public static final Map<String, Object> LJIIIZ(BaseViewHolder baseViewHolder) {
        C0JYJ c0jyj;
        Map<String, Object> queryMap;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        AbilityManager abilityManager = baseViewHolder.getAbilityManager();
        if (abilityManager == null || (c0jyj = (C0JYJ) abilityManager.getAbility(C0JYJ.class)) == null || (queryMap = c0jyj.getQueryMap()) == null) {
            return new LinkedHashMap();
        }
        return queryMap;
    }

    public static final String LJIIJ(BaseViewHolder baseViewHolder) {
        String str;
        ECTrackDataVO trackData;
        HashMap<String, Object> trackCommonData;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        ECHybridListItemVO itemData = baseViewHolder.getItemData();
        Object objLJII = null;
        if (itemData != null && (trackData = itemData.getTrackData()) != null && (trackCommonData = trackData.getTrackCommonData()) != null) {
            objLJII = LJII("request_id", trackCommonData);
        }
        if (!(objLJII instanceof String) || (str = (String) objLJII) == null) {
            return "";
        }
        return str;
    }

    public static final String LJIILL(BaseViewHolder baseViewHolder) {
        String str;
        ECTrackDataVO trackData;
        HashMap<String, Object> trackCommonData;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        ECHybridListItemVO itemData = baseViewHolder.getItemData();
        Object objLJII = null;
        if (itemData != null && (trackData = itemData.getTrackData()) != null && (trackCommonData = trackData.getTrackCommonData()) != null) {
            objLJII = LJII("tab_id", trackCommonData);
        }
        if (!(objLJII instanceof String) || (str = (String) objLJII) == null) {
            return "";
        }
        return str;
    }

    public static final String LJIILLIIL(BaseViewHolder baseViewHolder) {
        String str;
        ECTrackDataVO trackData;
        HashMap<String, Object> trackCommonData;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        ECHybridListItemVO itemData = baseViewHolder.getItemData();
        Object objLJII = null;
        if (itemData != null && (trackData = itemData.getTrackData()) != null && (trackCommonData = trackData.getTrackCommonData()) != null) {
            objLJII = LJII("tab_name", trackCommonData);
        }
        if (!(objLJII instanceof String) || (str = (String) objLJII) == null) {
            return "";
        }
        return str;
    }

    public static final String LJIIJJI(BaseViewHolder baseViewHolder) {
        String str;
        HashMap map;
        String strLIZ;
        InterfaceC587000MtT interfaceC587000MtT;
        String strLIZ2;
        boolean z;
        C0N35 c0n35;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        HybridAppInfoService.INSTANCE.getClass();
        boolean z2 = false;
        String str2 = null;
        if (HybridAppInfoService.LJIIIIZZ()) {
            AbilityManager abilityManager = baseViewHolder.getAbilityManager();
            if (abilityManager != null && (c0n35 = (C0N35) abilityManager.getAbility(C0N35.class)) != null) {
                strLIZ2 = c0n35.LIZ();
            } else {
                strLIZ2 = null;
            }
            if (strLIZ2 != null) {
                if (strLIZ2.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return strLIZ2;
                }
            }
        }
        Map<String, Object> mapLJIIIZ = LJIIIZ(baseViewHolder);
        String str3 = "";
        if (mapLJIIIZ.containsKey("cachedSceneId")) {
            Object obj = mapLJIIIZ.get("cachedSceneId");
            if (obj instanceof String) {
                str2 = (String) obj;
            }
            if (str2 == null) {
                return "";
            }
            return str2;
        }
        Object objLJII = LJII("entrance_info", LJIIIZ(baseViewHolder));
        if (objLJII instanceof String) {
            str = (String) objLJII;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        C385701Vc.LIZ.getClass();
        if (str.length() == 0) {
            z2 = true;
        }
        if (z2) {
            strLIZ = C385701Vc.LIZ("");
        } else {
            try {
                map = (HashMap) new Gson().fromJson(str, (Type) HashMap.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.car.com.car47", "gecsceid", "java/lang/Throwable", ProfileManager.VERSION);
                String message = th.getMessage();
                if (message == null) {
                    message = "none";
                }
                Logger.d("puffone-CardSchemaUtils.getEcomSceneId", message);
                map = null;
            }
            if (map != null && map.containsKey("ecom_scene_id")) {
                Object obj2 = map.get("ecom_scene_id");
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                }
                if (str2 != null) {
                    str3 = str2;
                }
                strLIZ = C385701Vc.LIZ(str3);
            } else {
                strLIZ = C385701Vc.LIZ("");
            }
        }
        Map insertKeyValues = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cachedSceneId", strLIZ));
        Intrinsics.checkNotNullParameter(insertKeyValues, "insertKeyValues");
        AbilityManager abilityManager2 = baseViewHolder.getAbilityManager();
        if (abilityManager2 != null && (interfaceC587000MtT = (InterfaceC587000MtT) abilityManager2.getAbility(InterfaceC587000MtT.class)) != null) {
            interfaceC587000MtT.LIZ(insertKeyValues);
        }
        return strLIZ;
    }

    public static final PipelineDraweeControllerBuilder LIZLLL(final SimpleDraweeView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0C37
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                if (((ImageInfo) obj) != null) {
                    int width = (int) ((view.getWidth() * r5.getHeight()) / r5.getWidth());
                    if (width <= 0) {
                        width = view.getWidth();
                    }
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams != null && layoutParams.height != width) {
                        layoutParams.height = width;
                        view.requestLayout();
                    }
                }
            }
        };
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
        pipelineDraweeControllerBuilder.setUri(url);
        return pipelineDraweeControllerBuilder;
    }

    public static final Object LJII(String key, Map map) {
        Object obj;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!map.containsKey(key) || (obj = map.get(key)) == null) {
            return "";
        }
        return obj;
    }

    public static final void LJIL(View view, String contentDescription) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        view.setImportantForAccessibility(1);
        view.setFocusable(true);
        view.setContentDescription(contentDescription);
    }

    public static final void LJJIFFI(View view, String str) {
        ConstraintLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null && !Intrinsics.areEqual(layoutParams.dimensionRatio, str)) {
            layoutParams.dimensionRatio = str;
            view.requestLayout();
        }
    }

    public static final void LJJII(float f, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        final float fDip2Px = UIUtils.dip2Px(view.getContext(), f);
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08L8
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view2, Outline outline) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), fDip2Px);
            }
        });
        view.setClipToOutline(true);
    }

    public static final String LJI(int i, BaseViewHolder baseViewHolder) {
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJ(baseViewHolder));
        sb.append('.');
        sb.append(LJIIIIZZ(baseViewHolder));
        sb.append(".moduleinsert_card.component");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static final void LJJIII(ECHybridListItemVO eCHybridListItemVO, Map params) {
        ECTrackDataVO trackData;
        HashMap<String, Object> trackCommonData;
        Intrinsics.checkNotNullParameter(params, "params");
        if (eCHybridListItemVO != null && (trackData = eCHybridListItemVO.getTrackData()) != null && (trackCommonData = trackData.getTrackCommonData()) != null) {
            for (Map.Entry<String, Object> entry : trackCommonData.entrySet()) {
                params.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public static final String LJIIL(Integer num, String scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        if (!StringsKt__StringsKt.contains$default((CharSequence) scheme, (CharSequence) "thread_strategy", false, 2, (Object) null) && num != null && num.intValue() > 0 && LoaderUtils.INSTANCE.isNotNullOrEmpty(scheme)) {
            if (StringsKt__StringsJVMKt.endsWith$default(scheme, "&", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('{');
                sb.append(scheme);
                sb.append("}thread_strategy=");
                sb.append(num);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(scheme);
            sb2.append("&thread_strategy=");
            sb2.append(num);
            return StringBuilderCache.release(sb2);
        }
        return scheme;
    }

    public static final String LJJIJ(String str, String recommendInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("recommend_info");
            if (strOptString != null && strOptString.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                jSONObject.putOpt("recommend_info", recommendInfo);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.car.com.ToolsKt", "windVaneParamsFillRC", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1866constructorimpl(Result.m1865boximpl(objCreateFailure));
                return null;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.sh.ma.ho.car.com.ToolsKt", "windVaneParamsFillRC", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                return null;
            }
        }
    }

    public static final String LJIJ(String url, Map<String, ? extends Object> query) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(query, "query");
        if (url.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(url);
        if (sb.indexOf("?") == -1) {
            sb.append("?");
        } else {
            sb.append("&");
        }
        ArrayList arrayList = new ArrayList(query.size());
        for (Map.Entry entry : ((LinkedHashMap) query).entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((String) entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            arrayList.add(StringBuilderCache.release(sb2));
        }
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, "&", null, null, 0, null, null, 62, null));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final void LJIJI(BaseViewHolder baseViewHolder, String pageName, String scene) {
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(scene, "scene");
        ILegouMallService iLegouMallServiceLIZ = LegouMallServiceDefaultImpl.LIZ();
        if (iLegouMallServiceLIZ != null) {
            iLegouMallServiceLIZ.LJIIL(pageName, scene);
        }
    }

    public static final Bitmap LIZ(Context context, Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (i <= 0) {
            return bitmap;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        RenderScriptBlurFilter.blurBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bitmap, context, 25);
        return LIZ(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, i - 1);
    }

    public static final void LJIJJ(final BaseViewHolder baseViewHolder, final String schema, final String scene) {
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene.length() == 0) {
            return;
        }
        ECHybrid.INSTANCE.getClass();
        ECHybrid.LIZIZ().submit(new Runnable() { // from class: X.0MwB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Unit unit;
                C0N50 iHybridHostEventService;
                BaseViewHolder baseViewHolder2 = baseViewHolder;
                String str = schema;
                String str2 = scene;
                try {
                    JSONObject jSONObject = ECHybridGsonUtilKt.toJSONObject(ToolsKt.LJIIIZ(baseViewHolder2));
                    jSONObject.remove("mall_lynx_config");
                    Uri uri = Uri.parse(str);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    JSONObject jSONObject2 = ECHybridGsonUtilKt.toJSONObject(C626502Ps.LJI(uri));
                    IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                    if (iHybridHostServiceObtainECHostService != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService.getIHybridHostEventService()) != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("business", "mall");
                        jSONObject3.put("location", str2);
                        jSONObject3.put("in_schema", jSONObject);
                        jSONObject3.put("out_schema", jSONObject2);
                        jSONObject3.put("origin_schema", str);
                        iHybridHostEventService.logV3("schema_report", jSONObject3);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.car.com.ToolsKt$reportSchemaDiff$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }

    public static final CommonModel$Price LJIIZILJ(long j, Long l, String str) {
        String strValueOf;
        String strRelease;
        String str2;
        String str3;
        String str4 = str;
        if (j >= 1000000) {
            strValueOf = String.valueOf(j / 1000000);
            long j2 = (j % 1000000) / 100000;
            str2 = "万";
            if (j2 == 0) {
                strRelease = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('.');
                sb.append(j2);
                strRelease = StringBuilderCache.release(sb);
            }
        } else {
            strValueOf = String.valueOf(j / 100);
            long j3 = j % 100;
            if (j3 == 0) {
                strRelease = "";
                str2 = "";
            } else {
                if (j3 >= 10) {
                    if (j3 % 10 == 0) {
                        j3 /= 10;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('.');
                    sb2.append(j3);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(".0");
                    sb3.append(j3);
                    strRelease = StringBuilderCache.release(sb3);
                }
                str2 = "";
            }
        }
        if (l == null || l.longValue() == 0 || l.longValue() == j || strValueOf.length() + strRelease.length() > 5) {
            str3 = "";
        } else {
            str3 = "起";
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = "";
        }
        return new CommonModel$Price("¥", strValueOf, strRelease, str2, str3, str4);
    }

    public static final int LIZJ(Number number, Context context, boolean z, Integer num) {
        int iLJIILIIL;
        Intrinsics.checkNotNullParameter(number, "<this>");
        if (z) {
            if (num != null && num.intValue() > 0) {
                iLJIILIIL = num.intValue();
            } else {
                iLJIILIIL = LJIILIIL(context);
            }
            return Math.round((number.floatValue() * iLJIILIIL) / 375);
        }
        ECDensityUtil.INSTANCE.getClass();
        return ECDensityUtil.LIZJ(number, context, true);
    }

    public static final void LJJ(BaseViewHolder baseViewHolder, View view, String btm, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("btm", btm);
        linkedHashMap.put("bcm", jSONObject);
        C0NFK.LIZ.getClass();
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        C0NFK.LIZLLL(pageFinderVia, linkedHashMap, true);
    }

    public static final void LJIJJLI(BaseViewHolder baseViewHolder, String eventName, String str, Map<String, ? extends Object> params, JSONObject jSONObject) {
        InterfaceC587680MuZ interfaceC587680MuZ;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("eventName", eventName);
        if (str != null && str.length() != 0) {
            linkedHashMap.put("btm", str);
        }
        if (jSONObject != null) {
            linkedHashMap.put("bcm", jSONObject);
        }
        linkedHashMap.put("params", params);
        AbilityManager abilityManager = baseViewHolder.getAbilityManager();
        if (abilityManager != null && (interfaceC587680MuZ = (InterfaceC587680MuZ) abilityManager.getAbility(InterfaceC587680MuZ.class)) != null) {
            interfaceC587680MuZ.LIZ(linkedHashMap, null, null, false);
        }
    }

    public static final boolean LJJIIZI(View view, float f, Integer num, Integer num2, MutablePropertyReference0Impl mutablePropertyReference0Impl, boolean z, boolean z2, Integer num3) {
        int iIntValue;
        int iLIZJ;
        if (num != null) {
            num.intValue();
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = num.intValue();
            }
            float f2 = iIntValue * f;
            if (z2) {
                iLIZJ = LIZJ(Float.valueOf(f2), view.getContext(), true, num3);
            } else {
                iLIZJ = (int) f2;
            }
            if (iLIZJ != ((Number) mutablePropertyReference0Impl.get()).intValue()) {
                mutablePropertyReference0Impl.set(Integer.valueOf(iLIZJ));
                return true;
            }
        }
        return z;
    }

    public static void LJJI(View view, float f, CommonModel$LayoutStyle commonModel$LayoutStyle, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, boolean z, Integer num7, int i) {
        Integer width;
        Integer height;
        Integer left;
        Integer top;
        Integer right;
        Integer num8 = num7;
        boolean z2 = z;
        Integer num9 = num6;
        Integer num10 = num5;
        Integer num11 = num3;
        Integer num12 = num2;
        Integer num13 = num;
        Integer num14 = num4;
        float f2 = f;
        if ((i & 1) != 0) {
            f2 = 1.0f;
        }
        Integer bottom = null;
        if ((i & 2) != 0) {
            commonModel$LayoutStyle = null;
        }
        if ((i & 4) != 0) {
            num13 = null;
        }
        if ((i & 8) != 0) {
            num12 = null;
        }
        if ((i & 16) != 0) {
            num11 = null;
        }
        if ((i & 32) != 0) {
            num14 = null;
        }
        if ((i & 64) != 0) {
            num10 = null;
        }
        if ((i & 128) != 0) {
            num9 = null;
        }
        if ((i & 256) != 0) {
            z2 = false;
        }
        if ((i & 512) != 0) {
            num8 = null;
        }
        Intrinsics.checkNotNullParameter(view, "<this>");
        final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && layoutParams != null) {
            if (commonModel$LayoutStyle != null) {
                width = commonModel$LayoutStyle.getWidth();
            } else {
                width = null;
            }
            boolean zLJJIIZI = LJJIIZI(view, f2, num13, width, new MutablePropertyReference0Impl(layoutParams) { // from class: com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt$setCusScale$1$1
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Integer.valueOf(((ViewGroup.MarginLayoutParams) this.receiver).width);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((ViewGroup.MarginLayoutParams) this.receiver).width = ((Number) obj).intValue();
                }
            }, false, z2, num8);
            if (commonModel$LayoutStyle != null) {
                height = commonModel$LayoutStyle.getHeight();
            } else {
                height = null;
            }
            boolean zLJJIIZI2 = LJJIIZI(view, f2, num12, height, new MutablePropertyReference0Impl(layoutParams) { // from class: com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt$setCusScale$1$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Integer.valueOf(((ViewGroup.MarginLayoutParams) this.receiver).height);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((ViewGroup.MarginLayoutParams) this.receiver).height = ((Number) obj).intValue();
                }
            }, zLJJIIZI, z2, num8);
            if (commonModel$LayoutStyle != null) {
                left = commonModel$LayoutStyle.getLeft();
            } else {
                left = null;
            }
            boolean zLJJIIZI3 = LJJIIZI(view, f2, num11, left, new MutablePropertyReference0Impl(layoutParams) { // from class: com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt$setCusScale$1$3
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Integer.valueOf(((ViewGroup.MarginLayoutParams) this.receiver).leftMargin);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((ViewGroup.MarginLayoutParams) this.receiver).leftMargin = ((Number) obj).intValue();
                }
            }, zLJJIIZI2, z2, num8);
            if (commonModel$LayoutStyle != null) {
                top = commonModel$LayoutStyle.getTop();
            } else {
                top = null;
            }
            boolean zLJJIIZI4 = LJJIIZI(view, f2, num14, top, new MutablePropertyReference0Impl(layoutParams) { // from class: com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt$setCusScale$1$4
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Integer.valueOf(((ViewGroup.MarginLayoutParams) this.receiver).topMargin);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((ViewGroup.MarginLayoutParams) this.receiver).topMargin = ((Number) obj).intValue();
                }
            }, zLJJIIZI3, z2, num8);
            if (commonModel$LayoutStyle != null) {
                right = commonModel$LayoutStyle.getRight();
            } else {
                right = null;
            }
            boolean zLJJIIZI5 = LJJIIZI(view, f2, num10, right, new MutablePropertyReference0Impl(layoutParams) { // from class: com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt$setCusScale$1$5
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Integer.valueOf(((ViewGroup.MarginLayoutParams) this.receiver).rightMargin);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((ViewGroup.MarginLayoutParams) this.receiver).rightMargin = ((Number) obj).intValue();
                }
            }, zLJJIIZI4, z2, num8);
            if (commonModel$LayoutStyle != null) {
                bottom = commonModel$LayoutStyle.getBottom();
            }
            if (LJJIIZI(view, f2, num9, bottom, new MutablePropertyReference0Impl(layoutParams) { // from class: com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt$setCusScale$1$6
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Integer.valueOf(((ViewGroup.MarginLayoutParams) this.receiver).bottomMargin);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((ViewGroup.MarginLayoutParams) this.receiver).bottomMargin = ((Number) obj).intValue();
                }
            }, zLJJIIZI5, z2, num8)) {
                view.requestLayout();
            }
        }
    }
}

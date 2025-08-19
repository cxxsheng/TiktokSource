package com.ss.android.ugc.aweme.bizmodule.diamond.preload;

import X.C1000520c2B;
import X.C2003107mE;
import X.C2227308hI;
import X.C390901Xc;
import X.C919603br;
import X.C972830bJW;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.datasource.DataSource;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.lynx.fresco.FrescoImagePrefetchHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FrescoImagePrefetchExp;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2DiamondImageManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class NearbyC2DiamondImageManager {
    public static final C972830bJW<NearbyC2DiamondImageManager> LIZJ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(155));
    public final NearbyPageType LIZ;
    public C2003107mE LIZIZ;

    public NearbyC2DiamondImageManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public static void LIZJ(List list, Function1 function1) {
        String str;
        List<String> urlList;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C919603br c919603br = (C919603br) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("icon  -> ");
                UrlModel urlModelLIZ = c919603br.LIZ();
                if (urlModelLIZ != null && (urlList = urlModelLIZ.getUrlList()) != null) {
                    str = urlList.get(0);
                } else {
                    str = null;
                }
                sb.append(str);
                Logger.d("DiamondImageManager", StringBuilderCache.release(sb));
                UrlModel urlModelLIZ2 = c919603br.LIZ();
                if (urlModelLIZ2 != null) {
                    function1.invoke(urlModelLIZ2);
                }
            }
        }
    }

    public static final void LIZLLL(NearbyC2DiamondImageManager nearbyC2DiamondImageManager, UrlModel urlModel) {
        String str;
        List<String> urlList;
        if (urlModel == null || (urlList = urlModel.getUrlList()) == null || (str = urlList.get(0)) == null) {
            str = "";
        }
        if (((Boolean) NearbyC2FrescoImagePrefetchExp.LIZ.getValue()).booleanValue()) {
            nearbyC2DiamondImageManager.getClass();
            DataSource<Void> dataSourcePrefetchImageToBitmapCache = FrescoImagePrefetchHelper.prefetchImageToBitmapCache(str, Bitmap.Config.ARGB_8888, null);
            if (dataSourcePrefetchImageToBitmapCache != null) {
                dataSourcePrefetchImageToBitmapCache.subscribe(new C1000520c2B(), UiThreadImmediateExecutorService.getInstance());
                return;
            }
            return;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".png", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".jpg", false, 2, (Object) null)) {
            Lighten.load(C2227308hI.LIZ(urlModel)).LIZIZ();
        } else {
            Lighten.load(C2227308hI.LIZ(urlModel)).loadBitmap();
        }
    }

    public final void LIZ(String str, final String str2) {
        Map<String, Map<String, Object>> map = C390901Xc.LIZ;
        Map<String, Map<String, Map<String, Object>>> map2 = C390901Xc.LIZIZ;
        if (map2 == null || map2.size() <= 0 || str == null || str2 == null) {
            return;
        }
        Uri uri = Uri.parse(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uri.getQueryParameter("channel"));
        sb.append('$');
        sb.append(uri.getQueryParameter("bundle"));
        final String strRelease = StringBuilderCache.release(sb);
        Schedulers.computation().scheduleDirect(new Runnable() { // from class: X.0c2A
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Map<String, Map<String, Object>> map3 = C390901Xc.LIZ;
                    List<C391001Xd> listLIZ = C390901Xc.LIZ(strRelease);
                    if (listLIZ == null) {
                        return;
                    }
                    JsonElement jsonElement = new JsonParser().parse(str2);
                    ArrayList arrayList = new ArrayList();
                    NearbyC2DiamondImageManager nearbyC2DiamondImageManager = this;
                    for (C391001Xd c391001Xd : listLIZ) {
                        Intrinsics.checkNotNull(jsonElement);
                        List<Object> list = c391001Xd.LIZIZ;
                        C972830bJW<NearbyC2DiamondImageManager> c972830bJW = NearbyC2DiamondImageManager.LIZJ;
                        ArrayList arrayList2 = new ArrayList();
                        nearbyC2DiamondImageManager.getClass();
                        NearbyC2DiamondImageManager.LIZIZ(jsonElement, list, 0, arrayList2);
                        arrayList.addAll(arrayList2.subList(0, Math.min(arrayList2.size(), c391001Xd.LIZ)));
                    }
                    NearbyC2DiamondImageManager nearbyC2DiamondImageManager2 = this;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String url = (String) it.next();
                        nearbyC2DiamondImageManager2.getClass();
                        Intrinsics.checkNotNullParameter(url, "url");
                        DataSource<Void> dataSourcePrefetchImageToBitmapCache = FrescoImagePrefetchHelper.prefetchImageToBitmapCache(url, Bitmap.Config.ARGB_8888, null);
                        if (dataSourcePrefetchImageToBitmapCache != null) {
                            dataSourcePrefetchImageToBitmapCache.subscribe(new C1000520c2B(), UiThreadImmediateExecutorService.getInstance());
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.dia.pre1.NearbyC2DiamondImageManager$apiImagePreload$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void LIZIZ(JsonElement jsonElement, List list, int i, List list2) {
        String asString;
        int iIntValue;
        if (list == null) {
            return;
        }
        if (i >= list.size()) {
            if (jsonElement.isJsonPrimitive()) {
                String asString2 = jsonElement.getAsString();
                Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                list2.add(asString2);
                return;
            }
            return;
        }
        Object obj = list.get(i);
        if (jsonElement.isJsonObject() && (obj instanceof String)) {
            JsonElement jsonElement2 = jsonElement.getAsJsonObject().get((String) obj);
            Intrinsics.checkNotNullExpressionValue(jsonElement2, "get(...)");
            LIZIZ(jsonElement2, list, i + 1, list2);
            return;
        }
        if (jsonElement.isJsonArray()) {
            if (Intrinsics.areEqual(obj, "*")) {
                JsonArray asJsonArray = jsonElement.getAsJsonArray();
                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    Intrinsics.checkNotNull(next);
                    LIZIZ(next, list, i + 1, list2);
                }
                return;
            }
            if (!(obj instanceof Number) || (iIntValue = ((Number) obj).intValue()) < 0) {
                return;
            }
            JsonElement jsonElement3 = jsonElement.getAsJsonArray().get(iIntValue);
            Intrinsics.checkNotNullExpressionValue(jsonElement3, "get(...)");
            LIZIZ(jsonElement3, list, i + 1, list2);
            return;
        }
        if (!jsonElement.isJsonPrimitive() || (asString = jsonElement.getAsString()) == null) {
            return;
        }
        JsonElement jsonElement4 = GsonProtectorUtils.parse(new JsonParser(), asString);
        Intrinsics.checkNotNullExpressionValue(jsonElement4, "parse(...)");
        LIZIZ(jsonElement4, list, i, list2);
    }
}

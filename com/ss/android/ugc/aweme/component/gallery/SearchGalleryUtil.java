package com.ss.android.ugc.aweme.component.gallery;

import X.C0L26;
import X.C0L27;
import X.C1181120gjT;
import X.C207603165m;
import X.C784450UjA;
import X.InterfaceC784420Uj7;
import X.InterfaceC784470UjC;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.Window;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS338S0300000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class SearchGalleryUtil {
    @JvmStatic
    public static final void LIZ(Context context, final C784450UjA c784450UjA) {
        final Map<String, Object> mapCreateReportParams;
        Window window;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("galleryPreview start, btmId = ");
        sb.append(c784450UjA.LJI);
        sb.append(", btmPageId = ");
        sb.append(c784450UjA.LJII);
        C1181120gjT.LIZLLL("SearchGallery", StringBuilderCache.release(sb));
        if (c784450UjA.LIZ.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = c784450UjA.LIZ.iterator();
        int i = 0;
        while (true) {
            mapCreateReportParams = null;
            String str2 = null;
            mapCreateReportParams = null;
            mapCreateReportParams = null;
            mapCreateReportParams = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str3 = (String) next;
            List<String> list = c784450UjA.LIZIZ;
            if (list != null) {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(list, i);
            } else {
                str = null;
            }
            List<String> list2 = c784450UjA.LIZJ;
            if (list2 != null) {
                str2 = (String) CollectionsKt___CollectionsKt.getOrNull(list2, i);
            }
            arrayList.add(new C0L27(0, str3, str, str2));
            i = i2;
        }
        C207603165m c207603165m = new C207603165m(arrayList, c784450UjA.LJIIJ);
        final String str4 = c784450UjA.LJI;
        final String str5 = c784450UjA.LJII;
        if (str4 != null && str4.length() != 0 && str5 != null && str5.length() != 0) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(str5);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            mapCreateReportParams = btmSDK.createReportParams(str4, pageFinderVia);
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = c784450UjA.LJ;
        InterfaceC784420Uj7 interfaceC784420Uj7 = new InterfaceC784420Uj7() { // from class: X.0Uj6
            public long LIZ;

            @Override // X.InterfaceC784420Uj7
            public final void onDialogShow() {
                this.LIZ = System.currentTimeMillis();
                InterfaceC784420Uj7 interfaceC784420Uj72 = c784450UjA.LJIILIIL;
                if (interfaceC784420Uj72 != null) {
                    interfaceC784420Uj72.onDialogShow();
                }
                C1181120gjT.LIZLLL("SearchGallery", "gallery dialog show");
            }

            @Override // X.InterfaceC784420Uj7
            public final void onDialogDismiss() {
                String string;
                InterfaceC784420Uj7 interfaceC784420Uj72 = c784450UjA.LJIILIIL;
                if (interfaceC784420Uj72 != null) {
                    interfaceC784420Uj72.onDialogDismiss();
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
                C784400Uj5 c784400Uj5 = C784400Uj5.LIZ;
                int i3 = intRef.element;
                Map<String, Object> map = c784450UjA.LJIIIIZZ;
                Map<String, Object> map2 = mapCreateReportParams;
                c784400Uj5.getClass();
                if (map != null && !map.isEmpty()) {
                    try {
                        JSONObject jSONObject = new JSONObject(map);
                        jSONObject.put("duration", jCurrentTimeMillis);
                        jSONObject.put("is_fullscreen", ProfileManager.VERSION);
                        Object obj = map.get("list_item_id");
                        if (obj != null && (string = obj.toString()) != null && string.length() != 0 && string != null) {
                            jSONObject.put("search_third_item_id", string + '_' + i3);
                        }
                        if (map2 != null) {
                            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                                if (entry.getValue() != null) {
                                    jSONObject.put(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_text_time", jSONObject, "com.ss.android.ugc.aweme.component.gallery.SearchGalleryEventUtil", "com.ss.android.ugc.aweme.component.gallery.SearchGalleryEventUtil", "searchTextTime", "(ILjava/util/Map;Ljava/util/Map;J)V", "0");
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com3.gal.SearchGalleryEventUtil", "searchTextTime", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                C1181120gjT.LIZLLL("SearchGallery", "gallery dialog dismiss");
            }
        };
        InterfaceC784470UjC interfaceC784470UjC = new InterfaceC784470UjC() { // from class: X.0Uj4
            public final Set<Integer> LIZ = new LinkedHashSet();

            @Override // X.InterfaceC784470UjC
            public final void onPageSelected(int i3) {
                String string;
                intRef.element = i3;
                Function1<Integer, Unit> function1 = c784450UjA.LJIIL;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i3));
                }
                if (this.LIZ.contains(Integer.valueOf(i3))) {
                    return;
                }
                C784400Uj5 c784400Uj5 = C784400Uj5.LIZ;
                int i4 = intRef.element;
                Map<String, Object> map = c784450UjA.LJIIIIZZ;
                Map<String, Object> map2 = mapCreateReportParams;
                c784400Uj5.getClass();
                if (map != null && !map.isEmpty()) {
                    try {
                        JSONObject jSONObject = new JSONObject(map);
                        jSONObject.put("is_fullscreen", ProfileManager.VERSION);
                        Object obj = map.get("list_item_id");
                        if (obj != null && (string = obj.toString()) != null && string.length() != 0 && string != null) {
                            jSONObject.put("search_third_item_id", string + '_' + i4);
                        }
                        if (map2 != null) {
                            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                                if (entry.getValue() != null) {
                                    jSONObject.put(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_result_show", jSONObject, "com.ss.android.ugc.aweme.component.gallery.SearchGalleryEventUtil", "com.ss.android.ugc.aweme.component.gallery.SearchGalleryEventUtil", "searchResultShow", "(ILjava/util/Map;Ljava/util/Map;)V", "0");
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com3.gal.SearchGalleryEventUtil", "searchResultShow", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                this.LIZ.add(Integer.valueOf(i3));
            }
        };
        ALambdaS338S0300000_19 aLambdaS338S0300000_19 = new ALambdaS338S0300000_19(c784450UjA, (C784450UjA) intRef, (Ref.IntRef) mapCreateReportParams, (Map<String, ? extends Object>) 2);
        Function2<Integer, SmartRoute, Unit> function2 = new Function2<Integer, SmartRoute, Unit>() { // from class: com.ss.android.ugc.aweme.component.gallery.SearchGalleryUtil$galleryPreview$beforeOpenSchema$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, SmartRoute smartRoute) {
                String str6;
                num.intValue();
                SmartRoute smartRoute2 = smartRoute;
                String str7 = str4;
                if (str7 != null && str7.length() != 0 && (str6 = str5) != null && str6.length() != 0) {
                    BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                    String str8 = str4;
                    PageFinder pageFinderVia2 = PageFinder.via(str5);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                    String strCreateJumpSourceBtmToken = btmSDK2.createJumpSourceBtmToken(str8, pageFinderVia2, null);
                    if (smartRoute2 != null) {
                        smartRoute2.withParam("source_btm_token", strCreateJumpSourceBtmToken);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        SearchPreviewDialog searchPreviewDialog = new SearchPreviewDialog(context, c207603165m, c784450UjA.LJFF, R.drawable.__res_0x7f08261b, interfaceC784420Uj7, interfaceC784470UjC);
        C0L26 c0l26 = new C0L26(context);
        c0l26.f = aLambdaS338S0300000_19;
        c0l26.g = function2;
        LinearLayout linearLayout = c0l26.c;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(c0l26, 1822));
        }
        searchPreviewDialog.addIndicatorView(c0l26);
        searchPreviewDialog.setInfinityLoop(c784450UjA.LIZLLL);
        if (Intrinsics.areEqual(c784450UjA.LJIIJJI, Boolean.TRUE) && (window = searchPreviewDialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 8192, 8192);
        }
        searchPreviewDialog.show(c784450UjA.LJ);
    }
}

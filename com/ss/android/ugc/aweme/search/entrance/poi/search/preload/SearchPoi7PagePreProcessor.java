package com.ss.android.ugc.aweme.search.entrance.poi.search.preload;

import X.C1002120c4l;
import X.C1002150c4o;
import X.C1IUN;
import android.app.Activity;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.search.entrance.poi.search.preload.SearchLife7PagePreloadRequestExp;
import com.ss.android.ugc.aweme.search.entrance.poi.search.preload.SearchPoi7PagePreProcessor;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class SearchPoi7PagePreProcessor implements ISubPagePreProcess {
    public static volatile SearchPoi7PagePreProcessor LIZ;

    public static SearchPoi7PagePreProcessor LIZLLL() {
        if (LIZ == null) {
            synchronized (SearchPoi7PagePreProcessor.class) {
                if (LIZ == null) {
                    LIZ = new SearchPoi7PagePreProcessor();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess
    public final NearbyHalfType nearbyHalfType() {
        return NearbyHalfType.SEARCH_HALF;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess
    public final boolean LIZIZ(NearbyOpenSubPageStruct subPageStruct) {
        Intrinsics.checkNotNullParameter(subPageStruct, "subPageStruct");
        if (subPageStruct.getUiStyle() == 1 && C1002150c4o.LIZIZ.LJII()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess
    public final boolean isMatch(NearbyPageType pageType, String str) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (str == null || pageType != NearbyPageType.TAB_GROUP_BUY || !StringsKt__StringsJVMKt.startsWith$default(str, "aweme://search", false, 2, null)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess
    public final void LIZ(final NearbyPageType pageType, NearbyOpenSubPageStruct subPageStruct) {
        final Activity topActivity;
        final String subPageURL;
        C1IUN c1iun;
        SearchResultParam searchResultParamLLLLLZ;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(subPageStruct, "subPageStruct");
        if (!SearchLife7PagePreloadRequestExp.LIZ() || (topActivity = ActivityStack.getTopActivity()) == null || (subPageURL = subPageStruct.getSubPageURL()) == null) {
            return;
        }
        if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            Window window = topActivity.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0c3e
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1IUN c1iun2;
                        SearchResultParam searchResultParamLLLLLZ2;
                        SearchPoi7PagePreProcessor searchPoi7PagePreProcessor = this.a;
                        NearbyPageType nearbyPageType = pageType;
                        String str = subPageURL;
                        Activity activity = topActivity;
                        searchPoi7PagePreProcessor.getClass();
                        if (SearchLife7PagePreloadRequestExp.LIZ() && (searchResultParamLLLLLZ2 = (c1iun2 = C1IUN.LIZJ).LLLLLZ(activity, str)) != null) {
                            searchResultParamLLLLLZ2.nearbyPageType = nearbyPageType;
                            c1iun2.LLLZIIL(activity, searchResultParamLLLLLZ2);
                        }
                    }
                });
                return;
            }
            return;
        }
        if (!SearchLife7PagePreloadRequestExp.LIZ() || (searchResultParamLLLLLZ = (c1iun = C1IUN.LIZJ).LLLLLZ(topActivity, subPageURL)) == null) {
            return;
        }
        searchResultParamLLLLLZ.nearbyPageType = pageType;
        c1iun.LLLZIIL(topActivity, searchResultParamLLLLLZ);
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess
    public final String LIZJ(NearbyPageType pageType, String str, String str2, NearbyOpenSubPageStruct subPage) throws JSONException {
        Integer intOrNull;
        boolean z;
        Float fValueOf;
        boolean z2;
        String str3;
        String str4;
        String str5;
        String str6;
        String schema = str;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(subPage, "subPage");
        Uri uri = Uri.parse(schema);
        String queryParameter = uri.getQueryParameter("is_life_7page");
        JSONObject jSONObject = null;
        if (queryParameter != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter);
        } else {
            intOrNull = null;
        }
        if (intOrNull != null && intOrNull.intValue() == 1) {
            int uiStyle = subPage.getUiStyle();
            Intrinsics.checkNotNull(uri);
            Uri.Builder builderBuildUpon = SchemaUtilsKt.removeQueryParameterSafely(uri, "should_set_background_when_part_show").buildUpon();
            String str7 = "";
            if (uiStyle == 1) {
                Float fLJ = C1002150c4o.LIZIZ.LJ(subPage, NearbyHalfType.SEARCH_HALF);
                if (fLJ != null) {
                    fValueOf = Float.valueOf(fLJ.floatValue());
                } else {
                    fValueOf = null;
                }
                str3 = "0";
                if (subPage.getDisableSlideClose() != 1) {
                    str5 = "";
                } else {
                    str5 = "0";
                }
                if (str2 != null) {
                    str7 = str2;
                }
                z2 = false;
                z = true;
                str4 = ProfileManager.VERSION;
                str6 = "0";
            } else {
                z = false;
                fValueOf = null;
                z2 = true;
                str3 = ProfileManager.VERSION;
                str4 = "";
                str5 = "";
                str6 = "";
            }
            builderBuildUpon.appendQueryParameter("should_set_background_when_part_show", str3);
            C1002120c4l c1002120c4l = new C1002120c4l(str4, fValueOf, str5, str6, str7, z, z2);
            try {
                JSONObject jSONObject2 = new JSONObject();
                String str8 = c1002120c4l.LIZ;
                if (str8 != null) {
                    jSONObject2.put("life_half_container_add_close_button", str8);
                }
                Float f = c1002120c4l.LIZIZ;
                if (f != null) {
                    jSONObject2.put("life_half_container_display_height", Float.valueOf(f.floatValue()));
                }
                String str9 = c1002120c4l.LIZJ;
                if (str9 != null) {
                    jSONObject2.put("life_half_container_close_gesture_enabled", str9);
                }
                String str10 = c1002120c4l.LIZLLL;
                if (str10 != null) {
                    jSONObject2.put("life_half_container_show_top_indicator", str10);
                }
                String str11 = c1002120c4l.LJ;
                if (str11 != null) {
                    jSONObject2.put("open_session_delegate_id", str11);
                }
                jSONObject2.put("life_half_enable_nearby_delegate", c1002120c4l.LJFF);
                jSONObject2.put("life_half_enable_part_show_mask_click", c1002120c4l.LJI);
                jSONObject = jSONObject2;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.pre1.sea350", "bupaguicon", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "tryAppendLifePartShowParams lifeHalfContainerAddCloseButton : " + c1002120c4l.LIZ + ", lifeHalfContainerDisplayHeight : " + c1002120c4l.LIZIZ + ", lifeHalfContainerCloseGestureEnabled : " + c1002120c4l.LIZJ + ", lifeHalfContainerShowTopIndicator : " + c1002120c4l.LIZLLL + ", finalOpenSessionId : " + c1002120c4l.LJ);
            }
            if (jSONObject != null) {
                schema = builderBuildUpon.appendQueryParameter("page_ui_config", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build().toString();
                Intrinsics.checkNotNull(schema);
            }
        }
        Intrinsics.checkNotNullParameter(schema, "schema");
        return schema;
    }
}

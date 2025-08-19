package com.bytedance.xbridge.cn.gen;

import X.AbstractC543801xR;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.ab.SlidesDetailAutoPlayOptAB;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core.PageMutePresenter;
import com.bytedance.ies.ugc.aweme.photos.log.PhotosALog;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.FixedFeedDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class xbridge3_Creator_startSlidesDetailActivity {
    public static IDLXBridgeMethod create() {
        return new AbstractC543801xR() { // from class: X.0teW
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                SlidesDetailParamsProxy.Builder builderLIZ;
                boolean zBooleanValue;
                final InterfaceC544001xT params = (InterfaceC544001xT) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = ActivityStack.getTopActivity();
                }
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null, no available activity", null, 4, null);
                    Lazy lazy = PhotosALog.LIZ;
                    PhotosALog.LIZJ(5, "SlidesDetailActivityMethodIDL", "activity is null, no available activity");
                    return;
                }
                try {
                    final Aweme aweme = (Aweme) GsonUtil.getGson().fromJson(params.getAweme(), new TypeToken<Aweme>() { // from class: X.0teX
                    }.getType());
                    if (!C21629519e6.LJJJIL(aweme)) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "invalid aweme, not photo", null, 4, null);
                        Lazy lazy2 = PhotosALog.LIZ;
                        PhotosALog.LIZJ(5, "SlidesDetailActivityMethodIDL", "invalid aweme, not photo");
                        return;
                    }
                    Map<String, Object> extra = params.getExtra();
                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (extra != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(extra);
                            Iterator<String> itKeys = jSONObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                Intrinsics.checkNotNull(next);
                                String strOptString = jSONObject.optString(next);
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.f.xb.sli15", "gexma", "java/lang/Exception", ProfileManager.VERSION);
                            Lazy lazy3 = PhotosALog.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("json fail ");
                            sb.append(e.getMessage());
                            PhotosALog.LIZJ(5, "SlidesDetailActivityMethodIDL", StringBuilderCache.release(sb));
                        }
                    }
                    final String enterFrom = params.getEnterFrom();
                    InterfaceC1067450dm8 interfaceC1067450dm8 = new InterfaceC1067450dm8() { // from class: X.032Z
                        @Override // X.InterfaceC1067450dm8
                        public final ITrackContext mh() {
                            return null;
                        }

                        @Override // X.InterfaceC1067450dm8
                        public final InterfaceC1067450dm8 parentTrackNode() {
                            return null;
                        }

                        @Override // X.InterfaceC1067450dm8
                        public final InterfaceC1067450dm8 referrerTrackNode() {
                            return null;
                        }

                        @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
                        public final void w9(C03B7 trackParams) {
                            Intrinsics.checkNotNullParameter(trackParams, "trackParams");
                            if (StringExtKt.isNotNullOrEmpty(enterFrom) && Intrinsics.areEqual(enterFrom, "search_middle_page")) {
                                trackParams.LIZJ(ProfileManager.VERSION, "is_outer", false, "default");
                            }
                            for (Map.Entry<String, String> entry : linkedHashMap.entrySet()) {
                                trackParams.LIZJ(entry.getValue(), entry.getKey(), false, "default");
                            }
                        }
                    };
                    C1079290e5E c1079290e5E = C1079290e5E.LIZIZ;
                    String enterFrom2 = params.getEnterFrom();
                    if (Intrinsics.areEqual(params.getEnterFrom(), "search_middle_page")) {
                        builderLIZ = C1673300tXJ.LIZ(SlidesDetailParams.Companion);
                        builderLIZ.LJI(params.getEnterMethod());
                        builderLIZ.LJIILIIL(interfaceC1067450dm8);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("abName=");
                        sb2.append(SlidesDetailAutoPlayOptAB.LIZ);
                        sb2.append(" isMidAutoLoop=");
                        boolean z = SlidesDetailAutoPlayOptAB.LIZIZ;
                        sb2.append(z);
                        sb2.append(" isMidAutoSound=");
                        boolean z2 = SlidesDetailAutoPlayOptAB.LIZJ;
                        sb2.append(z2);
                        sb2.append(" isMidLoopWitchSound=");
                        boolean z3 = SlidesDetailAutoPlayOptAB.LIZLLL;
                        sb2.append(z3);
                        sb2.append("  isMidFollowMute=");
                        boolean z4 = SlidesDetailAutoPlayOptAB.LJ;
                        sb2.append(z4);
                        sb2.append(" shouldMute=");
                        sb2.append(PageMutePresenter.j);
                        ALog.d("SlidesDetailActivityMethodIDL", StringBuilderCache.release(sb2));
                        if (z4) {
                            if (z3) {
                                Boolean bool = PageMutePresenter.j;
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                } else if (!z2) {
                                    zBooleanValue = true;
                                } else {
                                    zBooleanValue = false;
                                }
                                boolean z5 = true ^ zBooleanValue;
                                builderLIZ.LJFF(z5);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("跟随、同步: isAutoLoop=");
                                sb3.append(z5);
                                sb3.append("  shouldMute=true");
                                ALog.d("SlidesDetailActivityMethodIDL", StringBuilderCache.release(sb3));
                            } else {
                                builderLIZ.LJFF(z);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("跟随、不同步: isAutoLoop=");
                                sb4.append(z);
                                sb4.append("  shouldMute=true");
                                ALog.d("SlidesDetailActivityMethodIDL", StringBuilderCache.release(sb4));
                            }
                        } else {
                            boolean z6 = !z2;
                            builderLIZ.setOptMuteBGM(Boolean.valueOf(z6));
                            builderLIZ.LJFF(z);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("不跟随: isAutoLoop=");
                            sb5.append(z);
                            sb5.append("  shouldMute=");
                            sb5.append(z6);
                            ALog.d("SlidesDetailActivityMethodIDL", StringBuilderCache.release(sb5));
                        }
                        builderLIZ.LIZIZ(z3);
                        C1673290tXI.LIZ(builderLIZ, params.getEnterFrom());
                    } else {
                        builderLIZ = C1673300tXJ.LIZ(SlidesDetailParams.Companion);
                        builderLIZ.setOptMuteBGM(Boolean.FALSE);
                        builderLIZ.LJFF(true);
                        builderLIZ.LJI(params.getEnterMethod());
                        builderLIZ.LJIILIIL(interfaceC1067450dm8);
                        C1673290tXI.LIZ(builderLIZ, params.getEnterFrom());
                    }
                    c1079290e5E.LIZ(new SlidesStartContext(ownerActivity, aweme, enterFrom2, builderLIZ), new IEnterResultHandler() { // from class: X.0M2h
                        @Override // com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler
                        public final void onEnterFail() {
                            DetailFeedParam detailFeedParam = new DetailFeedParam();
                            Aweme aweme2 = aweme;
                            InterfaceC544001xT interfaceC544001xT = params;
                            detailFeedParam.setAid(aweme2.getAid());
                            detailFeedParam.setEnterFrom(interfaceC544001xT.getEnterFrom());
                            detailFeedParam.setEnterMethodValue(interfaceC544001xT.getEnterMethod());
                            detailFeedParam.setFromAwemeType(aweme2.getAwemeType());
                            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(ownerActivity);
                            detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                            detailFeedRouterBuildRoute.dataExtension(FixedFeedDataExtension.class, CollectionsKt__CollectionsJVMKt.listOf(aweme));
                            detailFeedRouterBuildRoute.open();
                        }
                    });
                    callback.onRawSuccess(null);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.ph.f.xb.sli15", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "failed to decode data", null, 4, null);
                    Lazy lazy4 = PhotosALog.LIZ;
                    ALog.LogInstance logInstance = (ALog.LogInstance) PhotosALog.LIZ.getValue();
                    if (logInstance == null) {
                        return;
                    }
                    logInstance.LIZIZ(5, "SlidesDetailActivityMethodIDL", e2);
                }
            }
        };
    }
}

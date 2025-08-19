package com.ss.android.ugc.aweme.feed.ecom.store;

import X.C05I2;
import X.C1025120cfr;
import X.C1982507iu;
import X.C19QG;
import X.C21620319cc;
import X.C225000n7;
import X.C405390FoE;
import X.C775290UMq;
import X.C815200Vrf;
import X.C929980aCP;
import X.C930030aCU;
import X.C946630adG;
import X.C946660adJ;
import X.C951690alQ;
import X.C953440aoF;
import X.InterfaceC818090VwK;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.android.shopping.api.address.IResultCallback;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.aweme.CommerceLabelStruct;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS148S1200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class EcomStorePresenter extends FeedKtAsyncPresenter {
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(769));
    public final C815200Vrf r = new C815200Vrf(this);
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public volatile long f9876t;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        this.f9876t = 0L;
    }

    public final boolean LJJJJZ() {
        return ((Boolean) this.q.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        String aid;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (aid = awemeLJJIJLIJ.getAid()) != null) {
            C929980aCP.LIZ.remove(aid);
        }
    }

    public final JSONObject LJJJJLL() throws JSONException {
        String aid;
        String requestId;
        String string;
        String string2;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long creativeId;
        JSONObject jSONObject = new JSONObject();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String authorUid = null;
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("group_id", aid);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            requestId = awemeLJJIJLIJ2.getRequestId();
        } else {
            requestId = null;
        }
        jSONObject.put("request_id", requestId);
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null) {
            authorUid = awemeLJJIJLIJ3.getAuthorUid();
        }
        jSONObject.put("author_id", authorUid);
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ4)) == null || (creativeId = awemeRawAdLIZIZ2.getCreativeId()) == null || (string = creativeId.toString()) == null) {
            string = "";
        }
        jSONObject.put("cid", string);
        Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
        if (awemeLJJIJLIJ5 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ5)) == null || (string2 = Integer.valueOf(awemeRawAdLIZIZ.getAdType()).toString()) == null) {
            string2 = "0";
        }
        jSONObject.put("ad_type", string2);
        jSONObject.put("store_type", "shop");
        return jSONObject;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        String nickname;
        CommerceLabelStruct ecomBelowStoreLabel;
        String strOptString;
        String strOptString2;
        String aid;
        String authorUid;
        String requestId;
        String string;
        String string2;
        String extra;
        Integer numValueOf;
        String requestId2;
        String aid2;
        String authorUid2;
        String strOptString3;
        String strOptString4;
        String string3;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long creativeId;
        String string4;
        AnchorInfo anchorInfo;
        String string5;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        Long creativeId2;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("asyncPageSelected, nickName: ");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(", thread: ");
        sb.append(ThreadMethodProxy.currentThread());
        ALog.d("EcomStorePresenter", StringBuilderCache.release(sb));
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            ecomBelowStoreLabel = awemeLJJIJLIJ2.getEcomBelowStoreLabel();
        } else {
            ecomBelowStoreLabel = null;
        }
        if (getQuery().LJIIZILJ() && ecomBelowStoreLabel != null) {
            JSONObject jSONObjectLIZ = C405390FoE.LIZ(ecomBelowStoreLabel);
            String str = "";
            if (jSONObjectLIZ == null) {
                strOptString = "";
                strOptString2 = "";
            } else {
                strOptString2 = jSONObjectLIZ.optString("shop_id", "");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                strOptString = jSONObjectLIZ.optString("entrance_location", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            }
            ALog.i("EcomStorePresenter", "mobShow, shopId: " + strOptString2 + ", entranceLocation: " + strOptString);
            Pair[] pairArr = new Pair[12];
            pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
            pairArr[1] = TuplesKt.to("store_type", "shop");
            pairArr[2] = TuplesKt.to("shop_id", strOptString2);
            pairArr[3] = TuplesKt.to("entrance_location", strOptString);
            String str2 = this.h;
            if (str2 == null) {
                str2 = "";
            }
            pairArr[4] = TuplesKt.to("store_source_page", str2);
            pairArr[5] = TuplesKt.to("store_group_type", UGCMonitor.TYPE_VIDEO);
            Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null) {
                aid = awemeLJJIJLIJ3.getAid();
            } else {
                aid = null;
            }
            pairArr[6] = TuplesKt.to("pre_group_id", aid);
            Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
            if (awemeLJJIJLIJ4 != null) {
                authorUid = awemeLJJIJLIJ4.getAuthorUid();
            } else {
                authorUid = null;
            }
            pairArr[7] = TuplesKt.to("pre_group_user_id", authorUid);
            Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
            if (awemeLJJIJLIJ5 != null) {
                requestId = awemeLJJIJLIJ5.getRequestId();
            } else {
                requestId = null;
            }
            pairArr[8] = TuplesKt.to("request_id", requestId);
            Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
            if (awemeLJJIJLIJ6 == null || (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ6)) == null || (creativeId2 = awemeRawAdLIZIZ4.getCreativeId()) == null || (string = creativeId2.toString()) == null) {
                string = "";
            }
            pairArr[9] = TuplesKt.to("cid", string);
            Aweme awemeLJJIJLIJ7 = LJJIJLIJ();
            if (awemeLJJIJLIJ7 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ7)) == null || (string2 = Integer.valueOf(awemeRawAdLIZIZ3.getAdType()).toString()) == null) {
                string2 = "0";
            }
            pairArr[10] = TuplesKt.to("ad_type", string2);
            pairArr[11] = TuplesKt.to("video_guide_store", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJJJJLL()));
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            Map mapLJJJLIIL = LJJJLIIL(ecomBelowStoreLabel);
            if (mapLJJJLIIL != null) {
                mapMutableMapOf.putAll(mapLJJJLIIL);
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(LJJIZ().fragment);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            for (Map.Entry<String, Object> entry : btmSDK.createReportParams("c70244.d90640", pageFinderVia).entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    string5 = value.toString();
                } else {
                    string5 = null;
                }
                mapMutableMapOf.put(key, string5);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_store_entrance", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.feed.ecom.store.EcomStorePresenter", "com.ss.android.ugc.aweme.feed.ecom.store.EcomStorePresenter", "mobShow", "()V", "0");
            Aweme awemeLJJIJLIJ8 = LJJIJLIJ();
            if (awemeLJJIJLIJ8 != null && (anchorInfo = awemeLJJIJLIJ8.getAnchorInfo()) != null) {
                extra = anchorInfo.getExtra();
            } else {
                extra = null;
            }
            JSONObject jSONObjectLJJJLL = LJJJLL(extra);
            Pair[] pairArr2 = new Pair[12];
            pairArr2[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
            String str3 = this.h;
            if (str3 == null) {
                str3 = "";
            }
            pairArr2[1] = TuplesKt.to("enter_from", str3);
            pairArr2[2] = TuplesKt.to("shop_id", strOptString2);
            Aweme awemeLJJIJLIJ9 = LJJIJLIJ();
            if (awemeLJJIJLIJ9 != null) {
                numValueOf = Integer.valueOf(awemeLJJIJLIJ9.getFollowStatus());
            } else {
                numValueOf = null;
            }
            pairArr2[3] = TuplesKt.to("follow_status", String.valueOf(numValueOf));
            Aweme awemeLJJIJLIJ10 = LJJIJLIJ();
            if (awemeLJJIJLIJ10 != null) {
                requestId2 = awemeLJJIJLIJ10.getRequestId();
            } else {
                requestId2 = null;
            }
            pairArr2[4] = TuplesKt.to("request_id", requestId2);
            pairArr2[5] = TuplesKt.to("video_toshop_type", "down");
            Aweme awemeLJJIJLIJ11 = LJJIJLIJ();
            if (awemeLJJIJLIJ11 != null) {
                aid2 = awemeLJJIJLIJ11.getAid();
            } else {
                aid2 = null;
            }
            pairArr2[6] = TuplesKt.to("group_id", aid2);
            Aweme awemeLJJIJLIJ12 = LJJIJLIJ();
            if (awemeLJJIJLIJ12 != null) {
                authorUid2 = awemeLJJIJLIJ12.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            pairArr2[7] = TuplesKt.to("author_id", authorUid2);
            if (jSONObjectLJJJLL == null || (strOptString3 = jSONObjectLJJJLL.optString("promotion_id")) == null) {
                strOptString3 = "";
            }
            pairArr2[8] = TuplesKt.to("commodity_id", strOptString3);
            if (jSONObjectLJJJLL == null || (strOptString4 = jSONObjectLJJJLL.optString("promotion_source")) == null) {
                strOptString4 = "";
            }
            pairArr2[9] = TuplesKt.to("commodity_type", strOptString4);
            Aweme awemeLJJIJLIJ13 = LJJIJLIJ();
            if (awemeLJJIJLIJ13 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ13)) != null && (creativeId = awemeRawAdLIZIZ2.getCreativeId()) != null && (string4 = creativeId.toString()) != null) {
                str = string4;
            }
            pairArr2[10] = TuplesKt.to("cid", str);
            Aweme awemeLJJIJLIJ14 = LJJIJLIJ();
            if (awemeLJJIJLIJ14 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ14)) == null || (string3 = Integer.valueOf(awemeRawAdLIZIZ.getAdType()).toString()) == null) {
                string3 = "0";
            }
            pairArr2[11] = TuplesKt.to("ad_type", string3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("product_entrance_show_toshop", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr2), "com.ss.android.ugc.aweme.feed.ecom.store.EcomStorePresenter", "com.ss.android.ugc.aweme.feed.ecom.store.EcomStorePresenter", "mobShow", "()V", "0");
        }
    }

    public static Map LJJJLIIL(CommerceLabelStruct commerceLabelStruct) {
        String str;
        Object objCreateFailure;
        Object obj = null;
        if (commerceLabelStruct == null || (str = commerceLabelStruct.extra) == null) {
            return null;
        }
        try {
            objCreateFailure = (Map) GsonUtil.fromJson(str, new TypeToken<Map<String, ? extends String>>() { // from class: X.088R
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.eco.sto.eco13", "gexma", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Map) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJJJLL(java.lang.String r6) {
        /*
            r5 = this;
            r1 = 0
            if (r6 == 0) goto Lb
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Exception -> L21
            if (r0 != 0) goto Lb
            r0 = 0
            goto Lc
        Lb:
            r0 = 1
        Lc:
            if (r0 == 0) goto L14
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L21
            r0.<init>()     // Catch: java.lang.Exception -> L21
            goto L1d
        L14:
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: java.lang.Exception -> L21
            r0.<init>(r6)     // Catch: java.lang.Exception -> L21
            org.json.JSONObject r0 = r0.optJSONObject(r1)     // Catch: java.lang.Exception -> L21
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L21
            return r0
        L21:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.eco.sto.eco13"
            java.lang.String r0 = "gjsonobj1fjsonar"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ecom.store.EcomStorePresenter.LJJJLL(java.lang.String):org.json.JSONObject");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        VideoItemParams videoItemParams;
        Fragment fragment;
        Lifecycle lifecycle;
        String aid;
        View view;
        C1025120cfr c1025120cfr;
        FeedItemFragmentVM feedItemFragmentVM;
        if (this.f != null) {
            VideoItemParams videoItemParamsLJJIZ = LJJIZ();
            Aweme aweme = LJJIZ().getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            InterfaceC818090VwK interfaceC818090VwK = this.f;
            if (interfaceC818090VwK != null) {
                view = interfaceC818090VwK.getView();
            } else {
                view = null;
            }
            C946660adJ c946660adJ = new C946660adJ(aid, new C953440aoF("store", view, new C19QG() { // from class: X.0V25
                public final C0V27 a = C0V27.LIZIZ;
                public final QAvoidModuleType b = QAvoidModuleType.Component;

                @Override // X.C19QG
                public final AbstractC795450V2e LIZJ() {
                    return this.a;
                }

                @Override // X.C19QG
                public final QAvoidModuleType LJI() {
                    return this.b;
                }

                @Override // X.C19QG
                public final void LJIILJJIL(VideoItemParams videoItemParams2) {
                    C1318760kJT c1318760kJT;
                    if ((videoItemParams2 instanceof VideoItemParams) && videoItemParams2 != null && (c1318760kJT = videoItemParams2.mDataCenter) != null) {
                        C0V26.LIZ(c1318760kJT, 8);
                    }
                }
            }));
            if (videoItemParamsLJJIZ != null) {
                c1025120cfr = videoItemParamsLJJIZ.feedItemFragment;
            } else {
                c1025120cfr = null;
            }
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c1025120cfr, null, true);
            if (viewModelProviderLIZ != null && (feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class)) != null) {
                feedItemFragmentVM.B6.setValue(c946660adJ);
            }
        }
        if (!this.s) {
            if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (fragment = videoItemParams.fragment) != null && (lifecycle = fragment.getLifecycle()) != null) {
                lifecycle.addObserver(this.r);
            }
            this.s = true;
        }
    }

    public final void LJJJJLI(TextView textView) {
        float f;
        Integer num;
        if (LJJJJZ() && textView != null) {
            FeedFontMode feedFontModeLIZIZ = C21620319cc.LIZIZ.LIZIZ();
            int[] iArr = C775290UMq.LIZ;
            int i = iArr[feedFontModeLIZIZ.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f = 16.0f;
            } else {
                f = 14.0f;
            }
            int i2 = iArr[feedFontModeLIZIZ.ordinal()];
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3) {
                    num = 20;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                num = null;
            }
            C05I2.LIZ(textView, f);
            if (num != null) {
                num.intValue();
                TextViewCompat.setLineHeight(textView, DimensUtilKt.getDp(num));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) throws JSONException {
        VideoItemParams videoItemParams;
        Aweme aweme;
        CommerceLabelStruct ecomBelowStoreLabel;
        String aid;
        JSONObject jSONObjectLIZ;
        final String strOptString;
        Aweme aweme2;
        final String aid2;
        C1982507iu c1982507iu;
        String strLIZ;
        C946630adG c946630adG;
        final String strLJ;
        boolean z;
        boolean z2;
        T t2;
        VideoItemParams videoItemParams2;
        VideoItemParams videoItemParams3;
        Aweme aweme3;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean z3 = qModel instanceof VideoItemParams;
        if (z3 && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (ecomBelowStoreLabel = aweme.getEcomBelowStoreLabel()) != null) {
            if (z3 && (videoItemParams3 = (VideoItemParams) qModel) != null && (aweme3 = videoItemParams3.getAweme()) != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            getQuery().LJJ(new ALambdaS148S1200000_19(this, ecomBelowStoreLabel, aid, 6));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAsyncBind commercelabelStruct = ");
            sb.append(ecomBelowStoreLabel);
            sb.append(", settings = ");
            boolean z4 = C225000n7.LIZ;
            sb.append(z4);
            ALog.i("InstantStoreSchemaCache", StringBuilderCache.release(sb));
            if (z4 && (jSONObjectLIZ = C405390FoE.LIZ(ecomBelowStoreLabel)) != null && jSONObjectLIZ.optInt("biz_type", -1) == 1) {
                JSONObject jSONObjectLIZ2 = C405390FoE.LIZ(ecomBelowStoreLabel);
                if (jSONObjectLIZ2 != null) {
                    strOptString = jSONObjectLIZ2.optString("shop_id", "");
                } else {
                    strOptString = null;
                }
                if (z3 && (videoItemParams2 = (VideoItemParams) qModel) != null) {
                    aweme2 = videoItemParams2.getAweme();
                } else {
                    aweme2 = null;
                }
                final Fragment fragment = LJJIZ().fragment;
                if (aweme2 != null && (aid2 = aweme2.getAid()) != null) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    final Long l = aweme2.authorUserId;
                    String str = aweme2.extraInfo;
                    if (str != null) {
                        try {
                            c1982507iu = (C1982507iu) GsonProtectorUtils.fromJson(new Gson(), str, new TypeToken<C1982507iu>() { // from class: X.0adH
                            }.getType());
                        } catch (JsonSyntaxException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.eco.sto.ins4.ins10", "ghouarrvii", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                        }
                        if (c1982507iu != null && (strLIZ = c1982507iu.LIZ()) != null) {
                            try {
                                c946630adG = (C946630adG) GsonProtectorUtils.fromJson(new Gson(), strLIZ, new TypeToken<C946630adG>() { // from class: X.0adI
                                }.getType());
                            } catch (JsonSyntaxException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.eco.sto.ins4.ins10", "ghouarrvii", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(e2);
                            }
                        } else {
                            c946630adG = null;
                        }
                    } else {
                        c1982507iu = null;
                        c946630adG = null;
                    }
                    ALog.i("InstantStoreSchemaCache", "updateInstantStore: aweme.extra = " + c1982507iu + ", hourArrivedVideoInfo = " + c946630adG);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("tryUpdateInstantStoreSchema awemeId = ");
                    sb2.append(aid2);
                    sb2.append(" , hourArrivedVideoInfo = ");
                    sb2.append(c946630adG);
                    ALog.i("InstantStoreSchemaCache", StringBuilderCache.release(sb2));
                    if (c946630adG != null) {
                        strLJ = c946630adG.LJ();
                        try {
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.eco.sto.ins4.ins10", "truins9sto1sc", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e3);
                        }
                        if (c946630adG.LIZLLL() != null && c946630adG.LIZIZ() != null && c946630adG.LIZ() != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("id", c946630adG.LIZLLL());
                            Integer numLIZIZ = c946630adG.LIZIZ();
                            Intrinsics.checkNotNull(numLIZIZ);
                            jSONObject.put("address_type", numLIZIZ.intValue());
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("strategy", c946630adG.LIZ());
                            jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
                            t2 = jSONObject;
                        } else {
                            t2 = 0;
                        }
                        objectRef.element = t2;
                    } else {
                        strLJ = null;
                    }
                    ConcurrentHashMap<String, C930030aCU> concurrentHashMap = C929980aCP.LIZ;
                    if (objectRef.element == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (strLJ != null && strLJ.length() != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    concurrentHashMap.put(aid2, new C930030aCU(z, z2, 243));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("tryUpdateInstantStoreSchema shopId = ");
                    sb3.append(strOptString);
                    sb3.append(" , storeId = ");
                    sb3.append(strLJ);
                    sb3.append(" , address = ");
                    sb3.append(objectRef.element);
                    ALog.i("InstantStoreSchemaCache", StringBuilderCache.release(sb3));
                    T t3 = objectRef.element;
                    if (t3 == 0) {
                        C929980aCP.LIZ(strOptString, fragment, l, strLJ, aid2);
                        return;
                    }
                    JSONObject jSONObject3 = (JSONObject) t3;
                    IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
                    if (iAddressService != null) {
                        iAddressService.setAddress(jSONObject3, 1, true, new IResultCallback() { // from class: X.0aCV
                            @Override // com.bytedance.android.shopping.api.address.IResultCallback
                            public final void onSuccess(JSONObject jSONObject4) throws JSONException {
                                ALog.i("InstantStoreSchemaCache", "address from lbs, setAddress success");
                                C930030aCU c930030aCU = C929980aCP.LIZ.get(aid2);
                                if (c930030aCU != null) {
                                    c930030aCU.LJ = 0;
                                }
                                String str2 = strOptString;
                                String str3 = strLJ;
                                String str4 = aid2;
                                C929980aCP.LIZ(str2, fragment, l, str3, str4);
                            }

                            @Override // com.bytedance.android.shopping.api.address.IResultCallback
                            public final void onFailed(int i, String str2) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("address from lbs, setAddress failed, fail msg ");
                                sb4.append(str2);
                                ALog.e("InstantStoreSchemaCache", StringBuilderCache.release(sb4));
                                ConcurrentHashMap<String, C930030aCU> concurrentHashMap2 = C929980aCP.LIZ;
                                C930030aCU c930030aCU = concurrentHashMap2.get(aid2);
                                if (c930030aCU != null) {
                                    c930030aCU.LJ = i;
                                }
                                C930030aCU c930030aCU2 = concurrentHashMap2.get(aid2);
                                if (c930030aCU2 != null) {
                                    c930030aCU2.LJFF = str2;
                                }
                            }
                        }, null);
                    }
                }
            }
        }
    }
}

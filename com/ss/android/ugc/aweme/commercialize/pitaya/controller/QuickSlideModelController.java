package com.ss.android.ugc.aweme.commercialize.pitaya.controller;

import X.C146D;
import X.C191Y;
import X.C192P;
import X.C19B6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.ForceOpenAdQuickSlideModeSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class QuickSlideModelController implements C19B6 {
    public C191Y LIZ;

    @Override // X.C19B6
    public final void clear() {
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r7, X.C192P r8, X.C146D r9) {
        /*
            r6 = this;
            boolean r0 = r8.LIZ
            r4 = 1
            if (r0 != r4) goto Ld9
            if (r9 != 0) goto L8
            return
        L8:
            androidx.fragment.app.Fragment r0 = r9.getFragment()
            if (r0 == 0) goto L14
            X.191Y r0 = X.C1569790qqM.LIZ(r0)
            r6.LIZ = r0
        L14:
            com.bytedance.pitaya.api.bean.PTYTaskData r0 = r8.LIZIZ
            r3 = 0
            if (r0 == 0) goto Ld6
            org.json.JSONObject r2 = r0.getParams()
            if (r2 == 0) goto Ld6
            java.lang.String r1 = "slow_slide"
            r0 = -1
            int r0 = r2.optInt(r1, r0)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L2a:
            X.191Y r0 = r6.LIZ
            if (r0 == 0) goto L35
            X.0tYA<X.192P> r0 = r0.a
            if (r0 == 0) goto L35
            r0.postValue(r8)
        L35:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.commercialize.pitaya.ab.QuickSlideComponentShowExp.LIZIZ
            java.lang.Object r2 = r0.getValue()
            X.19B0 r2 = (X.C19B0) r2
            boolean r0 = r2.isEnable()
            if (r0 == 0) goto L81
            java.lang.Boolean r1 = r2.LIZLLL()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L75
            java.util.List r1 = r2.LJ()
            if (r1 == 0) goto L81
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.feed.model.AwemeAdData r0 = r0.adData
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.commercialize.model.RawAdDataAdInfo r0 = r0.getRawAdInfo()
            if (r0 == 0) goto L6f
            java.lang.Integer r0 = r0.getExternalAction()
            if (r0 == 0) goto L6f
            java.lang.String r3 = r0.toString()
        L6f:
            boolean r0 = r1.contains(r3)
            if (r0 != r4) goto L81
        L75:
            r1 = 0
            kotlin.jvm.internal.ALambdaS318S0300000_44 r3 = new kotlin.jvm.internal.ALambdaS318S0300000_44
            r0 = 11
            r3.<init>(r6, r7, r8, r0)
            com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt.runOnUiThread(r6, r1, r3)
        L81:
            X.19B2 r0 = com.ss.android.ugc.aweme.commercialize.pitaya.ab.AdQuickSlideAbForAnim.LIZ()
            boolean r0 = r0.isEnable()
            if (r0 == 0) goto La2
            if (r5 == 0) goto Ld3
            int r0 = r5.intValue()
            if (r0 != 0) goto Lc4
            X.19B2 r0 = com.ss.android.ugc.aweme.commercialize.pitaya.ab.AdQuickSlideAbForAnim.LIZ()
            float r1 = r0.LIZJ()
        L9b:
            com.ss.android.ugc.aweme.commercialize.service.IFeedAdSlideService r0 = com.ss.android.ugc.aweme.commercialize.service.FeedAdSlideServiceImpl.LIZLLL()
            r0.LIZIZ(r1)
        La2:
            X.19B5 r0 = new X.19B5
            r0.<init>(r7)
            X.19B1 r0 = r0.LIZ
            boolean r0 = r0.isEnable()
            if (r0 == 0) goto Lc3
            if (r5 == 0) goto Lc3
            int r0 = r5.intValue()
            if (r0 != 0) goto Lc3
            r1 = 0
            kotlin.jvm.internal.ALambdaS318S0300000_44 r3 = new kotlin.jvm.internal.ALambdaS318S0300000_44
            r0 = 12
            r3.<init>(r6, r7, r8, r0)
            com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt.runOnUiThread(r6, r1, r3)
        Lc3:
            return
        Lc4:
            int r0 = r5.intValue()
            if (r0 != r4) goto Ld3
            X.19B2 r0 = com.ss.android.ugc.aweme.commercialize.pitaya.ab.AdQuickSlideAbForAnim.LIZ()
            float r1 = r0.LIZLLL()
            goto L9b
        Ld3:
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L9b
        Ld6:
            r5 = r3
            goto L2a
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.pitaya.controller.QuickSlideModelController.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, X.192P, X.146D):void");
    }

    @Override // X.C19B6
    public final void LIZ(final C146D provider, final Aweme aweme, String modelName, final Function1 result) throws JSONException {
        long jLongValue;
        int adSourceType;
        String type;
        Long creativeId;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(result, "result");
        int videoLength = 0;
        if (((Boolean) ForceOpenAdQuickSlideModeSettings.LIZ.getValue()).booleanValue()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("slow_slide", 0);
            C192P c192p = new C192P(true, new PTYTaskData(jSONObject));
            result.invoke(c192p);
            LIZIZ(aweme, c192p, provider);
            return;
        }
        IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("item_id", aweme.getAid());
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                jLongValue = creativeId.longValue();
            } else {
                jLongValue = 0;
            }
            jSONObject2.put("creative_id", jLongValue);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                adSourceType = awemeRawAdLIZIZ2.getAdSourceType();
            } else {
                adSourceType = 0;
            }
            jSONObject2.put("source_type", adSourceType);
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            String str = "";
            if (awemeRawAdLIZIZ3 == null || (type = awemeRawAdLIZIZ3.getType()) == null) {
                type = "";
            }
            jSONObject2.put("type", type);
            String str2 = aweme.extraInfo;
            if (str2 != null) {
                str = str2;
            }
            jSONObject2.put("extra_info", str);
            Video video = aweme.getVideo();
            if (video != null) {
                videoLength = video.getVideoLength();
            }
            jSONObject2.put("videoLength", videoLength);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.pit.con2.QuickSlideModelController", "startPredict", "org/json/JSONException", ProfileManager.VERSION);
        }
        core.runTask(modelName, new PTYTaskData(jSONObject2), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.controller.QuickSlideModelController$startPredict$2
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                String summary;
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("success = ");
                sb.append(z);
                sb.append(", error = ");
                String domain = null;
                if (pTYError != null) {
                    summary = pTYError.getSummary();
                } else {
                    summary = null;
                }
                sb.append(summary);
                sb.append(", code = ");
                if (pTYError != null) {
                    numValueOf = Integer.valueOf(pTYError.getCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", domain = ");
                if (pTYError != null) {
                    domain = pTYError.getDomain();
                }
                sb.append(domain);
                StringBuilderCache.release(sb);
                C192P c192p2 = new C192P(z, pTYTaskData);
                result.invoke(c192p2);
                this.LIZIZ(aweme, c192p2, provider);
            }
        });
    }
}

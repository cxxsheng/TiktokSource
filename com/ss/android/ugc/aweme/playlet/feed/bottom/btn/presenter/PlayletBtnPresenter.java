package com.ss.android.ugc.aweme.playlet.feed.bottom.btn.presenter;

import X.C1025120cfr;
import X.C1679960ti3;
import X.C1695010u6K;
import X.C1697090u9g;
import X.C1697370uA8;
import X.C1697580uAT;
import X.C1697600uAV;
import X.C1697640uAZ;
import X.C21620319cc;
import Y.AObjectS87S0200000_33;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.PlayletFeedInsertAdExp;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnIconPosition;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.large_font.exp.FeedMainModuleLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.playlet.feed.bottom.PlayletBarNewStyleExp;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveAb;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.SeriesStatusStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class PlayletBtnPresenter extends FeedKtAsyncPresenter implements IFeedBottomBtnPresenter {
    public C1697600uAV A;
    public final IFeedBottomBtnAbility q;
    public AObjectS87S0200000_33 r;
    public C1695010u6K s;

    /* renamed from: t, reason: collision with root package name */
    public C1697370uA8 f11630t;
    public C1697580uAT u;
    public boolean w;
    public boolean x;
    public CommonBtnInfoStruct z;
    public int v = UserPublishActiveness.INVALID_VALUE;
    public final String y = "playlet_btn";
    public int B = -1;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        ThreadExtensionKt.postOnUiThread(new ALambdaS864S0100000_33(this, 942));
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() {
        String eventType;
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        if (videoItemParamsLJJIZ != null) {
            eventType = videoItemParamsLJJIZ.getEventType();
        } else {
            eventType = null;
        }
        return C1697090u9g.LJII(eventType, "feed_button", new HashMap(), LJJIJLIJ(), null, Boolean.FALSE);
    }

    public final boolean LJJLIIIJ() {
        Aweme aweme;
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        if (videoItemParamsLJJIZ != null && (aweme = videoItemParamsLJJIZ.getAweme()) != null) {
            if ((((Boolean) PlayletBarNewStyleExp.LIZJ.getValue()).booleanValue() && !LJJJLL(aweme) && C1697640uAZ.LIZIZ(aweme) && !PlayletIncentiveAb.LIZ()) || aweme.isSeriesContinueAdAweme()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    public PlayletBtnPresenter(IFeedBottomBtnAbility iFeedBottomBtnAbility) {
        this.q = iFeedBottomBtnAbility;
        C21620319cc.LIZIZ.dataService().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        C1025120cfr c1025120cfr;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        if (videoItemParamsLJJIZ != null && (c1025120cfr = videoItemParamsLJJIZ.feedItemFragment) != null) {
            getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
        }
    }

    public static void LJJJJLL(TextView textView) {
        if (C21620319cc.LIZIZ.LIZJ().LIZIZ() != null) {
            textView.setTextSize(1, r0.LIZ);
        } else {
            if (!FeedMainModuleLargeFontAdaption.LIZ()) {
                return;
            }
            textView.setTextSize(r1.dataService().LIZIZ().LIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0019 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0023 A[PHI: r3
      0x0023: PHI (r3v2 long) = (r3v1 long), (r3v4 long) binds: [B:17:0x0020, B:10:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJLL(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            r6 = this;
            com.ss.ugc.aweme.SeriesPlayDetailInfo r0 = r7.seriesPlayInfo
            r5 = 1
            if (r0 != 0) goto L26
            com.ss.ugc.aweme.SeriesStructV2 r1 = r7.seriesInfo
            if (r1 == 0) goto L1a
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r1.stats
            if (r0 == 0) goto L1b
            long r3 = r0.currentEpisode
        Lf:
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r1.stats
            if (r0 == 0) goto L23
            long r1 = r0.updatedToEpisode
        L15:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L1a
            r5 = 0
        L1a:
            return r5
        L1b:
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r1 == 0) goto L23
            goto Lf
        L23:
            r1 = -9223372036854775808
            goto L15
        L26:
            r3 = 0
            com.ss.ugc.aweme.SeriesOutflowContinuePlayInfo r0 = r0.outflowContinuePlayInfo
            if (r0 == 0) goto L33
            long r1 = r0.nextItemEpisode
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L33
            r5 = 0
        L33:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.btn.presenter.PlayletBtnPresenter.LJJJLL(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public final void LJJLI(CommonBtnInfoStruct commonBtnInfoStruct) {
        JSONObject jSONObjectLJJJJZ;
        String eventType;
        if (this.x) {
            return;
        }
        this.x = true;
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        Aweme aweme = null;
        if (videoItemParamsLJJIZ != null) {
            jSONObjectLJJJJZ = LJJJJZ(videoItemParamsLJJIZ, commonBtnInfoStruct, null);
        } else {
            jSONObjectLJJJJZ = null;
        }
        VideoItemParams videoItemParamsLJJIZ2 = LJJIZ();
        if (videoItemParamsLJJIZ2 == null || (eventType = videoItemParamsLJJIZ2.getEventType()) == null) {
            eventType = "";
        }
        VideoItemParams videoItemParamsLJJIZ3 = LJJIZ();
        if (videoItemParamsLJJIZ3 != null) {
            aweme = videoItemParamsLJJIZ3.getAweme();
        }
        C1697090u9g.LJIILLIIL(eventType, "playlet_toast_show", jSONObjectLJJJJZ, true, aweme);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJLIIIJJI(android.view.ViewGroup r7) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.LJJIZ()
            r5 = 1
            r3 = 0
            if (r0 == 0) goto L15
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L15
            boolean r0 = r0.isSeriesContinueAdAweme()
            if (r0 != r5) goto L15
            return r3
        L15:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.LJJIZ()
            r1 = 0
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            if (r0 == 0) goto L68
            java.lang.String r2 = r0.getPreviousPage()
        L26:
            java.lang.String r0 = "incentive_task_page"
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 != 0) goto L39
            X.0fWA r0 = X.C1134430fWA.LIZ
            r0.getClass()
            boolean r0 = X.C1134430fWA.LJFF()
            if (r0 == 0) goto L4d
        L39:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.LJJIZ()
            if (r0 == 0) goto L4d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L4d
            com.ss.ugc.aweme.SeriesUgTaskStruct r0 = r0.seriesUgTask
            if (r0 == 0) goto L4d
            java.lang.String r0 = r0.guideText
            if (r0 != 0) goto L4f
        L4d:
            java.lang.String r0 = ""
        L4f:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Ldc
            r0 = 2131394951(0x7f0a8187, float:1.84106E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r0 = 2131394950(0x7f0a8186, float:1.8410599E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            com.bytedance.lighten.loader.SmartImageView r2 = (com.bytedance.lighten.loader.SmartImageView) r2
            goto L6a
        L68:
            r2 = r1
            goto L26
        L6a:
            X.0uAV r0 = r6.A     // Catch: java.lang.Throwable -> Lc8
            if (r0 == 0) goto Lc2
            java.lang.String r0 = r0.LJI()     // Catch: java.lang.Throwable -> Lc8
            if (r0 == 0) goto Lc2
            int r0 = r0.length()     // Catch: java.lang.Throwable -> Lc8
            if (r0 == 0) goto Lc2
            X.0uAV r0 = r6.A     // Catch: java.lang.Throwable -> Lc8
            if (r0 == 0) goto La1
            java.lang.String r0 = r0.LJI()     // Catch: java.lang.Throwable -> Lc8
        L82:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Throwable -> Lc8
            if (r3 == 0) goto L96
            r3.setTextColor(r0)     // Catch: java.lang.Throwable -> Lc8
            X.0uAV r0 = r6.A     // Catch: java.lang.Throwable -> Lc8
            if (r0 == 0) goto L9f
            java.lang.String r0 = r0.LJII()     // Catch: java.lang.Throwable -> Lc8
        L93:
            r3.setText(r0)     // Catch: java.lang.Throwable -> Lc8
        L96:
            X.0uAV r0 = r6.A     // Catch: java.lang.Throwable -> Lc8
            if (r0 == 0) goto Lc1
            java.lang.String r0 = r0.LJI()     // Catch: java.lang.Throwable -> Lc8
            goto La3
        L9f:
            r0 = r1
            goto L93
        La1:
            r0 = r1
            goto L82
        La3:
            if (r0 == 0) goto Lc1
            int r0 = r0.length()     // Catch: java.lang.Throwable -> Lc8
            if (r0 == 0) goto Lc1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Throwable -> Lc8
            X.0uAV r0 = r6.A     // Catch: java.lang.Throwable -> Lc8
            if (r0 == 0) goto Lb6
            java.lang.String r1 = r0.LIZLLL()     // Catch: java.lang.Throwable -> Lc8
        Lb6:
            r0 = 228(0xe4, float:3.2E-43)
            kotlin.jvm.internal.AFLambdaS391S0000000_33 r0 = kotlin.jvm.internal.AFLambdaS391S0000000_33.get$arr$(r0)     // Catch: java.lang.Throwable -> Lc8
            kotlin.jvm.internal.AFLambdaS391S0000000_33 r0 = (kotlin.jvm.internal.AFLambdaS391S0000000_33) r0     // Catch: java.lang.Throwable -> Lc8
            LJJLIIIIJ(r2, r1, r0)     // Catch: java.lang.Throwable -> Lc8
        Lc1:
            return r5
        Lc2:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lc8
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lc8
            return r5
        Lc8:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pla2.f.bot.btn.pre.PlayletBtnPresenter"
            java.lang.String r2 = "showCoinGrowthText"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return r5
        Ldc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.btn.presenter.PlayletBtnPresenter.LJJLIIIJJI(android.view.ViewGroup):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0345  */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJL(com.ss.android.ugc.aweme.kiwi.model.QModel r17) {
        /*
            Method dump skipped, instructions count: 917
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.btn.presenter.PlayletBtnPresenter.LJJJJJL(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public static void LJJJJLI(SmartImageView smartImageView, BtnIconPosition btnIconPosition) {
        int i;
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        C1679960ti3 c1679960ti3LIZIZ = c21620319cc.LIZJ().LIZIZ();
        if (c1679960ti3LIZIZ != null) {
            if (btnIconPosition == BtnIconPosition.LEFT) {
                i = c1679960ti3LIZIZ.LIZIZ;
            } else {
                i = c1679960ti3LIZIZ.LIZJ;
            }
            float f = i;
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            return;
        }
        if (!FeedMainModuleLargeFontAdaption.LIZ()) {
            return;
        }
        float f2 = c21620319cc.dataService().LIZIZ().LJ;
        layoutParams.width = (int) (layoutParams.width * f2);
        layoutParams.height = (int) (layoutParams.height * f2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJJJLIIL(android.content.Context r20, com.ss.android.ugc.aweme.feed.model.Aweme r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.btn.presenter.PlayletBtnPresenter.LJJJLIIL(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme):org.json.JSONObject");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(41:122|34|(1:36)(1:108)|37|(1:40)|41|(1:43)(1:107)|44|(2:48|(1:50)(1:106))|51|(2:55|(1:57)(1:105))|58|(1:62)|63|(2:67|(1:104)(1:71))|72|(1:74)(1:103)|75|(1:77)|78|(1:84)|85|(1:91)|92|(1:96)|97|(3:99|(2:102|100)|211)|123|(1:127)|128|(2:130|(15:138|209|139|142|(1:144)|145|(3:(1:208)(1:152)|153|(8:155|(1:161)|162|(1:168)|169|(1:171)(1:207)|172|(4:174|(1:178)|179|(1:183))))|184|(1:188)|189|(1:191)(1:206)|192|(4:194|(1:196)(1:205)|197|(1:199))|200|(1:202)))(1:137)|134|(1:136)(0)|209|139|142|(0)|145|(2:147|(4:150|208|153|(0))(0))|184|(8:186|188|189|(0)(0)|192|(0)|200|(0))(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0252, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0253, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, "c.s.a.u.aw.pla2.f.bot.btn.pre.PlayletBtnPresenter", "gadp", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0088 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJZ(android.view.View r21, boolean r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.btn.presenter.PlayletBtnPresenter.LJJJZ(android.view.View, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018 A[PHI: r3
      0x0018: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:7:0x000e, B:5:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJL(com.ss.android.ugc.aweme.feed.model.VideoItemParams r6, com.ss.ugc.aweme.CommonBtnInfoStruct r7, java.lang.String r8) {
        /*
            r5 = this;
            org.json.JSONObject r4 = r5.LJJJJZ(r6, r7, r8)
            if (r6 == 0) goto Lc
            java.lang.String r3 = r6.getEventType()
            if (r3 != 0) goto L18
        Lc:
            java.lang.String r3 = ""
            if (r6 != 0) goto L18
            r2 = 0
        L11:
            java.lang.String r1 = "click_playlet_entrance"
            r0 = 1
            X.C1697090u9g.LJIILLIIL(r3, r1, r4, r0, r2)
            return
        L18:
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r6.getAweme()
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.btn.presenter.PlayletBtnPresenter.LJJL(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.ugc.aweme.CommonBtnInfoStruct, java.lang.String):void");
    }

    public static void LJJLIIIIJ(final SmartImageView smartImageView, String str, final Function1 function1) {
        if (str != null && str.length() > 0) {
            smartImageView.setVisibility(0);
            if (str != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.05NA
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onRelease(Uri uri) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onStart(Uri uri, View view) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                        function1.invoke(smartImageView);
                    }
                });
                return;
            }
            return;
        }
        function1.invoke(smartImageView);
    }

    /* JADX WARN: Removed duplicated region for block: B:303:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0436  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJJJJZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r19, com.ss.ugc.aweme.CommonBtnInfoStruct r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 1082
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.btn.presenter.PlayletBtnPresenter.LJJJJZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.ugc.aweme.CommonBtnInfoStruct, java.lang.String):org.json.JSONObject");
    }

    public final void LJJLIIIJJIZ(ViewGroup viewGroup, CommonBtnInfoStruct commonBtnInfoStruct, C1697600uAV c1697600uAV, int i) {
        Aweme aweme;
        SeriesStructV2 seriesStructV2;
        SeriesStatusStruct seriesStatusStruct;
        String strLJ;
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        String str = null;
        if (videoItemParamsLJJIZ != null) {
            aweme = videoItemParamsLJJIZ.getAweme();
        } else {
            aweme = null;
        }
        if (c1697600uAV != null && (strLJ = c1697600uAV.LJ()) != null) {
            str = strLJ;
        } else if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && (seriesStatusStruct = seriesStructV2.status) != null) {
            str = seriesStatusStruct.statusDesc;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tpe);
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (PlayletFeedInsertAdExp.LIZ()) {
            if (!LJJLIIIJJI(viewGroup) && textView != null) {
                textView.setText(String.valueOf(str));
            }
            LJJLIIIJILLIZJL(viewGroup, commonBtnInfoStruct, c1697600uAV, i, aweme);
            return;
        }
        if (i > 0) {
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append("s后下一集");
                textView.setText(StringBuilderCache.release(sb));
                textView.setTextColor(this.B);
            }
            LJJLI(commonBtnInfoStruct);
            return;
        }
        if (LJJLIIIJJI(viewGroup) || textView == null) {
            return;
        }
        textView.setText(String.valueOf(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJILLIZJL(android.view.ViewGroup r8, com.ss.ugc.aweme.CommonBtnInfoStruct r9, X.C1697600uAV r10, int r11, com.ss.android.ugc.aweme.feed.model.Aweme r12) {
        /*
            r7 = this;
            if (r8 == 0) goto Lc7
            r0 = 2131394951(0x7f0a8187, float:1.84106E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r8, r0)
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto Lc7
            r0 = 2131394922(0x7f0a816a, float:1.8410542E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r8, r0)
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 != 0) goto L19
            return
        L19:
            r0 = 2131394865(0x7f0a8131, float:1.8410426E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r8, r0)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            if (r3 != 0) goto L25
            return
        L25:
            r2 = 0
            if (r11 <= 0) goto L90
            if (r12 == 0) goto L51
            boolean r1 = r12.isSeriesContinueAdAweme()
            r0 = 1
            if (r1 != r0) goto L51
        L31:
            r6 = 8
            if (r0 == 0) goto L53
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "广告倒计时"
            r1.append(r0)
            r1.append(r11)
            r0 = 115(0x73, float:1.61E-43)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.setText(r0)
            r3.setVisibility(r6)
            return
        L51:
            r0 = 0
            goto L31
        L53:
            X.0u6K r0 = r7.s
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM r0 = r0.a
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.K
            if (r0 == 0) goto L76
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r11)
            java.lang.String r0 = "s后播放广告"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.setText(r0)
            r3.setVisibility(r6)
            return
        L76:
            r7.LJJLI(r9)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r11)
            java.lang.String r0 = "s后下一集"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.setText(r0)
            r3.setVisibility(r2)
            return
        L90:
            boolean r0 = r7.LJJLIIIJJI(r8)
            java.lang.String r1 = ""
            if (r0 != 0) goto La3
            if (r10 == 0) goto Lc5
            java.lang.String r0 = r10.LJ()
            if (r0 == 0) goto Lc5
        La0:
            r5.setText(r0)
        La3:
            if (r9 == 0) goto Lbe
            com.ss.ugc.aweme.CommonBtnBasicInfoStruct r0 = r9.basicInfo
            if (r0 == 0) goto Lbe
            java.util.List<com.ss.ugc.aweme.BtnUnit> r0 = r0.buttons
            if (r0 == 0) goto Lbe
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.ugc.aweme.BtnUnit r0 = (com.ss.ugc.aweme.BtnUnit) r0
            if (r0 == 0) goto Lbe
            com.ss.ugc.aweme.BtnTextInfo r0 = r0.content
            if (r0 == 0) goto Lbe
            java.lang.String r0 = r0.content
            if (r0 == 0) goto Lbe
            r1 = r0
        Lbe:
            r4.setText(r1)
            r3.setVisibility(r2)
            return
        Lc5:
            r0 = r1
            goto La0
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.btn.presenter.PlayletBtnPresenter.LJJLIIIJILLIZJL(android.view.ViewGroup, com.ss.ugc.aweme.CommonBtnInfoStruct, X.0uAV, int, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}

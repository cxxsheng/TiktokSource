package com.ss.android.ugc.aweme.servicimpl;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.datasource.DataSource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.ISmartVideoAnchorService;
import com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SmartVideoAnchorServiceImpl implements ISmartVideoAnchorService {
    public static volatile SmartVideoAnchorServiceImpl LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(399));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(398));
    public DataSource<Void> LIZJ;

    public static SmartVideoAnchorServiceImpl LIZ() {
        if (LIZLLL == null) {
            synchronized (SmartVideoAnchorServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new SmartVideoAnchorServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.services.ISmartVideoAnchorService
    public final void stopPreloadGuideImage() {
        try {
            DataSource<Void> dataSource = this.LIZJ;
            if (dataSource != null) {
                dataSource.close();
            }
            this.LIZJ = null;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.sma36", "stopreguim", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    @Override // com.ss.android.ugc.aweme.services.ISmartVideoAnchorService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startPreloadGuideImage(com.ss.android.ugc.aweme.feed.model.Aweme r7, java.lang.String r8) {
        /*
            r6 = this;
            if (r7 == 0) goto La4
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r7.getAnchorInfo()
            if (r0 == 0) goto La4
            java.lang.String r0 = r0.getExtra()
            if (r0 == 0) goto La4
            java.lang.String r3 = "one_key_film_anchor"
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r7.getAnchorInfo()
            r4 = 0
            if (r0 == 0) goto L6d
            java.lang.String r1 = r0.getExtra()
            if (r1 == 0) goto L6d
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L4c
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r2 = r0.optString(r3)     // Catch: java.lang.Throwable -> L4c
            if (r2 == 0) goto L2e
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L4c
            if (r0 != 0) goto L3b
        L2e:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L4c
            if (r8 != 0) goto L34
            java.lang.String r8 = ""
        L34:
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r2 = r0.optString(r3)     // Catch: java.lang.Throwable -> L4c
        L3b:
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Throwable -> L4c
            r1.<init>()     // Catch: java.lang.Throwable -> L4c
            java.lang.Class<com.ss.android.ugc.aweme.external.model.SmartVideoAnchor> r0 = com.ss.android.ugc.aweme.external.model.SmartVideoAnchor.class
            java.lang.Object r1 = r1.fromJson(r2, r0)     // Catch: java.lang.Throwable -> L4c
            com.ss.android.ugc.aweme.external.model.SmartVideoAnchor r1 = (com.ss.android.ugc.aweme.external.model.SmartVideoAnchor) r1     // Catch: java.lang.Throwable -> L4c
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L4c
            goto L5f
        L4c:
            r5 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ser1.sma36"
            java.lang.String r2 = "paex"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r1)
        L5f:
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r1)
            if (r0 == 0) goto La8
            r5 = r1
            com.ss.android.ugc.aweme.external.model.SmartVideoAnchor r5 = (com.ss.android.ugc.aweme.external.model.SmartVideoAnchor) r5
        L68:
            kotlin.Result.m1865boximpl(r1)
            if (r5 != 0) goto L7a
        L6d:
            com.ss.android.ugc.aweme.external.model.SmartVideoAnchor r5 = new com.ss.android.ugc.aweme.external.model.SmartVideoAnchor
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.String r0 = ""
            r5.<init>(r3, r2, r1, r0)
        L7a:
            java.lang.Boolean r0 = r5.getEnable()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto La4
            java.lang.Boolean r0 = r5.getUseOrigin()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto La5
            java.lang.String r2 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/viuhpquhf/onekey_only.webp"
        L92:
            com.facebook.imagepipeline.core.ImagePipelineFactory r0 = com.facebook.imagepipeline.core.ImagePipelineFactory.getInstance()
            com.facebook.imagepipeline.core.ImagePipeline r1 = r0.getImagePipeline()
            com.facebook.imagepipeline.request.ImageRequest r0 = com.facebook.imagepipeline.request.ImageRequest.fromUri(r2)
            com.facebook.datasource.DataSource r0 = r1.prefetchToDiskCache(r0, r4)
            r6.LIZJ = r0
        La4:
            return
        La5:
            java.lang.String r2 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/viuhpquhf/cut_same_enable.webp"
            goto L92
        La8:
            r5 = r4
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.SmartVideoAnchorServiceImpl.startPreloadGuideImage(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.services.ISmartVideoAnchorService
    public final void clickAnchor(Activity activity, Aweme aweme, String str, String entranceFrom, Function0<Unit> jumpCutSame) {
        int awemeType;
        Intrinsics.checkNotNullParameter(entranceFrom, "entranceFrom");
        Intrinsics.checkNotNullParameter(jumpCutSame, "jumpCutSame");
        if (activity != null && !activity.isFinishing()) {
            IMvThemeService iMvThemeService = (IMvThemeService) this.LIZ.getValue();
            if (aweme != null) {
                awemeType = aweme.getAwemeType();
            } else {
                awemeType = 0;
            }
            if (!iMvThemeService.isSmartVideo(awemeType)) {
                jumpCutSame.invoke();
            } else {
                jumpCutSame.invoke();
            }
        }
    }
}

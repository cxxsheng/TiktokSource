package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.live;

import X.C1847130y3g;
import X.C579520MhP;
import X.C579570MhU;
import X.InterfaceC2397151Ily;
import android.text.TextUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LiveAnnounceShareFactory implements ParserSliceFactory<BaseContent> {
    public static volatile LiveAnnounceShareFactory LIZIZ;
    public final C579570MhU LIZ = new MonitorPipeLine<SharePackage, C579520MhP<BaseContent>>() { // from class: X.0MhU
        /* JADX WARN: Removed duplicated region for block: B:21:0x0081  */
        @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final io.reactivex.Observable<X.C579520MhP<com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent>> LIZLLL(com.ss.android.ugc.aweme.sharer.ui.SharePackage r8, X.C1847130y3g r9) {
            /*
                r7 = this;
                com.ss.android.ugc.aweme.sharer.ui.SharePackage r8 = (com.ss.android.ugc.aweme.sharer.ui.SharePackage) r8
                java.lang.String r0 = "input"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                java.lang.String r0 = "shareContext"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.live.LiveAnnounceShareFactory r0 = r7.LIZ
                r0.getClass()
                android.os.Bundle r1 = r8.getExtras()
                java.lang.String r0 = "im_extra"
                java.lang.String r1 = r1.getString(r0)
                boolean r0 = android.text.TextUtils.isEmpty(r1)
                r6 = 0
                if (r0 != 0) goto L81
                r5 = 0
                org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L70
                if (r1 != 0) goto L29
                java.lang.String r1 = ""
            L29:
                r2.<init>(r1)     // Catch: java.lang.Throwable -> L70
                java.lang.String r0 = "msgType"
                int r1 = r2.optInt(r0)     // Catch: java.lang.Throwable -> L70
                r0 = 110(0x6e, float:1.54E-43)
                if (r1 != r0) goto L81
                java.lang.String r0 = "msgContent"
                java.lang.String r0 = r2.optString(r0)     // Catch: java.lang.Throwable -> L70
                if (r0 == 0) goto L81
                org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L70
                r3.<init>(r0)     // Catch: java.lang.Throwable -> L70
                java.lang.String r0 = "ext"
                java.lang.String r1 = r2.optString(r0)     // Catch: java.lang.Throwable -> L70
                if (r1 == 0) goto L6a
                boolean r0 = kotlin.text.StringsKt.isBlank(r1)     // Catch: java.lang.Throwable -> L70
                if (r0 != 0) goto L6a
                org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L70
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L70
                java.util.HashMap r2 = X.C397001Zl.LIZIZ(r0)     // Catch: java.lang.Throwable -> L70
            L5a:
                kotlin.Pair r4 = new kotlin.Pair     // Catch: java.lang.Throwable -> L70
                com.google.gson.JsonElement r1 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIJ(r3)     // Catch: java.lang.Throwable -> L70
                java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent.class
                java.lang.Object r0 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LIZLLL(r1, r0)     // Catch: java.lang.Throwable -> L70
                r4.<init>(r0, r2)     // Catch: java.lang.Throwable -> L70
                goto L82
            L6a:
                java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L70
                r2.<init>()     // Catch: java.lang.Throwable -> L70
                goto L5a
            L70:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.i.sd.sha.pip1.fac.biz.l.liv344"
                java.lang.String r2 = "paann1"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                r0 = 14
                X.C559630LqQ.LJI(r4, r5, r5, r0)
            L81:
                r4 = r6
            L82:
                java.lang.String r0 = "empty(...)"
                if (r4 != 0) goto L8e
                io.reactivex.Observable r1 = io.reactivex.Observable.empty()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                return r1
            L8e:
                java.lang.Object r3 = r4.getFirst()
                com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r3 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r3
                java.lang.Object r2 = r4.getSecond()
                java.util.HashMap r2 = (java.util.HashMap) r2
                if (r3 != 0) goto La4
                io.reactivex.Observable r1 = io.reactivex.Observable.empty()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                return r1
            La4:
                X.0MhP r1 = new X.0MhP
                r0 = 12
                r1.<init>(r3, r2, r6, r0)
                io.reactivex.Observable r1 = io.reactivex.Observable.just(r1)
                java.lang.String r0 = "just(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C579570MhU.LIZLLL(java.lang.Object, X.0y3g):io.reactivex.Observable");
        }
    };

    public static LiveAnnounceShareFactory LJ() {
        if (LIZIZ == null) {
            synchronized (LiveAnnounceShareFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LiveAnnounceShareFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<SharePackage, C579520MhP<BaseContent>> LIZLLL() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (TextUtils.equals("live", input.getItemType()) && Intrinsics.areEqual(PlatformAbility.LIZIZ.getShare().isLiveAnnounceBullet(input), Boolean.TRUE)) {
            return true;
        }
        return false;
    }
}

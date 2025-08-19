package com.tt.miniapp.video.format;

import X.C0JV0;
import X.C0JV1;
import X.C497140JUv;
import X.C497170JUy;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes4.dex */
public final class TTVideoFormat extends C497140JUv {
    public static final TTVideoFormat INSTANCE = new TTVideoFormat();
    public static volatile List<String> mCache;

    public final void getSupportFormat(final BdpAppContext appContext, final Function1<? super List<String>, Unit> succeed, final Function1<? super ErrorInfo, Unit> failed) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(succeed, "succeed");
        Intrinsics.checkNotNullParameter(failed, "failed");
        List<String> list = mCache;
        if (list != null) {
            succeed.invoke(list);
        } else {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.video.format.TTVideoFormat.getSupportFormat.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String model = ((DeviceInfoService) appContext.getService(DeviceInfoService.class)).getRegularDeviceInfo().getModel();
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                    String lowerCase = model.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    C497170JUy c497170JUy = new C497170JUy(lowerCase);
                    String appId = HostAppInfoUtil.getInstance().getAppId();
                    Intrinsics.checkNotNullExpressionValue(appId, "getInstance().appId");
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(appId);
                    Long l = 0L;
                    if (longOrNull == null) {
                        longOrNull = l;
                    }
                    c497170JUy.LIZJ = longOrNull;
                    String versionCode = HostAppInfoUtil.getInstance().getVersionCode();
                    Intrinsics.checkNotNullExpressionValue(versionCode, "getInstance().versionCode");
                    Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(versionCode);
                    if (longOrNull2 != null) {
                        l = longOrNull2;
                    }
                    c497170JUy.LIZLLL = l;
                    TTVideoFormat tTVideoFormat = TTVideoFormat.INSTANCE;
                    C0JV1 c0jv1 = new C0JV1(c497170JUy);
                    final Function1<List<String>, Unit> function1 = succeed;
                    final Function1<ErrorInfo, Unit> function12 = failed;
                    tTVideoFormat.requestGetSupportFormat(c0jv1, new RequestCallback<C0JV0>() { // from class: com.tt.miniapp.video.format.TTVideoFormat.getSupportFormat.1.1
                        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v2 X.0JV0, still in use, count: 1, list:
                              (r1v2 X.0JV0) from 0x0025: MOVE (r1v3 X.0JV0) = (r1v2 X.0JV0) (LINE:17104933)
                            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
                            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
                            	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.simplifyMoveInsns(CodeShrinkVisitor.java:289)
                            	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:49)
                            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.processForceInlineInsns(RegionMakerVisitor.java:43)
                            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:29)
                            */
                        @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
                        public void onResult(com.bytedance.bdp.appbase.netapi.base.NetResult<X.C0JV0> r6) {
                            /*
                                r5 = this;
                                java.lang.String r0 = "result"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                                T r0 = r6.data
                                if (r0 == 0) goto L3f
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                                X.0JV0 r0 = (X.C0JV0) r0
                                long r3 = r0.LIZ
                                r1 = 0
                                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                                if (r0 != 0) goto L3f
                                T r1 = r6.data
                                r0 = r1
                                X.0JV0 r0 = (X.C0JV0) r0
                                if (r0 == 0) goto L3f
                                X.0JUz r0 = r0.LIZIZ
                                if (r0 == 0) goto L3f
                                java.util.List<java.lang.String> r0 = r0.LIZ
                                if (r0 == 0) goto L3f
                                X.0JV0 r1 = (X.C0JV0) r1
                                if (r1 == 0) goto L31
                                X.0JUz r0 = r1.LIZIZ
                                if (r0 == 0) goto L31
                                java.util.List<java.lang.String> r1 = r0.LIZ
                                if (r1 != 0) goto L35
                            L31:
                                java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
                            L35:
                                com.tt.miniapp.video.format.TTVideoFormat r0 = com.tt.miniapp.video.format.TTVideoFormat.INSTANCE
                                com.tt.miniapp.video.format.TTVideoFormat.mCache = r1
                                kotlin.jvm.functions.Function1<java.util.List<java.lang.String>, kotlin.Unit> r0 = r1
                                r0.invoke(r1)
                                return
                            L3f:
                                kotlin.jvm.functions.Function1<com.bytedance.bdp.appbase.netapi.base.ErrorInfo, kotlin.Unit> r1 = r2
                                com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r6.errInfo
                                r1.invoke(r0)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.format.TTVideoFormat.AnonymousClass1.C04561.onResult(com.bytedance.bdp.appbase.netapi.base.NetResult):void");
                        }
                    });
                }
            });
        }
    }
}

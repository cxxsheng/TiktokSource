package com.ss.android.ugc.aweme.localize;

import X.InterfaceC376710Ej4;
import X.InterfaceC377150Ejm;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.gson.Gson;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType;
import com.ss.android.ugc.aweme.localize.settings.LocalizeDataRefactorEnable;
import com.ss.android.ugc.aweme.localize.spi.ILocalizeDependencySpi;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LocalizeInitServiceImpl implements ILocalizeDependencySpi {
    public static volatile LocalizeInitServiceImpl LIZ;

    public static LocalizeInitServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (LocalizeInitServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LocalizeInitServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeDependencySpi
    public final InterfaceC377150Ejm getAbility() {
        return new InterfaceC377150Ejm() { // from class: X.0Emo
            @Override // X.InterfaceC377150Ejm
            public final void LJIIJJI() {
            }

            @Override // X.InterfaceC377150Ejm
            public final void isDebug() {
            }

            @Override // X.InterfaceC377150Ejm
            public final void isLocalTest() {
            }

            @Override // X.InterfaceC377150Ejm
            public final long LJ() {
                return C1141670fhq.LIZ.LJ();
            }

            @Override // X.InterfaceC377150Ejm
            public final boolean LJII() {
                return ActivityStack.isAppBackGround();
            }

            @Override // X.InterfaceC377150Ejm
            public final boolean LJIIIIZZ() {
                return C19362310iI.LIZIZ.LJIIIIZZ();
            }

            @Override // X.InterfaceC377150Ejm
            public final String LJIIIZ() {
                String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
                return API_URL_PREFIX_SI;
            }

            @Override // X.InterfaceC377150Ejm
            public final void LJIILIIL() {
                C1754190vdm.LIZ.LIZ();
            }

            @Override // X.InterfaceC377150Ejm
            public final int getLocationPermissionParam() {
                return C1294110jfi.LIZIZ();
            }

            @Override // X.InterfaceC377150Ejm
            public final String LIZ() {
                String curUserId = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                return curUserId;
            }

            @Override // X.InterfaceC377150Ejm
            public final int LJI() {
                return C19343610fH.LIZIZ.LIZIZ().LIZIZ();
            }

            @Override // X.InterfaceC377150Ejm
            public final boolean LJIIJ() {
                if (LocalizeDataRefactorEnable.LIZ() && C1381380lwT.LIZ()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC377150Ejm
            public final Gson getGson() {
                Gson gson = GsonProvider.CC.get().getGson();
                Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
                return gson;
            }

            @Override // X.InterfaceC377150Ejm
            public final boolean isLogin() {
                return AccountProxyService.userService().isLogin();
            }

            @Override // X.InterfaceC377150Ejm
            public final boolean isNetworkAvailable() {
                return C2178201A6l.LIZLLL(AppContextManager.INSTANCE.getApplicationContext());
            }

            @Override // X.InterfaceC377150Ejm
            public final void LIZIZ(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                RelationLog.i("localize_log", msg);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
            @Override // X.InterfaceC377150Ejm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C377310Ek2 LJFF(java.util.Map r9) {
                /*
                    r8 = this;
                    java.lang.String r2 = "/aweme/v2/user/center/get"
                    java.lang.String r0 = "jsonBody"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo r0 = com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo.LIZ     // Catch: java.lang.Throwable -> L1d
                    com.ss.android.ugc.aweme.usercenter.internal.net.IUserCenterApi r1 = com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo.LIZ()     // Catch: java.lang.Throwable -> L1d
                    java.lang.String r0 = com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo.LIZIZ()     // Catch: java.lang.Throwable -> L1d
                    com.bytedance.retrofit2.Call r0 = r1.postRequest(r0, r2, r9)     // Catch: java.lang.Throwable -> L1d
                    com.bytedance.retrofit2.SsResponse r7 = r0.execute()     // Catch: java.lang.Throwable -> L1d
                    kotlin.Result.m1866constructorimpl(r7)     // Catch: java.lang.Throwable -> L1d
                    goto L30
                L1d:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.localize.LocalizeDependencyAbilityImpl"
                    java.lang.String r2 = "postRequest"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.Object r7 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r7)
                L30:
                    boolean r0 = kotlin.Result.m1872isFailureimpl(r7)
                    r6 = 0
                    if (r0 == 0) goto L57
                    r5 = r6
                L38:
                    com.bytedance.retrofit2.SsResponse r5 = (com.bytedance.retrofit2.SsResponse) r5
                    r4 = 0
                    if (r5 == 0) goto L55
                    boolean r1 = r5.isSuccessful()
                    r0 = 1
                    if (r1 != r0) goto L55
                L44:
                    java.lang.String r3 = ""
                    if (r0 == 0) goto L59
                    X.0Ek2 r2 = new X.0Ek2
                    java.lang.Object r0 = r5.body()
                    if (r0 == 0) goto L51
                    r3 = r0
                L51:
                    r2.<init>(r3, r6)
                    return r2
                L55:
                    r0 = 0
                    goto L44
                L57:
                    r5 = r7
                    goto L38
                L59:
                    X.0Ek2 r2 = new X.0Ek2
                    com.ss.android.ugc.aweme.localize.model.LocalizeNetException r1 = new com.ss.android.ugc.aweme.localize.model.LocalizeNetException
                    java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r7)
                    if (r0 == 0) goto L6a
                    java.lang.String r0 = r0.getMessage()
                    if (r0 == 0) goto L6a
                    r3 = r0
                L6a:
                    if (r5 == 0) goto L70
                    int r4 = r5.code()
                L70:
                    r1.<init>(r3, r4)
                    r2.<init>(r6, r1)
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C379030Emo.LJFF(java.util.Map):X.0Ek2");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:120:0x031f  */
            /* JADX WARN: Removed duplicated region for block: B:121:0x0321  */
            /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r6v11 */
            /* JADX WARN: Type inference failed for: r6v12 */
            /* JADX WARN: Type inference failed for: r6v14 */
            @Override // X.InterfaceC377150Ejm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIIL(X.C376530Eim r18) {
                /*
                    Method dump skipped, instructions count: 946
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C379030Emo.LJIIL(X.0Eim):void");
            }

            @Override // X.InterfaceC377150Ejm
            public final void LIZLLL(LocalizeNetRequestType type, Map<String, Object> params) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(params, "params");
                if (type == LocalizeNetRequestType.Plan || type == LocalizeNetRequestType.Sync || type == LocalizeNetRequestType.Get) {
                    C379230En8.LIZ(params);
                }
            }

            @Override // X.InterfaceC377150Ejm
            public final void LIZJ(String event, Map<String, ? extends Object> info) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(info, "info");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                for (Map.Entry<String, ? extends Object> entry : info.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.localize.LocalizeDependencyAbilityImpl", "com.ss.android.ugc.aweme.localize.LocalizeDependencyAbilityImpl", "mob", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeDependencySpi
    public final InterfaceC376710Ej4 settings() {
        return LocalizeSettingsService.LIZ;
    }
}

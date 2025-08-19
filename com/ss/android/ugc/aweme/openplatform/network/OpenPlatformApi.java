package com.ss.android.ugc.aweme.openplatform.network;

import X.InterfaceC1292290jcm;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class OpenPlatformApi implements IRetrofit {
    public static final OpenPlatformApi LIZIZ = new OpenPlatformApi();
    public final /* synthetic */ IRetrofit LIZ;

    @Override // com.bytedance.ies.ugc.aweme.network.IRetrofit
    public final <T> T create(Class<T> cls) {
        return (T) this.LIZ.create(cls);
    }

    public OpenPlatformApi() {
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        IBuilder iBuilderCreateRetrofitBuilder = RetrofitFactoryExtKt.createRetrofitBuilder(API_URL_PREFIX_SI);
        iBuilderCreateRetrofitBuilder.getPartnerGroup().LIZ(new MobPartner());
        this.LIZ = iBuilderCreateRetrofitBuilder.build();
    }

    public static final class MobPartner implements InterfaceC1292290jcm {
        public final String LIZ = "OpenPlatform_OpenPlatformApi";

        @Override // X.InterfaceC1292290jcm
        public final void LIZIZ(SsResponse<?> response) {
            Intrinsics.checkNotNullParameter(response, "response");
        }

        @Override // X.InterfaceC1292290jcm
        public final void LJII(Request request) {
            Intrinsics.checkNotNullParameter(request, "request");
        }

        @Override // X.InterfaceC1292290jcm
        public final void LJIIIZ(Request request) {
            Intrinsics.checkNotNullParameter(request, "request");
        }

        @Override // X.InterfaceC1292290jcm
        public final void onException(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
        }

        @Override // X.InterfaceC1292290jcm
        public final void LIZLLL(final Request request, final SsResponse<?> ssResponse, final Throwable th) {
            Intrinsics.checkNotNullParameter(request, "request");
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.0jdI
                public CallbackRunnable _d_p;

                /* JADX WARN: Can't wrap try/catch for region: R(34:126|13|16|(1:34)(3:20|(4:23|(3:135|25|142)(3:133|26|(3:130|28|138)(3:136|31|(3:134|33|141)(1:140)))|137|21)|132)|35|(1:37)(3:59|(1:61)(2:63|(1:92)(2:69|(0)(2:73|(0)(2:77|(1:79)(2:80|(2:82|(1:84))(2:85|(3:87|(1:89)|90)(1:91)))))))|62)|38|(1:40)(1:58)|41|(1:43)|44|(1:46)(2:54|(1:56)(22:57|48|(4:51|(3:144|53|147)(1:146)|145|49)|143|93|(4:96|(3:148|98|152)(1:151)|150|94)|149|99|(1:101)(1:118)|102|(1:106)|107|(1:109)|110|(1:112)|113|(1:115)(1:117)|116|128|119|122|(2:124|125)(1:153)))|47|48|(1:49)|143|93|(1:94)|149|99|(0)(0)|102|(2:104|106)(0)|107|(0)|110|(0)|113|(0)(0)|116|128|119|122|(0)(0)) */
                /* JADX WARN: Code restructure failed: missing block: B:120:0x032b, code lost:
                
                    r2 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:121:0x032c, code lost:
                
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.u.aw.o.n.OpenPlatformApi$MobPartner$onComplete$1", "ru", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                    com.ss.android.agilelogger.ALog.e(r2.LIZ, r2);
                 */
                /* JADX WARN: Removed duplicated region for block: B:101:0x01dc  */
                /* JADX WARN: Removed duplicated region for block: B:106:0x0234  */
                /* JADX WARN: Removed duplicated region for block: B:109:0x0242  */
                /* JADX WARN: Removed duplicated region for block: B:112:0x0288  */
                /* JADX WARN: Removed duplicated region for block: B:115:0x02b6  */
                /* JADX WARN: Removed duplicated region for block: B:117:0x02d2  */
                /* JADX WARN: Removed duplicated region for block: B:118:0x02d5  */
                /* JADX WARN: Removed duplicated region for block: B:124:0x033e  */
                /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:51:0x0113  */
                /* JADX WARN: Removed duplicated region for block: B:92:0x01ac  */
                /* JADX WARN: Removed duplicated region for block: B:96:0x01c4  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws org.json.JSONException, java.lang.NumberFormatException {
                    /*
                        Method dump skipped, instructions count: 842
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1292610jdI.run():void");
                }
            });
        }
    }
}

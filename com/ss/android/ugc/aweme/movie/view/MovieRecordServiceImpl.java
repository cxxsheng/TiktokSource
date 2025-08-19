package com.ss.android.ugc.aweme.movie.view;

import X.C0VSS;
import X.InterfaceC1340380ksL;
import X.InterfaceC1340650ksm;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.service.IMovieRecordService;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MovieRecordServiceImpl implements IMovieRecordService {
    public String LIZ;

    @Override // com.ss.android.ugc.aweme.feed.service.IMovieRecordService
    public final void startRecordMovie(Fragment fragment, String str) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        startRecordMovie(fragment, str, 0);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IMovieRecordService
    public final void startRecordMovie(Fragment fragment, String str, int i) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        LIZ(fragment.getContext(), str, i, null, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IMovieRecordService
    public final void startRecordMovie(Context context, String str, int i, RecordConfig recordConfig) {
        LIZ(context, str, i, recordConfig, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IMovieRecordService
    public final void startRecordMovie(Context context, String str, int i, int i2, RecordConfig recordConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ(context, str, i, recordConfig, Integer.valueOf(i2));
    }

    public final void LIZ(final Context context, final String str, final int i, final RecordConfig recordConfig, final Integer num) {
        if (context != null && str != null) {
            if (!AccountProxyService.userService().isLogin()) {
                String string = context.getString(R.string.__res_0x7f1181fe);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("login_title", string);
                AccountProxyService.showLogin(context, "movie", "click_movie_shoot", c0vss.LIZ);
                return;
            }
            IExternalService.Companion.loadPlugin().then(new Function1<LoadPluginScope, Unit>() { // from class: com.ss.android.ugc.aweme.movie.view.MovieRecordServiceImpl$startRecordMovieInternal$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope r7) {
                    /*
                        r6 = this;
                        com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope r7 = (com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope) r7
                        java.lang.String r0 = "$this$then"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        java.lang.Class<com.ss.android.ugc.aweme.services.IExternalService> r0 = com.ss.android.ugc.aweme.services.IExternalService.class
                        java.lang.Object r0 = r7.getService(r0)
                        com.ss.android.ugc.aweme.services.IExternalService r0 = (com.ss.android.ugc.aweme.services.IExternalService) r0
                        com.ss.android.ugc.aweme.services.video.IAVPublishService r1 = r0.publishService()
                        android.content.Context r0 = r2
                        boolean r0 = r1.checkIsAlreadyPublished(r0)
                        if (r0 == 0) goto L7d
                        com.ss.android.ugc.aweme.share.ShareExtService r3 = com.ss.android.ugc.aweme.share.ShareExtServiceImpl.LJJIJL()
                        android.content.Context r2 = r2
                        int r1 = r3
                        com.ss.android.ugc.aweme.services.external.ui.RecordConfig r0 = r4
                        X.0ksm r4 = r3.LJII(r2, r1, r0)
                        com.ss.android.ugc.aweme.movie.view.MovieRecordServiceImpl r0 = r5
                        java.lang.String r0 = r0.LIZ
                        r4.LIZIZ(r0)
                        int r1 = r3
                        r0 = 1
                        if (r1 != r0) goto L82
                        com.ss.android.ugc.aweme.services.external.ui.RecordConfig r0 = r4
                        r1 = 0
                        if (r0 == 0) goto L80
                        java.lang.String r0 = r0.getShootway()
                    L3e:
                        java.lang.String r5 = "task_platform"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                        java.lang.String r3 = "star_atlas"
                        if (r0 != 0) goto L56
                        com.ss.android.ugc.aweme.services.external.ui.RecordConfig r0 = r4
                        if (r0 == 0) goto L50
                        java.lang.String r1 = r0.getShootway()
                    L50:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
                        if (r0 == 0) goto L82
                    L56:
                        android.os.Bundle r2 = new android.os.Bundle
                        r2.<init>()
                        com.ss.android.ugc.aweme.services.external.ui.RecordConfig r0 = r4
                        com.ss.ugc.aweme.commerce.CommerceModel r1 = r0.getCommerceModel()
                        if (r1 == 0) goto L68
                        java.lang.String r0 = "EXTRA_PUBLISH_COMMERCE_MODEL"
                        r2.putSerializable(r0, r1)
                    L68:
                        com.ss.android.ugc.aweme.services.external.ui.RecordConfig r0 = r4
                        java.lang.String r0 = r0.getShootway()
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                        if (r0 == 0) goto L76
                        java.lang.String r3 = "NationalTaskDetail"
                    L76:
                        java.lang.String r1 = r6
                        int r0 = r3
                        r4.LJ(r0, r1, r3, r2)
                    L7d:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L80:
                        r0 = r1
                        goto L3e
                    L82:
                        java.lang.String r3 = r6
                        int r2 = r3
                        java.lang.String r1 = "mv_page"
                        java.lang.Integer r0 = r7
                        r4.LJII(r2, r0, r3, r1)
                        goto L7d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.movie.view.MovieRecordServiceImpl$startRecordMovieInternal$1.invoke(java.lang.Object):java.lang.Object");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IMovieRecordService
    public final void startRecordMovie(Activity activity, final String str, int i, int i2, final InterfaceC1340380ksL interfaceC1340380ksL) {
        String string;
        if (str == null) {
            return;
        }
        final InterfaceC1340650ksm reuseMvThemeHelper = ShareExtServiceImpl.LJJIJL().getReuseMvThemeHelper(activity, i2);
        reuseMvThemeHelper.LIZIZ(this.LIZ);
        reuseMvThemeHelper.LJI(new ALambdaS912S0100000_28(interfaceC1340380ksL, 253));
        if (!AccountProxyService.userService().isLogin()) {
            if (activity != null) {
                string = activity.getString(R.string.__res_0x7f1181fe);
            } else {
                string = null;
            }
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", string);
            AccountProxyService.showLogin(activity, "movie", "click_movie_shoot", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0ksM
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    reuseMvThemeHelper.LIZJ(str);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                    InterfaceC1340380ksL interfaceC1340380ksL2 = interfaceC1340380ksL;
                    if (interfaceC1340380ksL2 != null) {
                        interfaceC1340380ksL2.onFinish(-1005);
                    }
                }
            });
            return;
        }
        if (activity == null) {
            return;
        }
        IExternalService.Companion.loadPlugin().then(new ALambdaS94S1200000_12(activity, reuseMvThemeHelper, str, 31));
    }
}

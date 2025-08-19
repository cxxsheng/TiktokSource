package com.ss.android.ugc.aweme.storytab.ui;

import X.C19294910Tw;
import X.C1D09;
import X.C1D16;
import X.C1D1E;
import X.C1D20;
import X.C2253121D0p;
import X.C2253271D1e;
import X.C2253401D1r;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabStatus;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.storytab.exp.StoryV2PublicVisibilityTabEmptyWhenNotMate;
import com.ss.android.ugc.aweme.storytab.logic.StoryTabStatusViewProxy;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.Arrays;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class StoryTabSocialTabStatus implements C1D1E {
    public final C2253121D0p LIZ;
    public final StoryTabStatusViewProxy LIZIZ;

    @Override // X.C1D1E
    public final View getView() {
        return this.LIZIZ.LIZ();
    }

    public StoryTabSocialTabStatus(C2253121D0p socialTabContext) {
        StoryTabStatusViewProxy storyTabStatusViewProxy;
        String strLJFF;
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.LIZ = socialTabContext;
        if (socialTabContext.LIZIZ) {
            storyTabStatusViewProxy = new StoryTabStatusViewProxy(new C2253401D1r(socialTabContext.LJIIIZ));
        } else {
            C1D20 c1d20 = new C1D20(socialTabContext.LJIIIZ);
            User userLIZIZ = socialTabContext.LIZIZ();
            if (userLIZIZ != null) {
                String strLIZLLL = C2253271D1e.LIZIZ().LIZLLL();
                if (strLIZLLL != null && strLIZLLL.length() > 0) {
                    try {
                        objCreateFailure2 = String.format(strLIZLLL, Arrays.copyOf(new Object[]{C19294910Tw.LIZJ(userLIZIZ, true, true)}, 1));
                        Intrinsics.checkNotNullExpressionValue(objCreateFailure2, "format(...)");
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto6.ui.oth.oth1", "bius", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1873isSuccessimpl(objCreateFailure2)) {
                        String str = (String) objCreateFailure2;
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1d20, R.id.y_m_res_0x7f0aa48f);
                        if (textView != null) {
                            textView.setText(str);
                        }
                    }
                    Result.m1865boximpl(objCreateFailure2);
                }
                if (PrivacyPermissionService.LIZIZ.LJJ()) {
                    strLJFF = BrandService.INSTANCE.getString("与 @%s 互相关注后可查看对方{social_brand}");
                } else if (C1D09.LIZIZ.LIZ().LJI()) {
                    strLJFF = (String) StoryV2PublicVisibilityTabEmptyWhenNotMate.LIZ.getValue();
                } else {
                    strLJFF = C2253271D1e.LIZIZ().LJFF();
                }
                if (strLJFF != null && strLJFF.length() > 0) {
                    try {
                        Object[] objArr = new Object[1];
                        String strLIZIZ = UserNameUtils.LIZIZ(userLIZIZ, "");
                        if (strLIZIZ.length() > 20) {
                            StringBuilder sb = StringBuilderCache.get();
                            String strSubstring = strLIZIZ.substring(0, 20);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            sb.append(strSubstring);
                            sb.append("...");
                            strLIZIZ = StringBuilderCache.release(sb);
                        }
                        objArr[0] = strLIZIZ;
                        objCreateFailure = String.format(strLJFF, Arrays.copyOf(objArr, 1));
                        Intrinsics.checkNotNullExpressionValue(objCreateFailure, "format(...)");
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sto6.ui.oth.oth1", "bius", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1873isSuccessimpl(objCreateFailure)) {
                        String str2 = (String) objCreateFailure;
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1d20, R.id.y_n_res_0x7f0aa490);
                        if (textView2 != null) {
                            textView2.setText(str2);
                        }
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
            }
            storyTabStatusViewProxy = new StoryTabStatusViewProxy(c1d20);
        }
        this.LIZIZ = storyTabStatusViewProxy;
        ViewExtensionsKt.makeGone(storyTabStatusViewProxy.LIZ());
        storyTabStatusViewProxy.LIZIZ(new ALambdaS879S0100000_48(this, 573));
    }

    @Override // X.C1D1E
    public final void LIZ(SocialTabStatus socialTabStatus, C2253121D0p socialTabContext) {
        Intrinsics.checkNotNullParameter(socialTabStatus, "socialTabStatus");
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        switch (C1D16.LIZ[socialTabStatus.ordinal()]) {
            case 1:
                StoryTabStatusViewProxy storyTabStatusViewProxy = this.LIZIZ;
                View viewLIZ = storyTabStatusViewProxy.LIZ();
                if (viewLIZ != null) {
                    viewLIZ.setVisibility(0);
                }
                for (View view : (List) storyTabStatusViewProxy.LJFF.getValue()) {
                    ViewExtentionKt.LIZIZ(view, Intrinsics.areEqual(view, storyTabStatusViewProxy.LIZJ.getValue()));
                }
                return;
            case 2:
                StoryTabStatusViewProxy storyTabStatusViewProxy2 = this.LIZIZ;
                View viewLIZ2 = storyTabStatusViewProxy2.LIZ();
                if (viewLIZ2 != null) {
                    viewLIZ2.setVisibility(0);
                }
                for (View view2 : (List) storyTabStatusViewProxy2.LJFF.getValue()) {
                    ViewExtentionKt.LIZIZ(view2, Intrinsics.areEqual(view2, storyTabStatusViewProxy2.LIZIZ.getValue()));
                }
                return;
            case 3:
                StoryTabStatusViewProxy storyTabStatusViewProxy3 = this.LIZIZ;
                View viewLIZ3 = storyTabStatusViewProxy3.LIZ();
                if (viewLIZ3 != null) {
                    viewLIZ3.setVisibility(0);
                }
                for (View view3 : (List) storyTabStatusViewProxy3.LJFF.getValue()) {
                    ViewExtentionKt.LIZIZ(view3, Intrinsics.areEqual(view3, storyTabStatusViewProxy3.LIZLLL.getValue()));
                }
                return;
            case 4:
                StoryTabStatusViewProxy storyTabStatusViewProxy4 = this.LIZIZ;
                View viewLIZ4 = storyTabStatusViewProxy4.LIZ();
                if (viewLIZ4 != null) {
                    viewLIZ4.setVisibility(0);
                }
                for (View view4 : (List) storyTabStatusViewProxy4.LJFF.getValue()) {
                    ViewExtentionKt.LIZIZ(view4, Intrinsics.areEqual(view4, storyTabStatusViewProxy4.LJ.getValue()));
                }
                return;
            case 5:
                ViewExtensionsKt.makeGone(this.LIZIZ.LIZ());
                return;
            case 6:
            case 7:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}

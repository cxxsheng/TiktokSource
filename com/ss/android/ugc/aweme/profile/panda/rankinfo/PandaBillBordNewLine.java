package com.ss.android.ugc.aweme.profile.panda.rankinfo;

import X.C1007470cDO;
import X.C10TV;
import X.C10W6;
import Y.AObjectS175S0100000_38;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNetworkErrorUIOptExp;
import com.ss.android.ugc.aweme.profile.model.ProfileRankLabel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.ObserveUserType;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PandaBillBordNewLine extends C10TV {
    public User d;
    public View e;
    public LinearLayout f;
    public View g;
    public DuxTextView h;
    public DuxTextView i;
    public boolean j;
    public long n;
    public int k = -1;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(575));

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, Boolean> f11834m = new LinkedHashMap();
    public final String o = "PandaUserTag";

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.o;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.f;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        this.d = null;
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        this.j = false;
    }

    public final void LJJLJLI() {
        boolean z;
        String str;
        String uid;
        Collection collectionValues = ((LinkedHashMap) this.f11834m).values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            z = true;
        } else {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (!((Boolean) it.next()).booleanValue()) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        if (z) {
            if (this.n <= 0) {
                this.n = SystemClock.elapsedRealtime();
                return;
            }
            return;
        }
        if (this.n <= 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.n;
        JXBrandExposeService jXBrandExposeServiceLJ = JXBrandExposeServiceImpl.LJ();
        if (C10W6.LJIL(this.d)) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        C1007470cDO c1007470cDO = new C1007470cDO();
        User user = this.d;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        c1007470cDO.LJFF("author_id", uid);
        jXBrandExposeServiceLJ.LIZIZ(jElapsedRealtime, "monthly_select", "card_label", "personal_page", str, null, c1007470cDO);
        this.n = -1L;
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.d = user;
    }

    public final void LJJLJ(boolean z) {
        int i;
        String str;
        String uid;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        DuxTextView duxTextView = this.i;
        if (duxTextView != null) {
            duxTextView.setVisibility(i);
        }
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            linearLayout.setVisibility(i);
        }
        if (((Boolean) this.l.getValue()).booleanValue()) {
            if (z) {
                LinearLayout linearLayout2 = this.f;
                if (linearLayout2 != null) {
                    TimonTransmit.android_view_View_post(linearLayout2, new Runnable() { // from class: X.10IJ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int[] iArr = {0, 0};
                            LinearLayout linearLayout3 = this.a.f;
                            if (linearLayout3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(linearLayout3, iArr);
                            }
                            this.a.k = iArr[1];
                        }
                    });
                }
                JXBrandExposeService jXBrandExposeServiceLJ = JXBrandExposeServiceImpl.LJ();
                if (C10W6.LJIL(this.d)) {
                    str = "personal_homepage";
                } else {
                    str = "others_homepage";
                }
                C1007470cDO c1007470cDO = new C1007470cDO();
                User user = this.d;
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                c1007470cDO.LJFF("author_id", uid);
                jXBrandExposeServiceLJ.LIZLLL("monthly_select", "card_label", "personal_page", str, null, c1007470cDO);
                this.f11834m.put("visible", Boolean.TRUE);
            } else {
                this.k = -1;
                this.f11834m.put("visible", Boolean.FALSE);
            }
            LJJLJLI();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x038d  */
    @Override // X.C10TV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJZ(final com.ss.android.ugc.aweme.profile.model.User r20) {
        /*
            Method dump skipped, instructions count: 1081
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.rankinfo.PandaBillBordNewLine.LJJJZ(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    public static void LJJZ(User user, String str) {
        String str2;
        String uid;
        String text;
        Integer numValueOf;
        ProfileRankLabel profileRankLabel;
        ProfileRankLabel profileRankLabel2;
        ProfileRankLabel profileRankLabel3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (C10W6.LJIL(user)) {
            str2 = "personal_homepage";
        } else {
            str2 = "others_homepage";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        Integer numValueOf2 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        eventMapBuilderNewBuilder.appendParam("enter_method", "personal_detail");
        eventMapBuilderNewBuilder.appendParam("uid", AccountProxyService.userService().getCurUserId());
        if (user != null && (profileRankLabel3 = user.getProfileRankLabel()) != null) {
            text = profileRankLabel3.getText();
        } else {
            text = null;
        }
        eventMapBuilderNewBuilder.appendParam("label_name", text);
        if (user != null && (profileRankLabel2 = user.getProfileRankLabel()) != null) {
            numValueOf = Integer.valueOf(profileRankLabel2.getType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("label_id", numValueOf);
        if (user != null && (profileRankLabel = user.getProfileRankLabel()) != null) {
            numValueOf2 = Integer.valueOf(profileRankLabel.getType());
        }
        eventMapBuilderNewBuilder.appendParam("rank_type", numValueOf2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.rankinfo.PandaBillBordNewLine", "com.ss.android.ugc.aweme.profile.panda.rankinfo.PandaBillBordNewLine", "mobProfileRankLabelEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxTextView duxTextView;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup != null && (viewGroup instanceof LinearLayout)) {
            this.e = viewGroup;
            View viewLJII = PandaViewUtils.LJII(activity, R.layout.__res_0x7f0d2b92, LJJJLIIL());
            Intrinsics.checkNotNull(viewLJII, "null cannot be cast to non-null type android.widget.LinearLayout");
            this.f = (LinearLayout) viewLJII;
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams.setMargins(PandaViewUtils.LJIIL(16.0f), PandaViewUtils.LJIIL(2.0f), PandaViewUtils.LJIIL(16.0f), 0);
            viewGroup.addView(this.f, marginLayoutParams);
            LinearLayout linearLayout2 = this.f;
            DuxTextView duxTextView2 = null;
            if (linearLayout2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.ppa);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (linearLayout2 != null) {
                duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.u0l);
            } else {
                duxTextView = null;
            }
            this.h = duxTextView;
            if (linearLayout2 != null) {
                duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.u0k);
            }
            this.i = duxTextView2;
            if (duxTextView2 != null) {
                duxTextView2.setHighlightColor(0);
            }
            if (ProfileNetworkErrorUIOptExp.LIZ() && !LJJJLIIL() && (linearLayout = this.f) != null) {
                linearLayout.setVisibility(8);
            }
            LJJLIIIJLJLI(ObserveUserType.FULL_USER, new AObjectS175S0100000_38(this, 239));
            if (((Boolean) this.l.getValue()).booleanValue()) {
                LJJLIIJ(new AObjectS175S0100000_38(this, ReportExperiment.MASK_REPORT));
                this.f11834m.put("visible", Boolean.FALSE);
                LJJLIIIJLLLLLLLZ(new AObjectS175S0100000_38(this, 241));
            }
            return viewGroup;
        }
        "rootView is Illegal".toString();
        throw new IllegalArgumentException("rootView is Illegal");
    }
}

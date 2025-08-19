package com.ss.android.ugc.aweme.socialnotice.view.viewholder;

import X.AnonymousClass1164;
import X.C05AE;
import X.C08CP;
import X.C08CQ;
import X.C0G0D;
import X.C0XM0;
import X.C0XNL;
import X.C1035290cwG;
import X.C10X0;
import X.C110V;
import X.C1474605jB;
import X.C192188100p;
import X.C19303510Xe;
import X.C19303610Xf;
import X.C19315810an;
import X.C19320510bY;
import X.C19343610fH;
import X.C19362110iG;
import X.C19362210iH;
import X.C19391710n2;
import X.C19437410uP;
import X.C19437810uT;
import X.C19438710uc;
import X.C19440110uq;
import X.C194738110r;
import X.C19853212fH;
import X.C1B0H;
import X.C207520162h;
import X.C2242281Cil;
import X.C2249061Cth;
import X.C2264311DdC;
import X.C504120Jj5;
import X.C504170JjA;
import X.C556160Lkp;
import X.C819590Vyk;
import X.C845903Cc;
import X.C854750XYg;
import X.InterfaceC19303210Xb;
import X.InterfaceC19343410fF;
import X.InterfaceC19359610hr;
import X.InterfaceC19371510jm;
import X.InterfaceC19374710kI;
import X.InterfaceC19437710uS;
import X.InterfaceC19438010uV;
import X.ViewOnClickListenerC2242151CiY;
import Y.ACallableS428S0100000_41;
import Y.AObjectS175S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Vibrator;
import android.text.BidiFormatter;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.snackbar.RemoveFansSnackBarTitleSetting;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.ImUserRecommendLightInteractionExperiment;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.FollowNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.FollowNoticeDetail;
import com.ss.android.ugc.aweme.socialnotice.bean.FollowNoticeDetailTemplateValue;
import com.ss.android.ugc.aweme.socialnotice.expriment.FansNoticeCellDividerExperiment;
import com.ss.android.ugc.aweme.socialnotice.expriment.SocialNoticeLargeFontOptExp;
import com.ss.android.ugc.aweme.socialnotice.fans.FollowRequestPresenter;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.views.DmtGradientDrawableTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS214S1100000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class FansHolder extends ViewOnClickListenerC2242151CiY implements InterfaceC19359610hr, InterfaceC19343410fF {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy H0;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f12729J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy L0;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final FollowRequestPresenter f12730O;
    public FollowNotice P;
    public final float P0;
    public EntryLightInteractionConf Q;
    public boolean R;
    public BaseNotice S;
    public String T;
    public INoticeMobParams U;
    public List<String> V;
    public final Lazy V0;
    public String W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f12731X;

    /* renamed from: Y, reason: collision with root package name */
    public InterfaceC19438010uV f12732Y;
    public final boolean Z;
    public final Lazy b1;
    public final Lazy g1;
    public final View k;
    public final Map<String, Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final Set<String> f12733m;
    public final boolean n;
    public String o;
    public final C19437410uP p;
    public final Lazy p1;
    public final Map<Integer, Integer> q;
    public final RecyclerView r;
    public Function1<? super Integer, Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12734t;
    public boolean u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public final DmtTextView N2() {
        return (DmtTextView) this.y.getValue();
    }

    public final DmtGradientDrawableTextView O2() {
        return (DmtGradientDrawableTextView) this.f12729J.getValue();
    }

    public final ConstraintLayout P2() {
        return (ConstraintLayout) this.v.getValue();
    }

    public final View R2() {
        return (View) this.f12734t.getValue();
    }

    public final C08CQ T2() {
        return C08CP.LIZ(new ALambdaS922S0100000_38(this, 914));
    }

    public final void g3() {
        Task.call(new ACallableS428S0100000_41(this, 13), ThreadPoolHelper.getBackgroundExecutor());
    }

    public final User getUser() {
        FollowNotice followNotice = this.P;
        if (followNotice != null) {
            return followNotice.getUser();
        }
        return null;
    }

    public final String L2() {
        String str;
        HashMap<String, String> mobParams;
        BaseNotice baseNotice = this.S;
        if (baseNotice != null && (mobParams = baseNotice.getMobParams()) != null) {
            str = mobParams.get("is_from_shuren_follow_back_push");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            return "shuren_follow_back_push";
        }
        return "follow_button";
    }

    public final String S2() {
        return AnonymousClass1164.LIZIZ.LJIIIZ().LIZIZ(getUser(), "fans_notice");
    }

    public final void V2() {
        if (getAdapterPosition() < 0) {
            return;
        }
        AnonymousClass1164.LIZIZ.LJIJI().LJIJ(new C10X0(getUser(), S2(), "message_fans"));
    }

    public final int M2() {
        BaseNotice baseNotice;
        FollowNotice followNotice;
        BaseNotice baseNotice2;
        FollowNotice followNotice2;
        String str;
        if ((!this.Z || (baseNotice2 = this.S) == null || (followNotice2 = baseNotice2.getFollowNotice()) == null || (str = followNotice2.greetMsg) == null || str.length() == 0) && (baseNotice = this.S) != null && (followNotice = baseNotice.getFollowNotice()) != null && followNotice.getContentSource() > 0) {
            RelationService.INSTANCE.abService().LJJIFFI();
            return 3;
        }
        return 2;
    }

    public final void e3() {
        DuxTextView nameView;
        InterfaceC19371510jm interfaceC19371510jm;
        ConstraintLayout constraintLayoutP2 = P2();
        InterfaceC19374710kI interfaceC19374710kI = (InterfaceC19374710kI) this.g1.getValue();
        TextView tag = null;
        if (interfaceC19374710kI != null && (interfaceC19371510jm = (InterfaceC19371510jm) interfaceC19374710kI.view()) != null) {
            nameView = interfaceC19371510jm.getNameView();
        } else {
            nameView = null;
        }
        CharSequence charSequenceG2 = G2(nameView, "");
        InterfaceC19437710uS interfaceC19437710uS = (InterfaceC19437710uS) this.D.getValue();
        if (interfaceC19437710uS != null) {
            tag = interfaceC19437710uS.getTag();
        }
        C05AE.LIZ(constraintLayoutP2, G2(N2(), G2(tag, charSequenceG2)).toString());
    }

    @Override // X.InterfaceC19343410fF
    public final void de0() {
        String uid;
        int followStatus;
        User user;
        User user2;
        User user3;
        User user4;
        User user5;
        FollowNotice followNotice;
        User user6;
        FollowNotice followNotice2;
        User user7;
        User user8;
        User user9;
        if (this.f12730O.a == 2) {
            RelationLog.i("follow_request_log_fans", "doSthOnApproveSuccess");
            FollowNotice followNotice3 = this.P;
            int followerStatus = 0;
            if (followNotice3 != null && (user9 = followNotice3.getUser()) != null) {
                user9.setFollowerReqStatus(0);
            }
            FollowNotice followNotice4 = this.P;
            if (followNotice4 != null && (user8 = followNotice4.getUser()) != null) {
                user8.setFollowerStatus(1);
            }
            d3();
            FollowNotice followNotice5 = this.P;
            if (followNotice5 != null && (user5 = followNotice5.getUser()) != null && user5.getFollowStatus() == 1 && (followNotice = this.P) != null && (user6 = followNotice.getUser()) != null && user6.getFollowerStatus() == 1 && (followNotice2 = this.P) != null && (user7 = followNotice2.getUser()) != null) {
                user7.setFollowStatus(2);
            }
            FollowStatus followStatus2 = new FollowStatus();
            FollowNotice followNotice6 = this.P;
            Integer numValueOf = null;
            if (followNotice6 != null && (user4 = followNotice6.getUser()) != null) {
                uid = user4.getUid();
            } else {
                uid = null;
            }
            followStatus2.setUserId(uid);
            FollowNotice followNotice7 = this.P;
            if (followNotice7 != null && (user3 = followNotice7.getUser()) != null) {
                followStatus = user3.getFollowStatus();
            } else {
                followStatus = 0;
            }
            followStatus2.setFollowStatus(followStatus);
            FollowNotice followNotice8 = this.P;
            if (followNotice8 != null && (user2 = followNotice8.getUser()) != null) {
                followerStatus = user2.getFollowerStatus();
            }
            followStatus2.setFollowerStatus(followerStatus);
            FollowNotice followNotice9 = this.P;
            if (followNotice9 != null && (user = followNotice9.getUser()) != null) {
                numValueOf = Integer.valueOf(user.getFollowerReqStatus());
            }
            followStatus2.setFollowReqStatus(C0G0D.LJI(numValueOf));
            IUserService iUserService = C556160Lkp.LIZ;
            iUserService.LJJII(followStatus2);
            User user10 = getUser();
            if (user10 != null && TextUtils.equals(followStatus2.getUserId(), user10.getUid())) {
                Map<String, Boolean> map = this.l;
                String uid2 = user10.getUid();
                if (uid2 == null) {
                    uid2 = "";
                }
                map.put(uid2, Boolean.TRUE);
                iUserService.LJIJ(followStatus2.getFollowStatus(), user10);
            }
            b3();
            g3();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d3() {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder.d3():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.util.ArrayList] */
    public final void b3() {
        boolean z;
        final String strRelease;
        String content;
        final ?? EmptyList;
        String templateText;
        int i;
        int i2;
        String str;
        float f;
        DisplayMetrics displayMetrics;
        boolean z2;
        FollowNotice followNotice;
        String str2;
        FollowNotice followNotice2;
        FollowNoticeDetail followNoticeDetail;
        FollowNotice followNotice3;
        FollowNoticeDetail followNoticeDetail2;
        List<FollowNoticeDetailTemplateValue> templateValue;
        String value;
        FollowNotice followNotice4;
        Integer numValueOf;
        String strS2 = S2();
        final int i3 = 0;
        if (strS2 != null && !StringsKt__StringsKt.isBlank(strS2)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            DmtTextView dmtTextViewN2 = N2();
            dmtTextViewN2.setMaxLines(2);
            dmtTextViewN2.setText(strS2);
            dmtTextViewN2.setTextColor(AnonymousClass1164.LIZIZ.LJIJI().LJII());
            View view = (View) this.x.getValue();
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        User user = getUser();
        Long lValueOf = null;
        if (user != null) {
            BaseNotice baseNotice = this.S;
            if (baseNotice != null) {
                numValueOf = Integer.valueOf(baseNotice.getType());
            } else {
                numValueOf = null;
            }
            int iLJI = C0G0D.LJI(numValueOf);
            int followerStatus = user.getFollowerStatus();
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (iLJI == 98 && followerStatus == 0) {
                strRelease = context.getString(R.string.__res_0x7f113290);
            } else {
                strRelease = context.getString(R.string.__res_0x7f114000);
            }
        } else {
            strRelease = null;
        }
        BidiFormatter bidiFormatter = BidiFormatter.getInstance();
        BaseNotice baseNotice2 = this.S;
        if (baseNotice2 != null && (followNotice4 = baseNotice2.getFollowNotice()) != null) {
            content = followNotice4.getContent();
        } else {
            content = null;
        }
        String strUnicodeWrap = bidiFormatter.unicodeWrap(content);
        FragmentActivity fragmentActivity = this.p.LIZIZ;
        BaseNotice baseNotice3 = this.S;
        if (baseNotice3 != null) {
            lValueOf = Long.valueOf(baseNotice3.getCreateTime());
        }
        final String strLJ = C207520162h.LJ(C0G0D.LJII(lValueOf) * 1000, fragmentActivity);
        String str3 = "";
        if (strLJ == null) {
            strLJ = "";
        }
        BaseNotice baseNotice4 = this.S;
        if (baseNotice4 != null && (followNotice3 = baseNotice4.getFollowNotice()) != null && (followNoticeDetail2 = followNotice3.getFollowNoticeDetail()) != null && (templateValue = followNoticeDetail2.getTemplateValue()) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(templateValue, 10));
            for (FollowNoticeDetailTemplateValue followNoticeDetailTemplateValue : templateValue) {
                if (followNoticeDetailTemplateValue.getType() != 1 || (value = followNoticeDetailTemplateValue.getValue()) == null) {
                    value = "";
                }
                EmptyList.add(value);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        BaseNotice baseNotice5 = this.S;
        if (baseNotice5 == null || (followNotice2 = baseNotice5.getFollowNotice()) == null || (followNoticeDetail = followNotice2.getFollowNoticeDetail()) == null || (templateText = followNoticeDetail.getTemplateText()) == null) {
            templateText = "";
        }
        if (!TextUtils.isEmpty(strUnicodeWrap)) {
            strRelease = strUnicodeWrap;
        }
        if (!TextUtils.isEmpty(templateText)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(", ");
            sb.append(templateText);
            strRelease = StringBuilderCache.release(sb);
        }
        DmtTextView dmtTextViewN22 = N2();
        dmtTextViewN22.setMaxLines(M2());
        if (this.Z) {
            i = R.color.__res_0x7f060198;
        } else {
            i = R.color.TextPrimary;
        }
        dmtTextViewN22.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.k.getContext(), i));
        List listEmptyList = EmptyList;
        if (this.Z) {
            if (EmptyList == 0) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (strRelease == null) {
                strRelease = "";
            }
            try {
                String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
                Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
                str = String.format(strRelease, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.tex16", "fortemli", "java/lang/Exception", ProfileManager.VERSION);
                str = "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLJ);
            sb2.append("  ");
            sb2.append(str);
            N2().setText(StringBuilderCache.release(sb2));
            BaseNotice baseNotice6 = this.S;
            if (baseNotice6 != null && (followNotice = baseNotice6.getFollowNotice()) != null && (str2 = followNotice.greetMsg) != null) {
                str3 = str2;
            }
            TextView textView = (TextView) this.x.getValue();
            if (textView != null) {
                textView.setText(str3);
            }
            View view2 = (View) this.x.getValue();
            if (view2 != null) {
                if (str3.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ViewExtentionKt.LIZIZ(view2, z2);
            }
            if (str3.length() > 0) {
                f = 1;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 4;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            DmtTextView dmtTextViewN23 = N2();
            if (dmtTextViewN23 != null) {
                ViewExKt.LIZJ(iRoundToInt, dmtTextViewN23);
            }
            e3();
            return;
        }
        User user2 = getUser();
        if (user2 != null) {
            int followStatus = user2.getFollowStatus();
            int followerStatus2 = user2.getFollowerStatus() << 1;
            int followerReqStatus = user2.getFollowerReqStatus() << 2;
            int i4 = (user2.isBlock ? 1 : 0) << 3;
            int i5 = (user2.isBlocked() ? 1 : 0) << 4;
            if (user2.userNotSee == 1) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            int i6 = i2 << 5;
            if (user2.userNotShow == 2) {
                i3 = 1;
            }
            i3 = followStatus + followerStatus2 + followerReqStatus + i4 + i5 + i6 + (i3 << 6);
        }
        Integer num = this.q.get(Integer.valueOf(i3));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("this=");
        sb3.append(hashCode());
        sb3.append(", updateDescription: widthKey=");
        CharsKt.checkRadix(2);
        String string = Integer.toString(i3, 2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb3.append(string);
        sb3.append(", width=");
        sb3.append(num);
        C19437810uT.LIZ(StringBuilderCache.release(sb3));
        if (num != null) {
            f3(num.intValue(), this, strLJ, strRelease, EmptyList);
        } else {
            TimonTransmit.android_view_View_post(N2(), new Runnable() { // from class: X.10uO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int measuredWidth = this.N2().getMeasuredWidth();
                    this.q.put(Integer.valueOf(i3), Integer.valueOf(measuredWidth));
                    FansHolder.f3(measuredWidth, this, strLJ, strRelease, EmptyList);
                }
            });
        }
    }

    public static void a3(DmtGradientDrawableTextView dmtGradientDrawableTextView) {
        dmtGradientDrawableTextView.setPadding(0, 0, 0, 0);
        dmtGradientDrawableTextView.setGravity(17);
        dmtGradientDrawableTextView.setCompoundDrawables(null, null, null, null);
    }

    public static void Z2(DmtGradientDrawableTextView dmtGradientDrawableTextView) {
        if (TiktokSkinHelper.isNightMode()) {
            dmtGradientDrawableTextView.setBackgroundResource(R.drawable.__res_0x7f0808e4);
        } else {
            dmtGradientDrawableTextView.setBackgroundResource(R.drawable.__res_0x7f0808e5);
        }
    }

    @Override // X.ViewOnClickListenerC2242151CiY, android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            I2(this, view);
        } else {
            OperateMonitor.onClick(view, FansHolder.class.getName());
            I2(this, view);
        }
    }

    @Override // X.InterfaceC19343410fF
    public final void J60(Exception exc) {
        ApiException apiException;
        String nid;
        RelationLog.i("follow_request_log_fans", "followRequestPresenter actionFail");
        C819590Vyk.LJFF(this.itemView.getContext(), exc, R.string.__res_0x7f110b41);
        if ((exc instanceof ApiServerException) && (apiException = (ApiException) exc) != null && apiException.getErrorCode() == 3078) {
            BaseNotice baseNotice = this.S;
            if (baseNotice == null || (nid = baseNotice.getNid()) == null) {
                nid = "";
            }
            EventBusWrapper.post(new C110V(nid));
        }
    }

    @Override // X.InterfaceC19359610hr
    public final void onFollowFail(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doSthOnFollowFail, followTriggerWay=");
        sb.append(0);
        RelationLog.i("follow_request_log_fans", StringBuilderCache.release(sb));
        User user = getUser();
        if (user != null) {
            J2(user.getFollowStatus(), user.getFollowerStatus());
        }
        C819590Vyk.LJFF(this.itemView.getContext(), e, R.string.__res_0x7f110b41);
    }

    @Override // X.ViewOnClickListenerC2242151CiY
    public final void A2(boolean z) {
        super.A2(z);
        if (!ABManager.getInstance().getBooleanValue(true, "fans_detail_debug_mode", 31744, false) && z) {
            if (!this.u) {
                R2().setVisibility(8);
                C194738110r.LIZIZ(P2(), ((Boolean) this.G.getValue()).booleanValue());
                this.u = true;
                return;
            }
            return;
        }
        R2().setVisibility(0);
        if (!this.p.LIZJ.LIZ) {
            return;
        }
        C194738110r.LIZ(P2());
    }

    public final void U2(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "message");
        eventMapBuilderNewBuilder.appendParam("enter_method", "relation_list_page");
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        User user = getUser();
        if (user != null) {
            eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
            eventMapBuilderNewBuilder.appendParam("relation_tag", C1035290cwG.LIZ(user));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("reply_friend_im", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder", "com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder", "logEvent", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c3(com.ss.android.ugc.aweme.views.DmtGradientDrawableTextView r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.ILightInteractionService r2 = r0.getInteractionService()
            com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf r1 = r6.Q
            int r0 = r7.getLineHeight()
            java.lang.CharSequence r5 = r2.LJIIIZ(r1, r0)
            int r0 = r5.length()
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.ILightInteractionService r2 = r0.getInteractionService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.getUser()
            if (r0 == 0) goto Led
            java.lang.String r1 = r0.getUid()
        L2c:
            java.lang.String r0 = "fans_list"
            boolean r0 = r2.LJII(r0, r1)
            if (r0 != 0) goto L52
            kotlin.Lazy r0 = r6.L0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Le9
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto Le9
            boolean r0 = r0.isBusinessAccount()
            if (r0 != r4) goto Le9
        L52:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131851974(0x7f117ac6, float:1.9337554E38)
            java.lang.String r5 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            r6.R = r3
        L6a:
            boolean r0 = r6.R
            if (r0 == 0) goto Lf0
            X.10uV r0 = r6.f12732Y
            if (r0 != 0) goto Lcf
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.10uQ r4 = r0.lightInteractionService()
            X.10uM r2 = new X.10uM
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.getUser()
            r2.<init>(r7, r0)
            r0 = 16
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            r5 = 2
            float r0 = android.util.TypedValue.applyDimension(r5, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r2.LIZJ = r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r5, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r2.LIZLLL = r0
            int r0 = X.C00ES.LIZ
            r2.LJII = r0
            if (r0 != 0) goto Ld7
            r0 = 0
        Lb0:
            r2.LJ = r0
            int r0 = r2.LJII
            if (r0 != 0) goto Lc7
            float r1 = (float) r5
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r5, r1, r0)
            int r3 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
        Lc7:
            r2.LJFF = r3
            com.ss.android.ugc.aweme.bizlogic.lightinteraction.RemoteImageSpanLoader r0 = r4.LIZLLL(r2)
            r6.f12732Y = r0
        Lcf:
            X.10uV r0 = r6.f12732Y
            if (r0 == 0) goto Ld6
            r0.LIZIZ()
        Ld6:
            return
        Ld7:
            float r1 = (float) r5
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r5, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto Lb0
        Le9:
            r6.R = r4
            goto L6a
        Led:
            r1 = 0
            goto L2c
        Lf0:
            r7.setText(r5)
            X.10uV r0 = r6.f12732Y
            if (r0 == 0) goto Lfa
            r0.LIZ()
        Lfa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder.c3(com.ss.android.ugc.aweme.views.DmtGradientDrawableTextView):void");
    }

    @Override // X.InterfaceC19359610hr
    public final void onFollowSuccess(FollowStatus followStatus) {
        User user;
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doSthOnFollowSuccess, followTriggerWay=");
        sb.append(0);
        RelationLog.i("follow_request_log_fans", StringBuilderCache.release(sb));
        User user2 = getUser();
        if (user2 != null) {
            if (TextUtils.equals(followStatus.getUserId(), user2.getUid())) {
                Map<String, Boolean> map = this.l;
                String uid = user2.getUid();
                if (uid == null) {
                    uid = "";
                }
                map.put(uid, Boolean.TRUE);
                FollowNotice followNotice = this.P;
                if (followNotice != null && (user = followNotice.getUser()) != null) {
                    user.setFollowStatus(followStatus.getFollowStatus());
                }
                C556160Lkp.LIZ.LJIJ(followStatus.getFollowStatus(), user2);
            }
            RelationService relationService = RelationService.INSTANCE;
            if (relationService.followService().LIZLLL()) {
                RelationLog.i("follow_request_log_fans", "hasOtherDialog showing, skip show GuideContactToEditRemark");
                return;
            }
            if (this.p.LIZIZ.isFinishing()) {
                return;
            }
            InterfaceC19303210Xb guideEditRemarkNameManager = relationService.getGuideEditRemarkNameManager();
            C19303510Xe c19303510Xe = new C19303510Xe();
            c19303510Xe.LIZ = user2;
            c19303510Xe.LIZIZ = followStatus;
            c19303510Xe.LIZLLL = "fans_notice";
            if (!guideEditRemarkNameManager.LIZ(new C19303610Xf(c19303510Xe))) {
                return;
            }
            C0XM0 c0xm0SocialProfileService = relationService.socialProfileService();
            RemarkEditDialogConfig.Builder builder = new RemarkEditDialogConfig.Builder();
            builder.LIZ = user2;
            builder.LIZLLL = true;
            AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(710);
            Intrinsics.checkNotNullParameter(aFLambdaS396S0000000_38, "<set-?>");
            builder.LJ = aFLambdaS396S0000000_38;
            builder.LIZJ = C19343610fH.LIZIZ.LJIILJJIL().LIZIZ(followStatus.getMobileKey());
            RemarkEditDialogConfig remarkEditDialogConfigLIZ = builder.LIZ();
            C854750XYg c854750XYg = new C854750XYg();
            c854750XYg.LIZ = "message_fans";
            c0xm0SocialProfileService.LIZIZ(remarkEditDialogConfigLIZ, c854750XYg.LIZ());
        }
    }

    public final CharSequence G2(TextView textView, CharSequence charSequence) {
        CharSequence text;
        if (textView != null && textView.getVisibility() == 0 && (text = textView.getText()) != null && !StringsKt__StringsKt.isBlank(text)) {
            if (StringsKt__StringsKt.isBlank(charSequence)) {
                return text;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) charSequence);
            sb.append(',');
            sb.append((Object) text);
            return StringBuilderCache.release(sb);
        }
        return charSequence;
    }

    public final void H2(User user, String str) {
        String uid;
        String uid2;
        String from;
        User user2;
        User user3;
        FollowRequestPresenter followRequestPresenter = this.f12730O;
        Object[] objArr = new Object[3];
        objArr[0] = 2;
        FollowNotice followNotice = this.P;
        String fromPre = null;
        if (followNotice == null || (user3 = followNotice.getUser()) == null || (uid = user3.getUid()) == null) {
            uid = "";
        }
        objArr[1] = uid;
        objArr[2] = 2;
        followRequestPresenter.sendRequest(objArr);
        if (user != null && C19315810an.LJ(user)) {
            Object value = this.H0.getValue();
            ViewGroup viewGroup = (ViewGroup) this.K.getValue();
            value.getClass();
            if (viewGroup != null) {
                viewGroup.getChildCount();
            }
        }
        FollowNotice followNotice2 = this.P;
        if (followNotice2 != null && (user2 = followNotice2.getUser()) != null) {
            uid2 = user2.getUid();
        } else {
            uid2 = null;
        }
        String str2 = this.o;
        String str3 = (String) this.F.getValue();
        FollowNotice followNotice3 = this.P;
        if (followNotice3 != null) {
            from = followNotice3.getFrom();
        } else {
            from = null;
        }
        FollowNotice followNotice4 = this.P;
        if (followNotice4 != null) {
            fromPre = followNotice4.getFromPre();
        }
        C2242281Cil.LJFF(2, "message_fans", uid2, str2, str3, str, from, fromPre, null, 256);
    }

    public final void W2(String str, C845903Cc c845903Cc) {
        User user;
        if (c845903Cc == null || (user = getUser()) == null || !Intrinsics.areEqual(user.getUid(), c845903Cc.LIZ)) {
            return;
        }
        if (Intrinsics.areEqual(str, "not_see_daily")) {
            C192188100p.LIZIZ(user, 2, c845903Cc.LIZIZ);
        } else if (!Intrinsics.areEqual(str, "not_show_daily")) {
            return;
        } else {
            C192188100p.LIZIZ(user, 1, c845903Cc.LIZIZ);
        }
        if (!Intrinsics.areEqual(N2().getText(), S2())) {
            V2();
        }
        b3();
        e3();
    }

    public final void Y2(User user, String str) {
        User user2;
        if (user == null || (user2 = getUser()) == null || !Intrinsics.areEqual(user2.getUid(), user.getUid())) {
            return;
        }
        if (Intrinsics.areEqual(str, "user_not_see")) {
            user2.userNotSee = user.userNotSee;
        } else if (!Intrinsics.areEqual(str, "user_not_show")) {
            return;
        } else {
            user2.userNotShow = user.userNotShow;
        }
        if (!Intrinsics.areEqual(N2().getText(), S2())) {
            V2();
        }
        b3();
        e3();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void K2(final com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder r8, final android.view.View r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder.K2(com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder, android.view.View):void");
    }

    public final void J2(int i, int i2) {
        int i3;
        User user;
        DmtGradientDrawableTextView dmtGradientDrawableTextViewO2 = O2();
        String string = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 4) {
                        a3(dmtGradientDrawableTextViewO2);
                        dmtGradientDrawableTextViewO2.setText(AppContextManager.INSTANCE.getApplicationContext().getResources().getText(R.string.__res_0x7f113291));
                        Z2(dmtGradientDrawableTextViewO2);
                        dmtGradientDrawableTextViewO2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.TextPrimary));
                        CharSequence text = dmtGradientDrawableTextViewO2.getText();
                        if (text != null) {
                            string = text.toString();
                        }
                        C1474605jB.LIZJ(dmtGradientDrawableTextViewO2, string);
                        InterfaceC19438010uV interfaceC19438010uV = this.f12732Y;
                        if (interfaceC19438010uV != null) {
                            interfaceC19438010uV.LIZ();
                        }
                    }
                } else {
                    a3(dmtGradientDrawableTextViewO2);
                    if (this.Q != null && ImUserRecommendLightInteractionExperiment.LIZLLL) {
                        c3(dmtGradientDrawableTextViewO2);
                        U2("show");
                    } else {
                        dmtGradientDrawableTextViewO2.setText(AppContextManager.INSTANCE.getApplicationContext().getResources().getText(R.string.__res_0x7f1125b7));
                    }
                    Z2(dmtGradientDrawableTextViewO2);
                    dmtGradientDrawableTextViewO2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.TextPrimary));
                    CharSequence text2 = dmtGradientDrawableTextViewO2.getText();
                    if (text2 != null) {
                        string = text2.toString();
                    }
                    C1474605jB.LIZJ(dmtGradientDrawableTextViewO2, string);
                }
            } else {
                a3(dmtGradientDrawableTextViewO2);
                dmtGradientDrawableTextViewO2.setText(AppContextManager.INSTANCE.getApplicationContext().getResources().getText(R.string.__res_0x7f1132a2));
                Z2(dmtGradientDrawableTextViewO2);
                dmtGradientDrawableTextViewO2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.TextPrimary));
                CharSequence text3 = dmtGradientDrawableTextViewO2.getText();
                if (text3 != null) {
                    string = text3.toString();
                }
                C1474605jB.LIZJ(dmtGradientDrawableTextViewO2, string);
                InterfaceC19438010uV interfaceC19438010uV2 = this.f12732Y;
                if (interfaceC19438010uV2 != null) {
                    interfaceC19438010uV2.LIZ();
                }
            }
        } else {
            if (i2 == 1 && RelationService.INSTANCE.abService().LJIIIZ()) {
                i3 = R.string.__res_0x7f113150;
            } else {
                i3 = R.string.__res_0x7f11314f;
            }
            dmtGradientDrawableTextViewO2.setText(AppContextManager.INSTANCE.getApplicationContext().getResources().getText(i3));
            a3(dmtGradientDrawableTextViewO2);
            dmtGradientDrawableTextViewO2.setBackgroundResource(R.drawable.__res_0x7f0808ed);
            dmtGradientDrawableTextViewO2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.ConstTextInverse));
            CharSequence text4 = dmtGradientDrawableTextViewO2.getText();
            if (text4 != null) {
                string = text4.toString();
            }
            C1474605jB.LIZJ(dmtGradientDrawableTextViewO2, string);
            InterfaceC19438010uV interfaceC19438010uV3 = this.f12732Y;
            if (interfaceC19438010uV3 != null) {
                interfaceC19438010uV3.LIZ();
            }
        }
        FollowNotice followNotice = this.P;
        if (followNotice != null && (user = followNotice.getUser()) != null) {
            user.setFollowStatus(i);
        }
    }

    public static void I2(FansHolder fansHolder, View v) throws JSONException, Resources.NotFoundException {
        boolean z;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        User user;
        User user2;
        int i;
        User user3;
        User user4;
        RelationDynamicLabel relationLabel;
        User user5;
        User user6;
        String from;
        String fromPre;
        int i2;
        Intent intent;
        FollowNotice followNotice;
        FollowNotice followNotice2;
        FollowNotice followNotice3;
        fansHolder.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!fansHolder.z2() && !NoDoubleClickUtils.LIZ(fansHolder.r, 500L)) {
            int adapterPosition = fansHolder.getAdapterPosition();
            if (fansHolder.R2().getVisibility() == 8) {
                z = true;
            } else {
                z = false;
            }
            C19853212fH c19853212fH = NoticeMobParams.Companion;
            INoticeMobParams iNoticeMobParams = fansHolder.U;
            c19853212fH.getClass();
            fansHolder.u2(adapterPosition, z, "", false, C19853212fH.LIZ(iNoticeMobParams).setActionType("click").setAccountType("fans"), false);
            super.onClick(v);
            if (fansHolder.s2()) {
                Context context = v.getContext();
                if (context != null) {
                    DmtToast.makeNeutralToast(context, fansHolder.e).show();
                }
            } else {
                String stringExtra = fansHolder.p.LIZIZ.getIntent().getStringExtra("push_id");
                int id = v.getId();
                User user7 = null;
                String nid = null;
                secUid = null;
                String secUid = null;
                uid = null;
                String uid = null;
                User user8 = null;
                if (id == R.id.k46) {
                    FollowNotice followNotice4 = fansHolder.P;
                    if (followNotice4 != null && (user6 = followNotice4.getUser()) != null) {
                        FragmentActivity fragmentActivity = fansHolder.p.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("aweme://user/profile/");
                        sb.append(user6.getUid());
                        C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
                        c1b0h.LIZIZ("enter_from", "message_fans");
                        c1b0h.LIZIZ("sec_user_id", user6.getSecUid());
                        c1b0h.LIZIZ("previous_page", fansHolder.o);
                        BaseNotice baseNotice = fansHolder.S;
                        if (baseNotice != null && (followNotice3 = baseNotice.getFollowNotice()) != null) {
                            from = followNotice3.getFrom();
                        } else {
                            from = null;
                        }
                        c1b0h.LIZIZ("message_fans_from", from);
                        BaseNotice baseNotice2 = fansHolder.S;
                        if (baseNotice2 != null && (followNotice2 = baseNotice2.getFollowNotice()) != null) {
                            fromPre = followNotice2.getFromPre();
                        } else {
                            fromPre = null;
                        }
                        c1b0h.LIZIZ("message_fans_from_pre", fromPre);
                        c1b0h.LIZIZ("extra_previous_page_position", "other_places");
                        c1b0h.LIZIZ("enter_method", fansHolder.L2());
                        c1b0h.LIZ(1, "need_track_compare_recommend_reason");
                        c1b0h.LIZIZ("previous_recommend_reason", C19391710n2.LIZIZ.LJJIIJ(user6));
                        c1b0h.LIZIZ("recommend_from_type", "card");
                        c1b0h.LIZ(2, "extra_follow_from_familiar_path");
                        BaseNotice baseNotice3 = fansHolder.S;
                        if (baseNotice3 != null && (followNotice = baseNotice3.getFollowNotice()) != null && followNotice.getContentSource() > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        c1b0h.LIZ(i2, "follow_post");
                        BaseNotice baseNotice4 = fansHolder.S;
                        if (baseNotice4 != null && baseNotice4.getType() == 98) {
                            BaseNotice baseNotice5 = fansHolder.S;
                            if (baseNotice5 != null) {
                                nid = baseNotice5.getNid();
                            }
                            c1b0h.LIZIZ("notice_id", nid);
                            c1b0h.LIZ(fansHolder.getLayoutPosition(), "notice_position");
                        }
                        C2249061Cth.LIZLLL();
                        C2249061Cth.LJFF.LJII(fragmentActivity, c1b0h.LIZJ(), new ALambdaS911S0100000_27((Activity) fragmentActivity, 75));
                        fansHolder.t2(user6, "fans", fansHolder.T, fansHolder.o, "click_message", null);
                        FragmentActivity fragmentActivity2 = fansHolder.p.LIZIZ;
                        if ((fragmentActivity2 instanceof Activity) && (intent = fragmentActivity2.getIntent()) != null) {
                            String stringExtra2 = intent.getStringExtra("rule_id");
                            if (!TextUtils.isEmpty(stringExtra2)) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("rule_id", stringExtra2);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail_backup_from_push", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.viewholder.BaseInterActiveNotificationHolder", "com.ss.android.ugc.aweme.socialnotice.view.viewholder.BaseInterActiveNotificationHolder", "logNotificationActionFromPush", "(Landroid/content/Context;)V", "0");
                            }
                        }
                    }
                } else if (id == R.id.jbj) {
                    K2(fansHolder, v);
                } else if (id == R.id.k2x) {
                    FollowNotice followNotice5 = fansHolder.P;
                    if (followNotice5 != null && (relationLabel = followNotice5.getRelationLabel()) != null && !TextUtils.isEmpty(relationLabel.getUserId())) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("aweme://user/profile/");
                        sb2.append(relationLabel.getUserId());
                        C1B0H c1b0h2 = new C1B0H(StringBuilderCache.release(sb2));
                        FollowNotice followNotice6 = fansHolder.P;
                        if (followNotice6 != null && (user5 = followNotice6.getUser()) != null) {
                            secUid = user5.getSecUid();
                        }
                        c1b0h2.LIZIZ("sec_user_id", secUid);
                        c1b0h2.LIZIZ("enter_from", "like_banner");
                        c1b0h2.LIZJ();
                    }
                } else if (id == R.id.mdx) {
                    C2264311DdC c2264311DdC = C2264311DdC.LIZIZ;
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) fansHolder.M.getValue();
                    Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    C19362210iH c19362210iH = new C19362210iH((String) RemoveFansSnackBarTitleSetting.LIZ.getValue(), null);
                    FollowNotice followNotice7 = fansHolder.P;
                    if (followNotice7 != null && (user4 = followNotice7.getUser()) != null) {
                        uid = user4.getUid();
                    }
                    FollowNotice followNotice8 = fansHolder.P;
                    if (followNotice8 != null && (user3 = followNotice8.getUser()) != null && user3.isSecret()) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    c2264311DdC.LJII(new C19362110iG(lifecycleOwner, c19362210iH, new C19440110uq(i, "remove_fans_toast", "message_fans", uid, (String) null, 48), new ALambdaS922S0100000_38(fansHolder, 915), (FansHolder$refuse$2) new Function4<Integer, String, Object, List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder$refuse$2
                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Object obj, List<? extends String> list) {
                            num.intValue();
                            EventBusWrapper.post(new C504120Jj5());
                            EventBusWrapper.post(new C504170JjA(str, obj, list));
                            return Unit.INSTANCE;
                        }
                    }, new ALambdaS214S1100000_38(fansHolder, stringExtra, 5), new C19320510bY(Integer.valueOf(fansHolder.getLayoutPosition()), fansHolder.S, fansHolder.W, fansHolder.V))).LIZ();
                    try {
                        Object systemService = fansHolder.p.LIZIZ.getSystemService("vibrator");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                        ((Vibrator) systemService).vibrate(25L);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.vie.fan6", "vib", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log("FansHolder", e.getStackTrace().toString());
                    }
                } else if (id == R.id.l9r) {
                    v.getContext();
                    FollowNotice followNotice9 = fansHolder.P;
                    if (followNotice9 != null) {
                        user8 = followNotice9.getUser();
                    }
                    fansHolder.H2(user8, stringExtra);
                } else if (id == R.id.l_3) {
                    BaseNotice baseNotice6 = fansHolder.S;
                    if (baseNotice6 != null) {
                        numValueOf = Integer.valueOf(baseNotice6.getType());
                    } else {
                        numValueOf = null;
                    }
                    int iLJI = C0G0D.LJI(numValueOf);
                    FollowNotice followNotice10 = fansHolder.P;
                    if (followNotice10 != null && (user2 = followNotice10.getUser()) != null) {
                        numValueOf2 = Integer.valueOf(user2.getFollowerReqStatus());
                    } else {
                        numValueOf2 = null;
                    }
                    int iLJI2 = C0G0D.LJI(numValueOf2);
                    FollowNotice followNotice11 = fansHolder.P;
                    if (followNotice11 != null && (user = followNotice11.getUser()) != null) {
                        numValueOf3 = Integer.valueOf(user.getFollowerStatus());
                    } else {
                        numValueOf3 = null;
                    }
                    int iLJI3 = C0G0D.LJI(numValueOf3);
                    if (iLJI == 98 && iLJI2 == 1 && iLJI3 == 0) {
                        v.getContext();
                        FollowNotice followNotice12 = fansHolder.P;
                        if (followNotice12 != null) {
                            user7 = followNotice12.getUser();
                        }
                        fansHolder.H2(user7, stringExtra);
                    } else {
                        K2(fansHolder, v);
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + fansHolder.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.soc.v.vie.fan6", "com_ss_android_ugc_aweme_socialnotice_view_viewholder_FansHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x02a2  */
    @Override // X.ViewOnClickListenerC2242151CiY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r19, boolean r20, com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams r21) {
        /*
            Method dump skipped, instructions count: 862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder.h2(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, boolean, com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098 A[LOOP:0: B:37:0x0096->B:38:0x0098, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f3(int r19, com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder r20, java.lang.String r21, java.lang.String r22, java.util.List r23) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder.f3(int, com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansHolder, java.lang.String, java.lang.String, java.util.List):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FansHolder(View view, Map mFollowClickMap, Set mShownAskViewUserSet, boolean z, String mPreviousPage, C19437410uP param, Map descriptionViewWidthMap, RecyclerView recyclerView, C19438710uc mActionHelper) {
        float f;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view2;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mFollowClickMap, "mFollowClickMap");
        Intrinsics.checkNotNullParameter(mShownAskViewUserSet, "mShownAskViewUserSet");
        Intrinsics.checkNotNullParameter(mPreviousPage, "mPreviousPage");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(descriptionViewWidthMap, "descriptionViewWidthMap");
        Intrinsics.checkNotNullParameter(mActionHelper, "mActionHelper");
        this.k = view;
        this.l = mFollowClickMap;
        this.f12733m = mShownAskViewUserSet;
        this.n = z;
        this.o = mPreviousPage;
        this.p = param;
        this.q = descriptionViewWidthMap;
        this.r = recyclerView;
        this.f12734t = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 825));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 823));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 824));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 829));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 813));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 814));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 812));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ojh);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(714));
        this.B = lazy;
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 811));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 831));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 819));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 820));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 810));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 826));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 816));
        this.f12729J = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 817));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 815));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 822));
        this.L = lazy2;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.M = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 821));
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 818));
        this.f12730O = new FollowRequestPresenter();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        }
        this.R = true;
        this.T = "";
        this.f12731X = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(456));
        boolean zLIZJ = C19391710n2.LIZIZ.LJIIIIZZ().LIZJ();
        this.Z = zLIZJ;
        this.H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 809));
        this.L0 = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(713));
        if (zLIZJ) {
            f = 12.0f;
        } else {
            f = 10.0f;
        }
        this.P0 = f;
        int iRoundToInt = 0;
        if (((Boolean) FansNoticeCellDividerExperiment.LIZ.getValue()).booleanValue()) {
            View view3 = (View) lazy2.getValue();
            if (view3 != null) {
                view3.setVisibility(0);
            }
            if (SocialNoticeLargeFontOptExp.LIZ() && (view2 = (View) lazy2.getValue()) != null) {
                ViewExtensionFunctionsKt.updateLayoutSize(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view2);
            }
            View view4 = (View) lazy2.getValue();
            if (view4 != null) {
                ViewExtensionFunctionsKt.setMarginCompat(view4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 85, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) (f - 0.5d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(O2(), this);
        if (zLIZJ) {
            N2().setTextSize(2, 13.0f);
            N2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060198));
        } else {
            N2().setTextSize(2, 14.0f);
        }
        ViewGroup.LayoutParams layoutParams = R2().getLayoutParams();
        layoutParams.width = UnitUtils.dp2px(8.0d);
        layoutParams.height = UnitUtils.dp2px(8.0d);
        R2().setTranslationX(0.0f);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams2.leftMargin = UnitUtils.dp2px(4.0d);
            marginLayoutParams2.setMarginStart(UnitUtils.dp2px(4.0d));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(R2(), layoutParams);
        ViewGroup.LayoutParams layoutParams2 = O2().getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            if (((Boolean) lazy.getValue()).booleanValue()) {
                if (zLIZJ) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            marginLayoutParams.setMarginStart(iRoundToInt);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(O2(), marginLayoutParams);
        }
        ViewExtensionFunctionsKt.setMargin(N2(), -1, -1, 0, -1);
        F2(R2());
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(T2(), new AObjectS175S0100000_38(this, 228));
        iUserService.LJIIZILJ(T2(), new AObjectS175S0100000_38(this, 229));
        iUserService.LJIJI(T2(), new AObjectS175S0100000_38(this, 230));
        iUserService.LJJIZ(T2(), new AObjectS175S0100000_38(this, 231));
        iUserService.LJ(T2(), new AObjectS175S0100000_38(this, 232));
        iUserService.LJJIL(T2(), new AObjectS175S0100000_38(this, 233));
        iUserService.LJIIJ(T2(), new AObjectS175S0100000_38(this, 234));
        EventBusWrapper.safeRegisterOnCreate(this, param.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
        this.V0 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 830));
        this.b1 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 808));
        this.g1 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 827));
        this.p1 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 828));
    }
}

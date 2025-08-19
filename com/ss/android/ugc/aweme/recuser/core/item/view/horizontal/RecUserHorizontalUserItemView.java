package com.ss.android.ugc.aweme.recuser.core.item.view.horizontal;

import X.C0LNW;
import X.C0XNL;
import X.C100K;
import X.C112J;
import X.C112K;
import X.C19302610Wv;
import X.C19315810an;
import X.C19320510bY;
import X.C19323110by;
import X.C19345410fZ;
import X.C19358710hi;
import X.C19358810hj;
import X.C19362110iG;
import X.C19362210iH;
import X.C19363210iR;
import X.C19391710n2;
import X.C19471010zp;
import X.C19512111Fk;
import X.C1FIV;
import X.C556160Lkp;
import X.C817760Vvn;
import X.C818920Vxf;
import X.C819590Vyk;
import X.C939730aS8;
import X.InterfaceC192314105l;
import X.InterfaceC19302810Wx;
import X.InterfaceC19319110bK;
import X.InterfaceC19319610bP;
import X.InterfaceC19359610hr;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditViewV2;
import com.ss.android.ugc.aweme.common.follow.FollowUserButtonTextConfig;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView;
import com.ss.android.ugc.aweme.recuser.core.popview.HorizontalRecUserFollowPopViewTrigger;
import com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.FontStyleStruct;
import com.ss.ugc.aweme.RecommendReasonData;
import com.ss.ugc.aweme.RecommendReasonStylePositionStruct;
import com.ss.ugc.aweme.RecommendReasonStyleStruct;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecUserHorizontalUserItemView extends AbsRecUserItemView<RecUserUser> implements View.OnClickListener, InterfaceC19359610hr {
    public final boolean A;
    public C19362110iG B;
    public final Lazy e;
    public final View f;
    public final View g;
    public final AvatarImageWithVerify h;
    public final LiveCircleView i;
    public C1FIV j;
    public final ImageView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final RemarkEditViewV2 f11946m;
    public final TextView n;
    public final TextView o;
    public final Lazy p;
    public final C19323110by q;
    public RecUserUser r;
    public final InterfaceC19319110bK s;

    /* renamed from: t, reason: collision with root package name */
    public final RelationItemViewMobParams f11947t;
    public final Lazy u;
    public final Map<String, Boolean> v;
    public final int w;
    public final String x;
    public final String y;
    public final String z;

    private final FollowUserButtonTextConfig getMFollowButtonTextConfig() {
        return (FollowUserButtonTextConfig) this.p.getValue();
    }

    private final InterfaceC192314105l getMHorizontalListView() {
        return (InterfaceC192314105l) this.e.getValue();
    }

    private final InterfaceC19319610bP getMMobHelper() {
        return (InterfaceC19319610bP) this.u.getValue();
    }

    public final RecUserViewModel getRecUserViewModel() {
        return (RecUserViewModel) this.q.getValue();
    }

    private final CharSequence getDoubleFollowedText() {
        FollowUserButtonTextConfig mFollowButtonTextConfig = getMFollowButtonTextConfig();
        if (mFollowButtonTextConfig != null && mFollowButtonTextConfig.getDoubleFollowedText() != null) {
            FollowUserButtonTextConfig mFollowButtonTextConfig2 = getMFollowButtonTextConfig();
            if (mFollowButtonTextConfig2 == null) {
                return null;
            }
            return mFollowButtonTextConfig2.getDoubleFollowedText();
        }
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        Resources resources = context.getResources();
        if (resources == null) {
            return null;
        }
        return resources.getString(R.string.__res_0x7f1125b7);
    }

    private final CharSequence getFollowBackText() {
        FollowUserButtonTextConfig mFollowButtonTextConfig = getMFollowButtonTextConfig();
        if (mFollowButtonTextConfig != null && mFollowButtonTextConfig.getFollowBackText() != null) {
            FollowUserButtonTextConfig mFollowButtonTextConfig2 = getMFollowButtonTextConfig();
            if (mFollowButtonTextConfig2 == null) {
                return null;
            }
            return mFollowButtonTextConfig2.getFollowBackText();
        }
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        Resources resources = context.getResources();
        if (resources == null) {
            return null;
        }
        return resources.getText(R.string.__res_0x7f113150);
    }

    private final CharSequence getFollowText() {
        FollowUserButtonTextConfig mFollowButtonTextConfig = getMFollowButtonTextConfig();
        if (mFollowButtonTextConfig != null && mFollowButtonTextConfig.getFollowText() != null) {
            FollowUserButtonTextConfig mFollowButtonTextConfig2 = getMFollowButtonTextConfig();
            if (mFollowButtonTextConfig2 == null) {
                return null;
            }
            return mFollowButtonTextConfig2.getFollowText();
        }
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        Resources resources = context.getResources();
        if (resources == null) {
            return null;
        }
        return resources.getText(R.string.__res_0x7f11314f);
    }

    private final CharSequence getFollowedText() {
        FollowUserButtonTextConfig mFollowButtonTextConfig = getMFollowButtonTextConfig();
        if (mFollowButtonTextConfig != null && mFollowButtonTextConfig.getFollowedText() != null) {
            FollowUserButtonTextConfig mFollowButtonTextConfig2 = getMFollowButtonTextConfig();
            if (mFollowButtonTextConfig2 == null) {
                return null;
            }
            return mFollowButtonTextConfig2.getFollowedText();
        }
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        Resources resources = context.getResources();
        if (resources == null) {
            return null;
        }
        return resources.getString(R.string.__res_0x7f1132a2);
    }

    private final CharSequence getRequestedText() {
        FollowUserButtonTextConfig mFollowButtonTextConfig = getMFollowButtonTextConfig();
        if (mFollowButtonTextConfig != null && mFollowButtonTextConfig.getRequestedText() != null) {
            FollowUserButtonTextConfig mFollowButtonTextConfig2 = getMFollowButtonTextConfig();
            if (mFollowButtonTextConfig2 == null) {
                return null;
            }
            return mFollowButtonTextConfig2.getRequestedText();
        }
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        Resources resources = context.getResources();
        if (resources == null) {
            return null;
        }
        return resources.getString(R.string.__res_0x7f113291);
    }

    public final void LIZLLL() {
        RecUserUser recUserUser = this.r;
        if (recUserUser != null) {
            if (C19315810an.LIZIZ(recUserUser)) {
                Map<String, Boolean> map = this.v;
                String uid = recUserUser.getUid();
                if (uid == null) {
                    uid = "";
                }
                map.put(uid, Boolean.TRUE);
            }
            RemarkEditViewV2 remarkEditViewV2 = this.f11946m;
            if (remarkEditViewV2 != null) {
                remarkEditViewV2.LIZ(recUserUser);
            }
        }
    }

    public final void LJIIJJI() throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        TextView textView = this.o;
        if (textView != null) {
            textView.setText("查看主页");
        }
        TextView textView2 = this.o;
        if (textView2 != null) {
            Resources resources = getResources();
            if (resources != null) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.TextPrimary);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = 0;
            }
            textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
        TextView textView3 = this.o;
        if (textView3 != null) {
            textView3.setBackgroundResource(R.drawable.__res_0x7f08520f);
        }
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView
    public final void LIZIZ() {
        RecUserUser recUserUser = this.r;
        if (recUserUser == null) {
            return;
        }
        if (this.f11947t.LJJIFFI.add(recUserUser.id())) {
            C818920Vxf.LIZ.LIZ(this.w, recUserUser.getUid());
            InterfaceC19319610bP mMobHelper = getMMobHelper();
            getRecUserViewModel().getClass();
            mMobHelper.LIZ(recUserUser.getImprOrder(), recUserUser, "rec_user_show", "impression");
        }
        if (recUserUser.isLive()) {
            getMMobHelper().LIZIZ(recUserUser);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJ(this, view);
        } else {
            OperateMonitor.onClick(view, RecUserHorizontalUserItemView.class.getName());
            LJ(this, view);
        }
    }

    public final void LJFF(RecUserUser recUserUser) {
        C19363210iR c19363210iR = C19363210iR.LIZIZ;
        String uid = recUserUser.getUid();
        if (uid == null) {
            uid = "";
        }
        c19363210iR.LIZJ(new C19345410fZ(uid, recUserUser.getSecUid(), this.x, (String) null, 24));
        C556160Lkp.LIZ.LJIJJLI(recUserUser);
        InterfaceC19319610bP mMobHelper = getMMobHelper();
        getRecUserViewModel().getClass();
        mMobHelper.LIZ(recUserUser.getImprOrder(), recUserUser, "rec_user_delete", "delete");
    }

    public final void LJII(User user) {
        if (user == null) {
            return;
        }
        String str = "";
        String strLIZIZ = UserNameUtils.LIZIZ(user, "");
        TextView textView = this.l;
        if (textView != null) {
            textView.setText(strLIZIZ);
        }
        View view = this.g;
        if (view != null) {
            view.setContentDescription(strLIZIZ);
        }
        AvatarImageWithVerify avatarImageWithVerify = this.h;
        if (avatarImageWithVerify != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZIZ);
            sb.append("的头像，");
            if (user.isLive()) {
                str = "直播中，";
            }
            sb.append(str);
            sb.append("按钮");
            avatarImageWithVerify.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC19359610hr
    public final void onFollowFail(Exception exc) {
        Integer numValueOf;
        C819590Vyk.LJFF(getContext(), exc, R.string.__res_0x7f11316d);
        RecUserUser recUserUser = this.r;
        Integer numValueOf2 = null;
        if (recUserUser != null) {
            numValueOf = Integer.valueOf(recUserUser.getFollowStatus());
        } else {
            numValueOf = null;
        }
        RecUserUser recUserUser2 = this.r;
        if (recUserUser2 != null) {
            numValueOf2 = Integer.valueOf(recUserUser2.getFollowerStatus());
        }
        LJIIJ(numValueOf, numValueOf2);
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.hor1.rec53", "com_ss_android_ugc_aweme_recuser_core_item_view_horizontal_RecUserHorizontalUserItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIIZZ(final boolean z) {
        RecUserUser recUserUser = this.r;
        if (recUserUser == null) {
            return;
        }
        String uid = null;
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(AppMonitor.INSTANCE.getCurrentActivity(), "homepage_follow", "click_follow_tab", null, new AccountProxyService.OnLoginCallback() { // from class: X.10bN
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.LJIIIIZZ(z);
                }
            });
            return;
        }
        String str = this.y;
        String str2 = this.z;
        RecUserUser recUserUser2 = this.r;
        if (recUserUser2 != null) {
            uid = recUserUser2.getUid();
        }
        C19302610Wv c19302610Wv = new C19302610Wv(str, str2, uid);
        InterfaceC19302810Wx interfaceC19302810WxLJIILIIL = C19391710n2.LIZIZ.LJIILIIL();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        interfaceC19302810WxLJIILIIL.wrapWithAlterDialog(z, context, recUserUser, c19302610Wv, new ALambdaS553S0200000_28(this, recUserUser, 71));
    }

    @Override // X.InterfaceC19359610hr
    public final void onFollowSuccess(FollowStatus followStatus) {
        LifecycleOwner lifecycleOwner;
        Object context = getContext();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null) {
            HorizontalRecUserFollowPopViewTrigger horizontalRecUserFollowPopViewTrigger = HorizontalRecUserFollowPopViewTrigger.LIZ;
            horizontalRecUserFollowPopViewTrigger.getClass();
            PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{C0LNW.LIZ(horizontalRecUserFollowPopViewTrigger)}, new ALambdaS869S0100000_38(followStatus, 651));
            PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{"RecCardEditRemarkNameGuideRegistry"}, new ALambdaS563S0200000_38(this, followStatus, 96));
            PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{"key_familiar_scene_popview_trigger_params"}, new ALambdaS563S0200000_38(this, followStatus, 97));
            C112K c112k = C112J.LIZJ;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            PopViewManager.LJIIJJI(C112K.LIZ(c112k, context2, lifecycleOwner), horizontalRecUserFollowPopViewTrigger);
            C19512111Fk.LIZIZ.markFamiliarRecommendInterest();
        }
    }

    public final void LJIIIZ(int i) {
        int i2;
        RecUserUser recUserUser = this.r;
        if (recUserUser == null) {
            return;
        }
        LJIIJ(Integer.valueOf(i), Integer.valueOf(recUserUser.getFollowerStatus()));
        if (recUserUser.getFollowStatus() == 0) {
            i2 = 1;
            InterfaceC192314105l mHorizontalListView = getMHorizontalListView();
            if (mHorizontalListView != null) {
                mHorizontalListView.LIZIZ();
            }
            Function0<Unit> function0 = getRecUserContext().b.LJ.LJI;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            i2 = 0;
        }
        InterfaceC19319610bP mMobHelper = getMMobHelper();
        getRecUserViewModel().getClass();
        mMobHelper.LIZLLL(recUserUser.getImprOrder(), recUserUser);
        RecUserUser recUserUser2 = this.r;
        if (recUserUser2 != null) {
            C19471010zp.LIZIZ.LJJIIJZLJL(i2, this.f11947t.LJIIJJI.invoke().intValue(), this.f11947t.LJIIL.invoke().intValue(), recUserUser2.isSecret());
        }
        InterfaceC19319110bK interfaceC19319110bK = this.s;
        if (interfaceC19319110bK != null) {
            C19358810hj c19358810hj = new C19358810hj();
            c19358810hj.LIZJ(recUserUser.getUid());
            c19358810hj.LIZIZ(recUserUser.getSecUid());
            C19358710hi c19358710hi = c19358810hj.LIZ;
            c19358710hi.LJIJ = 233;
            c19358710hi.LIZJ = i2;
            c19358710hi.LJI = this.y;
            c19358810hj.LIZ.LIZLLL = this.f11947t.LJIIJJI.invoke().intValue();
            c19358810hj.LIZ.LJ = this.f11947t.LJIIL.invoke().intValue();
            c19358810hj.LIZ.LJFF = this.f11947t.LJIILIIL.invoke().intValue();
            c19358810hj.LIZ.LJIIJJI = recUserUser.getFollowerStatus();
            interfaceC19319110bK.LJIIZILJ(c19358810hj.LIZ());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView
    public final void LIZ(C100K c100k) {
        SmartAvatarImageView avatarImageView;
        Integer numValueOf;
        Integer numValueOf2;
        RecommendReasonData recommendReasonData;
        List<RecommendReasonStyleStruct> list;
        RecommendReasonStylePositionStruct position;
        int start;
        int end;
        String color;
        int i;
        boolean zIsLive;
        RecUserUser data = (RecUserUser) c100k;
        Intrinsics.checkNotNullParameter(data, "data");
        this.r = data;
        AvatarImageWithVerify avatarImageWithVerify = this.h;
        if (avatarImageWithVerify != null) {
            avatarImageView = avatarImageWithVerify.getAvatarImageView();
        } else {
            avatarImageView = null;
        }
        LiveCircleView liveCircleView = this.i;
        if (this.j == null && avatarImageView != null && liveCircleView != null) {
            RecUserUser recUserUser = this.r;
            if (recUserUser != null) {
                zIsLive = recUserUser.isLive();
            } else {
                zIsLive = false;
            }
            this.j = new C1FIV(zIsLive, avatarImageView, avatarImageView, liveCircleView, this.k);
        }
        C1FIV c1fiv = this.j;
        if (c1fiv != null) {
            c1fiv.LJIIIZ = 0.08f;
            c1fiv.LIZ(this.r);
        }
        C939730aS8.LIZIZ(this.r, this.i);
        RecUserUser recUserUser2 = this.r;
        ImageView imageView = this.k;
        if (imageView != null) {
            if (C939730aS8.LIZ(recUserUser2)) {
                i = R.drawable.__res_0x7f08520d;
            } else {
                i = R.drawable.__res_0x7f085207;
            }
            imageView.setBackgroundResource(i);
        }
        UserVerify userVerify = new UserVerify(data.getAvatarMedium(), data.getCustomVerify(), data.getEnterpriseVerifyReason(), Integer.valueOf(data.getVerificationType()), data.getWeiboVerify(), data.getAccountCertInfoStruct());
        AvatarImageWithVerify avatarImageWithVerify2 = this.h;
        if (avatarImageWithVerify2 != null) {
            avatarImageWithVerify2.setUserData(userVerify);
        }
        TextView textView = this.n;
        if (textView != null) {
            RecUserUser recUserUser3 = this.r;
            C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
            String strLJJIIJ = c19391710n2.LJJIIJ(recUserUser3);
            c19391710n2.LJIJJ().LIZ();
            if (!TextUtils.equals("可能是你朋友", strLJJIIJ) && recUserUser3 != null && (recommendReasonData = recUserUser3.getRecommendReasonData()) != null && (list = recommendReasonData.style) != null && list.size() != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strLJJIIJ);
                for (RecommendReasonStyleStruct recommendReasonStyleStruct : list) {
                    if (recommendReasonStyleStruct != null && (position = recommendReasonStyleStruct.getPosition()) != null && (start = position.getStart()) < (end = position.getEnd()) && start >= 0 && end <= strLJJIIJ.length()) {
                        try {
                            FontStyleStruct font = recommendReasonStyleStruct.getFont();
                            if (font != null) {
                                color = font.getColor();
                            } else {
                                color = null;
                            }
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color)), start, end, 33);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.hor1.rec53", "grep11rec2rea3", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                        }
                    }
                }
                strLJJIIJ = spannableStringBuilder;
            }
            textView.setText(strLJJIIJ);
        }
        LJII(this.r);
        RecUserUser recUserUser4 = this.r;
        if (recUserUser4 != null) {
            numValueOf = Integer.valueOf(recUserUser4.getFollowStatus());
        } else {
            numValueOf = null;
        }
        RecUserUser recUserUser5 = this.r;
        if (recUserUser5 != null) {
            numValueOf2 = Integer.valueOf(recUserUser5.getFollowerStatus());
        } else {
            numValueOf2 = null;
        }
        LJIIJ(numValueOf, numValueOf2);
        LIZLLL();
        LifecycleOwner lifecycleOwner = getRecUserContext().c;
        if (lifecycleOwner != null) {
            getRecUserViewModel().getClass();
            this.B = new C19362110iG(lifecycleOwner, new C19362210iH(C817760Vvn.LJFF(R.string.__res_0x7f1184be), null), null, new ALambdaS511S0200000_38(this, data, 130), new Function4<Integer, String, Object, List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserHorizontalUserItemView$bindSnackBarInfo$1$2
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Object obj, List<? extends String> list2) {
                    C100K c100k2;
                    int iIntValue = num.intValue();
                    this.this$0.getRecUserViewModel().b = null;
                    RecUserHorizontalUserItemView recUserHorizontalUserItemView = this.this$0;
                    recUserHorizontalUserItemView.getClass();
                    if ((obj instanceof C100K) && (c100k2 = (C100K) obj) != null) {
                        recUserHorizontalUserItemView.getRecUserViewModel().Yk1(iIntValue, c100k2);
                        Function1<Pair<Integer, Integer>, Unit> revertListener = recUserHorizontalUserItemView.getRevertListener();
                        if (revertListener != null) {
                            revertListener.invoke(new Pair<>(Integer.valueOf(iIntValue), Integer.valueOf(recUserHorizontalUserItemView.getMeasuredHeight())));
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, AFLambdaS336S0000000_38.get$arr$(624), new C19320510bY(Integer.valueOf(data.getImprOrder()), data, null, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0201 A[PHI: r1
      0x0201: PHI (r1v7 int) = (r1v6 int), (r1v17 int) binds: [B:54:0x01fd, B:13:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RecUserHorizontalUserItemView(X.C192285104i r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserHorizontalUserItemView.<init>(X.104i):void");
    }

    public final void LJIIJ(Integer num, Integer num2) {
        CharSequence followedText;
        CharSequence followText;
        TextView textView = this.o;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = 0;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.o;
        if (textView2 != null) {
            textView2.setPadding(0, 0, 0, 0);
        }
        TextView textView3 = this.o;
        if (textView3 != null) {
            textView3.setGravity(17);
        }
        TextView textView4 = this.o;
        if (textView4 != null) {
            textView4.setCompoundDrawables(null, null, null, null);
        }
        if (this.A) {
            LJIIJJI();
            return;
        }
        if (num != null) {
            if (num.intValue() == 0) {
                TextView textView5 = this.o;
                if (textView5 != null) {
                    if (num2 != null && num2.intValue() == 1) {
                        followText = getFollowBackText();
                    } else {
                        followText = getFollowText();
                    }
                    textView5.setText(followText);
                }
                TextView textView6 = this.o;
                if (textView6 != null) {
                    Resources resources = getResources();
                    if (resources != null) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.ConstTextInverse);
                    }
                    textView6.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                }
                TextView textView7 = this.o;
                if (textView7 != null) {
                    textView7.setBackgroundResource(R.drawable.__res_0x7f0808e2);
                    return;
                }
                return;
            }
            if (num == null) {
                return;
            }
            if (num.intValue() != 1 && num.intValue() != 2) {
                if (num.intValue() != 4) {
                    return;
                }
                TextView textView8 = this.o;
                if (textView8 != null) {
                    textView8.setText(getRequestedText());
                }
                TextView textView9 = this.o;
                if (textView9 != null) {
                    Resources resources2 = getResources();
                    if (resources2 != null) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, R.color.TextPrimary);
                    }
                    textView9.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                }
                TextView textView10 = this.o;
                if (textView10 == null) {
                    return;
                }
                textView10.setBackgroundResource(R.drawable.__res_0x7f08520f);
                return;
            }
            TextView textView11 = this.o;
            if (textView11 != null) {
                if (num.intValue() == 2) {
                    followedText = getDoubleFollowedText();
                } else {
                    followedText = getFollowedText();
                }
                textView11.setText(followedText);
            }
            TextView textView12 = this.o;
            if (textView12 != null) {
                Resources resources3 = getResources();
                if (resources3 != null) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources3, R.color.TextPrimary);
                }
                textView12.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            }
            TextView textView13 = this.o;
            if (textView13 == null) {
                return;
            }
            textView13.setBackgroundResource(R.drawable.__res_0x7f08520f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c4 A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:42:0x00ba, B:44:0x00c4, B:46:0x00ca, B:48:0x00ce, B:53:0x00d9, B:56:0x00e0, B:49:0x00d1, B:51:0x00d5), top: B:128:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d9 A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:42:0x00ba, B:44:0x00c4, B:46:0x00ca, B:48:0x00ce, B:53:0x00d9, B:56:0x00e0, B:49:0x00d1, B:51:0x00d5), top: B:128:0x00ba }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(final com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserHorizontalUserItemView r20, android.view.View r21) {
        /*
            Method dump skipped, instructions count: 707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserHorizontalUserItemView.LJ(com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserHorizontalUserItemView, android.view.View):void");
    }
}

package com.ss.android.ugc.aweme.im.sdk.feed.greet;

import X.AbstractC2244971Cn6;
import X.AbstractC874340YBp;
import X.C0FEA;
import X.C0G0D;
import X.C0LKR;
import X.C0XNL;
import X.C1214150hak;
import X.C1259904pe;
import X.C1382170lxk;
import X.C1404830mYI;
import X.C1672040tVH;
import X.C1675200taN;
import X.C1675920tbX;
import X.C1682500tm9;
import X.C16ET;
import X.C1726060uuP;
import X.C1729700v0H;
import X.C1734970v8m;
import X.C1735050v8u;
import X.C1735060v8v;
import X.C1744080vNT;
import X.C1754270vdu;
import X.C1854550yFe;
import X.C19512111Fk;
import X.C1EAQ;
import X.C2244951Cn4;
import X.C2244961Cn5;
import X.C2247261Cqn;
import X.C2247271Cqo;
import X.C2247351Cqw;
import X.C2247371Cqy;
import X.C396430FZm;
import X.C559630LqQ;
import X.C562600LvD;
import X.C786402vT;
import X.InterfaceC1477705jg;
import X.InterfaceC19362810iN;
import X.InterfaceC19378810kx;
import X.InterfaceC2245011CnA;
import X.InterfaceC2247311Cqs;
import X.InterfaceC2247341Cqv;
import X.InterfaceC2247491CrA;
import X.InterfaceC781030Ude;
import X.InterfaceC869940Xxl;
import X.RunnableC2247231Cqk;
import X.ViewOnTouchListenerC2204408db;
import X.ViewTreeObserverOnGlobalLayoutListenerC2244981Cn7;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.utils.DuxAccessibilityUtil;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.AbsIMGreetFeedDataProvider;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.IMGreetUserProfileCardInfoProvider;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.HollowAvatarView;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.LargeCardRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.UserProfileCardBackgroundImageView;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.experiment.FamiliarUserProfileCardTextSetting;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.CoverAndHeadImageInfo;
import com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra;
import com.ss.android.ugc.aweme.profile.model.UrgeStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserAwemeCover;
import com.ss.android.ugc.aweme.relation.view.RelationTagLayout;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class IMGreetCardView extends AbstractC2244971Cn6 implements InterfaceC1477705jg, InterfaceC2247491CrA, InterfaceC869940Xxl<AbstractC874340YBp>, InterfaceC2247341Cqv {
    public static final List<String> G = new ArrayList();
    public FragmentActivity A;
    public C2247261Cqn B;
    public String C;
    public final Lazy D;
    public final Lazy E;
    public boolean F;
    public final UserProfileCardBackgroundImageView d;
    public final View e;
    public final HollowAvatarView f;
    public final ImageView g;
    public final View h;
    public final DmtTextView i;
    public final RelationTagLayout j;
    public final View k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f10689m;
    public final View n;
    public final LargeCardRecyclerView o;
    public final ViewOnTouchListenerC2204408db p;
    public InterfaceC2247311Cqs q;
    public User r;
    public Aweme s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10690t;
    public LifecycleOwner u;
    public List<? extends Aweme> v;
    public final Lazy w;
    public ActiveStatusViewHolderHolder x;
    public C2244961Cn5 y;
    public EntryLightInteractionConf z;

    @Override // X.InterfaceC2247491CrA
    public final void LIZJ() {
    }

    @Override // X.AbstractC2244971Cn6
    public String getMTag() {
        return "IMGreetCardView";
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    public boolean getMPageResumed() {
        return this.F;
    }

    @Override // X.AbstractC2244971Cn6
    public C2244961Cn5 getMUIParam() {
        return this.y;
    }

    @Override // X.AbstractC2244971Cn6
    public final void LJIIJJI() {
        InterfaceC2247311Cqs interfaceC2247311Cqs = this.q;
        if (interfaceC2247311Cqs != null) {
            interfaceC2247311Cqs.LIZJ();
        }
    }

    @Override // X.AbstractC2244971Cn6
    public final void LJIIL() {
        InterfaceC2247311Cqs interfaceC2247311Cqs = this.q;
        if (interfaceC2247311Cqs != null) {
            interfaceC2247311Cqs.LIZLLL();
        }
    }

    private final BaseAdapter<Aweme> getMAdapter() {
        return (BaseAdapter) this.D.getValue();
    }

    @Override // X.AbstractC2244971Cn6
    public final boolean LJIILIIL() {
        InterfaceC2247311Cqs interfaceC2247311Cqs = this.q;
        if (interfaceC2247311Cqs != null) {
            interfaceC2247311Cqs.LIZIZ("click_follow_card");
            return true;
        }
        return true;
    }

    @Override // X.AbstractC2244971Cn6
    public CardView getMCardView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (CardView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC2244971Cn6
    public ImageView getMCloseBtn() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mov);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC2244971Cn6
    public String getMEnterFrom() {
        return getMHelper().getEventType();
    }

    @Override // X.AbstractC2244971Cn6
    public DmtTextView getMNegativeBtn() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC2244971Cn6
    public DmtTextView getMPositiveBtn() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final InterfaceC19362810iN getMTagLayoutManager() {
        return (InterfaceC19362810iN) this.E.getValue();
    }

    public final int getMTagWidth() {
        return ((Number) this.w.getValue()).intValue();
    }

    private final boolean getMIsNextCard() {
        Boolean boolValueOf;
        RecLargeCardUserExtra recLargeCardUserExtra;
        User user = this.r;
        if (user != null && (recLargeCardUserExtra = user.getRecLargeCardUserExtra()) != null) {
            boolValueOf = Boolean.valueOf(recLargeCardUserExtra.isNextCard());
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }

    private final boolean getMIsOnLine() {
        String secUid;
        Boolean first;
        User user = this.r;
        if (user != null && (secUid = user.getSecUid()) != null && (first = UserActiveStatusManager.LJIILJJIL(secUid).getFirst()) != null) {
            return first.booleanValue();
        }
        return false;
    }

    public final void LJJIFFI() {
        View mNegativeBtn = getMNegativeBtn();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(mNegativeBtn.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC2244981Cn7(mNegativeBtn, mNegativeBtn, this));
        if (getMNegativeBtn() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 2727));
        }
        DuxAccessibilityUtil.INSTANCE.setButtonAccessibilityDelegate(this, "");
        DmtTextView mNegativeBtn2 = getMNegativeBtn();
        if (mNegativeBtn2 != null) {
            mNegativeBtn2.setText(FamiliarUserProfileCardTextSetting.LIZIZ());
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(mNegativeBtn2, this.p);
        }
    }

    public final void LJJII() {
        View mPositiveBtn = getMPositiveBtn();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(mPositiveBtn.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC2244981Cn7(mPositiveBtn, mPositiveBtn, this));
        DmtTextView mPositiveBtn2 = getMPositiveBtn();
        if (mPositiveBtn2 != null) {
            mPositiveBtn2.setText(FamiliarUserProfileCardTextSetting.LIZIZ());
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(mPositiveBtn2, this.p);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mPositiveBtn2, new ACListenerS40S0100000_2(this, 2726));
        }
    }

    @Override // X.AbstractC2244971Cn6
    public int getLargeCardTopMargin() {
        int largeCardTopMargin = super.getLargeCardTopMargin();
        int iDip2Px = largeCardTopMargin - ((int) UIUtils.dip2Px(getContext(), 88.0f));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLargeCardTopMargin superValue = ");
        sb.append(largeCardTopMargin);
        sb.append(" result = ");
        sb.append(iDip2Px);
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        return iDip2Px;
    }

    @Override // X.AbstractC2244971Cn6
    public final void LJIIJ() {
        String uid;
        String str;
        String uid2;
        Integer numValueOf;
        InterfaceC2247311Cqs interfaceC2247311Cqs = this.q;
        if (interfaceC2247311Cqs != null) {
            interfaceC2247311Cqs.LIZ();
        }
        User user = this.r;
        if (user != null && (uid2 = user.getUid()) != null) {
            new C1854550yFe();
            User user2 = this.r;
            if (user2 != null) {
                numValueOf = Integer.valueOf(user2.getFollowStatus());
            } else {
                numValueOf = null;
            }
            C1854550yFe.LJIILLIIL(uid2, String.valueOf(numValueOf), this.C, "click_friend_homepage_card");
        }
        C1672040tVH c1672040tVH = new C1672040tVH(getContext().hashCode(), 0);
        c1672040tVH.LIZJ = "click_hello_card";
        EventBusWrapper.post(new C1404830mYI(this.C, true));
        EventBusWrapper.post(c1672040tVH);
        LJJIIJ("enter_profile");
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        C2247371Cqy.LJJI("点击卡片进入个人主页");
        User user3 = this.r;
        if (user3 != null && (uid = user3.getUid()) != null) {
            String str2 = this.C;
            if (getMIsOnLine()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C2247371Cqy.LJIJI(str2, uid, "enter_profile", str);
        }
    }

    public final void LJIILJJIL() {
        C1259904pe.LIZIZ(getMNegativeBtn(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getMUIParam().LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        C1259904pe.LIZIZ(getMPositiveBtn(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getMUIParam().LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        CardView mCardView = getMCardView();
        if (mCardView != null) {
            mCardView.setCardBackgroundColor(LJIJJLI(R.color.__res_0x7f060080));
        }
        this.i.setTextColor(LJIJJLI(R.color.__res_0x7f060095));
        this.l.setTextColor(LJIJJLI(R.color.__res_0x7f060095));
        ImageView mCloseBtn = getMCloseBtn();
        if (mCloseBtn != null) {
            mCloseBtn.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.im_friends_bg_circle_bginput));
        }
        getMCloseBtn().setVisibility(0);
    }

    public final void LJIIZILJ() {
        String uid;
        String secUid;
        User user = this.r;
        if (user != null && (secUid = user.getSecUid()) != null && this.z == null) {
            C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
            this.z = C2247371Cqy.LJIIIIZZ(secUid);
        }
        EntryLightInteractionConf entryLightInteractionConf = this.z;
        if (entryLightInteractionConf != null) {
            List<String> list = G;
            User user2 = this.r;
            if (user2 != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            if (CollectionsKt___CollectionsKt.contains(list, uid)) {
                getMPositiveBtn().setText(C0FEA.LIZ(R.string.__res_0x7f111a0e));
                return;
            }
            CharSequence charSequenceLJIIIZ = LightInteractionService.LIZIZ.LJIIIZ(entryLightInteractionConf, getMPositiveBtn().getLineHeight());
            DmtTextView mPositiveBtn = getMPositiveBtn();
            if (charSequenceLJIIIZ.length() == 0) {
                charSequenceLJIIIZ = C0FEA.LIZ(R.string.__res_0x7f1112cf);
            }
            mPositiveBtn.setText(charSequenceLJIIIZ);
        }
    }

    public final void LJJI() {
        String uid;
        String uid2;
        String uid3;
        String uid4;
        String uid5;
        InterfaceC2247311Cqs interfaceC2247311Cqs = this.q;
        if (interfaceC2247311Cqs != null) {
            interfaceC2247311Cqs.LIZ();
        }
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        C2247371Cqy.LJJI("点击打招呼按钮");
        LJJIIJ("btn");
        List<String> list = G;
        User user = this.r;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        boolean zContains = CollectionsKt___CollectionsKt.contains(list, uid);
        String str = ProfileManager.VERSION;
        if (!zContains) {
            EntryLightInteractionConf entryLightInteractionConf = this.z;
            if (entryLightInteractionConf != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMGreet 发送按钮点击  confName = ");
                sb.append(entryLightInteractionConf.a);
                sb.append(' ');
                IMLog.LIZ(StringBuilderCache.release(sb));
                User user2 = this.r;
                if (user2 != null && (uid5 = user2.getUid()) != null) {
                    LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
                    C1735060v8v c1735060v8v = new C1735060v8v();
                    c1735060v8v.LJFF(entryLightInteractionConf);
                    c1735060v8v.LJIILIIL(uid5);
                    c1735060v8v.LJI(new C1734970v8m("click_friend_homepage_card", this.C, 4));
                    c1735060v8v.LJII(new C1382170lxk(false, 2));
                    C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
                    DmtTextView mPositiveBtn = getMPositiveBtn();
                    if (mPositiveBtn != null) {
                        C1744080vNT.LJI(mPositiveBtn, c1735050v8uLIZ, LinkScene.LIGHT_INTERACT);
                    }
                    lightInteractionService.LIZJ(c1735050v8uLIZ);
                }
                DuxToast.showText(getContext(), C0FEA.LIZ(R.string.__res_0x7f111b21));
                User user3 = this.r;
                if (user3 != null && (uid4 = user3.getUid()) != null) {
                    ((ArrayList) list).add(uid4);
                }
                getMPositiveBtn().setText(C0FEA.LIZ(R.string.__res_0x7f111a0e));
            }
            User user4 = this.r;
            if (user4 != null && (uid3 = user4.getUid()) != null) {
                String str2 = this.C;
                if (!getMIsOnLine()) {
                    str = "0";
                }
                C2247371Cqy.LJIJI(str2, uid3, "click_poke", str);
                return;
            }
            return;
        }
        User user5 = this.r;
        if (user5 == null || (uid2 = user5.getUid()) == null) {
            return;
        }
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        Context context = getContext();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        c0lkr.LIZIZ = uid2;
        c0lkr.LJI = "friend_homepage_card_quickchat";
        c0lkr.LJII = "click_friend_homepage_card";
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setNeedHalfScreen(true);
        businessExtra.setEnterFromForEnterMob(this.C);
        c0lkr.LJIIIIZZ = businessExtra;
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
        String str3 = this.C;
        if (!getMIsOnLine()) {
            str = "0";
        }
        C2247371Cqy.LJIJI(str3, uid2, "click_chat", str);
    }

    @Override // X.AbstractC2244971Cn6
    public final void LJIIIZ() {
        List<? extends Aweme> arrayList;
        List<? extends Aweme> arrayList2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        float fDip2Px;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        float fDip2Px2;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        float fDip2Px3;
        float fDip2Px4;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        float fDip2Px5;
        ViewGroup.MarginLayoutParams marginLayoutParams6;
        float fDip2Px6;
        ViewGroup.MarginLayoutParams marginLayoutParams7;
        float fDip2Px7;
        float fDip2Px8;
        FrameLayout.LayoutParams layoutParams;
        float fDip2Px9;
        float fDip2Px10;
        ViewGroup.MarginLayoutParams marginLayoutParams8;
        float fDip2Px11;
        super.LJIIIZ();
        C2247261Cqn c2247261Cqn = this.B;
        if (c2247261Cqn == null || (arrayList = c2247261Cqn.LIZIZ) == null) {
            arrayList = new ArrayList<>();
        }
        ViewGroup.LayoutParams layoutParams2 = this.d.getLayoutParams();
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams8 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            if (LJJIII(arrayList)) {
                if (getMUIParam().LIZIZ()) {
                    fDip2Px11 = UIUtils.dip2Px(getContext(), 98.0f);
                } else {
                    fDip2Px11 = UIUtils.dip2Px(getContext(), 118.0f);
                }
                marginLayoutParams8.height = (int) fDip2Px11;
            } else if (getMUIParam().LIZIZ()) {
                marginLayoutParams8.height = (int) UIUtils.dip2Px(getContext(), 149.0f);
            } else {
                marginLayoutParams8.height = (int) UIUtils.dip2Px(getContext(), 169.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, marginLayoutParams8);
            this.d.requestLayout();
        }
        C2247261Cqn c2247261Cqn2 = this.B;
        if (c2247261Cqn2 == null || (arrayList2 = c2247261Cqn2.LIZIZ) == null) {
            arrayList2 = new ArrayList<>();
        }
        ViewGroup.LayoutParams layoutParams3 = this.e.getLayoutParams();
        if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
            if (LJJIII(arrayList2)) {
                if (getMUIParam().LIZIZ()) {
                    fDip2Px10 = UIUtils.dip2Px(getContext(), 158.0f);
                } else {
                    fDip2Px10 = UIUtils.dip2Px(getContext(), 178.0f);
                }
                layoutParams.topMargin = (int) fDip2Px10;
            } else {
                if (getMUIParam().LIZIZ()) {
                    fDip2Px9 = UIUtils.dip2Px(getContext(), 249.0f);
                } else {
                    fDip2Px9 = UIUtils.dip2Px(getContext(), 269.0f);
                }
                layoutParams.topMargin = (int) fDip2Px9;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
            this.e.requestLayout();
        }
        ViewGroup.LayoutParams layoutParams4 = this.f.getLayoutParams();
        if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
            if (LJJIII(arrayList2)) {
                if (getMUIParam().LIZIZ()) {
                    fDip2Px8 = UIUtils.dip2Px(getContext(), 38.0f);
                } else {
                    fDip2Px8 = UIUtils.dip2Px(getContext(), 58.0f);
                }
                marginLayoutParams7.topMargin = (int) fDip2Px8;
            } else {
                if (getMUIParam().LIZIZ()) {
                    fDip2Px7 = UIUtils.dip2Px(getContext(), 49.0f);
                } else {
                    fDip2Px7 = UIUtils.dip2Px(getContext(), 69.0f);
                }
                marginLayoutParams7.topMargin = (int) fDip2Px7;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, marginLayoutParams7);
            this.f.requestLayout();
        }
        ViewGroup.LayoutParams layoutParams5 = this.i.getLayoutParams();
        if ((layoutParams5 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
            if (getMUIParam().LIZIZ()) {
                fDip2Px6 = UIUtils.dip2Px(getContext(), 0.0f);
            } else {
                fDip2Px6 = UIUtils.dip2Px(getContext(), 13.0f);
            }
            marginLayoutParams6.topMargin = (int) fDip2Px6;
            this.i.requestLayout();
        }
        ViewGroup.LayoutParams layoutParams6 = this.h.getLayoutParams();
        if ((layoutParams6 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
            if (getMUIParam().LIZIZ()) {
                fDip2Px5 = UIUtils.dip2Px(getContext(), 33.0f);
            } else {
                fDip2Px5 = UIUtils.dip2Px(getContext(), 88.0f);
            }
            marginLayoutParams5.height = (int) fDip2Px5;
            this.h.requestLayout();
        }
        ViewGroup.LayoutParams layoutParams7 = this.k.getLayoutParams();
        if (layoutParams7 instanceof ConstraintLayout.LayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams7;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            if (getMUIParam().LIZIZ()) {
                fDip2Px4 = UIUtils.dip2Px(getContext(), 11.0f);
            } else {
                fDip2Px4 = UIUtils.dip2Px(getContext(), 16.0f);
            }
            marginLayoutParams.topMargin = (int) fDip2Px4;
            this.k.requestLayout();
        }
        ViewGroup.LayoutParams layoutParams8 = this.l.getLayoutParams();
        if ((layoutParams8 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams8) != null) {
            if (getMUIParam().LIZIZ()) {
                fDip2Px3 = UIUtils.dip2Px(getContext(), 11.0f);
            } else {
                fDip2Px3 = UIUtils.dip2Px(getContext(), 16.0f);
            }
            marginLayoutParams4.topMargin = (int) fDip2Px3;
            this.l.requestLayout();
        }
        ViewGroup.LayoutParams layoutParams9 = this.f10689m.getLayoutParams();
        if ((layoutParams9 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams9) != null) {
            if (getMUIParam().LIZIZ()) {
                fDip2Px2 = UIUtils.dip2Px(getContext(), 11.0f);
            } else {
                fDip2Px2 = UIUtils.dip2Px(getContext(), 16.0f);
            }
            marginLayoutParams3.topMargin = (int) fDip2Px2;
            this.f10689m.requestLayout();
        }
        ViewGroup.LayoutParams layoutParams10 = this.n.getLayoutParams();
        if ((layoutParams10 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams10) != null) {
            if (getMUIParam().LIZIZ()) {
                fDip2Px = UIUtils.dip2Px(getContext(), 11.0f);
            } else {
                fDip2Px = UIUtils.dip2Px(getContext(), 16.0f);
            }
            marginLayoutParams2.topMargin = (int) fDip2Px;
            this.n.requestLayout();
        }
    }

    @Override // X.InterfaceC2247491CrA
    public void setMPageResumed(boolean z) {
        this.F = z;
    }

    @Override // X.InterfaceC869940Xxl
    public final /* bridge */ /* synthetic */ void LJFF(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // X.AbstractC2244971Cn6
    public void setMUIParam(C2244961Cn5 c2244961Cn5) {
        Intrinsics.checkNotNullParameter(c2244961Cn5, "<set-?>");
        this.y = c2244961Cn5;
    }

    public final boolean LJJIII(List<? extends Aweme> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // X.InterfaceC2247341Cqv
    public final void LJ(Throwable th) {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMGreetCardView onGetUserInfoFailed: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        C1682500tm9.LIZJ(StringBuilderCache.release(sb));
    }

    public final int LJIJJ(List<? extends Aweme> list) {
        float fDip2Px;
        if (LJJIII(list)) {
            fDip2Px = UIUtils.dip2Px(getContext(), 120.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(getContext(), 200.0f);
        }
        return (int) fDip2Px;
    }

    public final int LJIL(List<? extends Aweme> list) {
        float fDip2Px;
        if (LJJIII(list)) {
            fDip2Px = UIUtils.dip2Px(getContext(), 94.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(getContext(), 157.0f);
        }
        return (int) fDip2Px;
    }

    public final int LJJ(List<? extends Aweme> list) {
        float fDip2Px;
        if (LJJIII(list)) {
            fDip2Px = UIUtils.dip2Px(getContext(), 18.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(getContext(), 28.0f);
        }
        return (int) fDip2Px;
    }

    @Override // X.AbstractC2244971Cn6, X.InterfaceC2245031CnC
    public final void LIZ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C1682500tm9.LIZ("onConfigurationChange");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setMUIParam(new C2244951Cn4(context));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1CnD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIZ();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILLIIL(List<? extends Aweme> list) {
        this.v = CollectionsKt___CollectionsKt.take(list, 3);
        LargeCardRecyclerView largeCardRecyclerView = this.o;
        if (LJJIII(list)) {
            getMAdapter().setData(this.v);
            largeCardRecyclerView.setVisibility(0);
        } else {
            largeCardRecyclerView.setVisibility(8);
        }
    }

    public final int LJIJJLI(int i) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.gre.img10", "gcol", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white);
        }
    }

    public final void LJJIIJ(String str) {
        if (Intrinsics.areEqual(getMHelper().getEventType(), "homepage_hot") && C786402vT.LIZ()) {
            C1675200taN.LIZIZ(this.s, getMHelper().getEventType(), str, AlienCardClickEventType.COMMON_ENTER_CARD);
        }
    }

    @Override // X.AbstractC2244971Cn6, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.gre.img10", "com_ss_android_ugc_aweme_im_sdk_feed_greet_IMGreetCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2247491CrA
    public final void onViewHolderSelected(int i) {
        String uid;
        String str;
        LJIIZILJ();
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        User user = this.r;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        C2247271Cqo.LIZ(uid);
        String str2 = this.C;
        User user2 = this.r;
        if (getMIsOnLine()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C2247371Cqy.LJIJ(str2, user2, str);
    }

    @Override // X.InterfaceC2247341Cqv
    public final void LIZLLL(C2247261Cqn c2247261Cqn) {
        Integer numValueOf;
        Boolean boolValueOf;
        List<? extends Aweme> arrayList;
        User user;
        UrgeStruct urgeDetail;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("??lyd onGetCardInfoSuccess: userUrged:");
        User user2 = this.r;
        User user3 = null;
        if (user2 != null && (urgeDetail = user2.getUrgeDetail()) != null) {
            numValueOf = Integer.valueOf(urgeDetail.getUserUrged());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" isProfileDigged:");
        User user4 = this.r;
        if (user4 != null) {
            boolValueOf = Boolean.valueOf(user4.isProfileDigged);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        this.B = c2247261Cqn;
        if (c2247261Cqn != null) {
            user3 = c2247261Cqn.LIZ;
        }
        LJJIIJZLJL(user3);
        C2247261Cqn c2247261Cqn2 = this.B;
        if (c2247261Cqn2 == null || (arrayList = c2247261Cqn2.LIZIZ) == null) {
            arrayList = new ArrayList<>();
        }
        LJIILLIIL(arrayList);
        if (c2247261Cqn != null && (user = c2247261Cqn.LIZ) != null) {
            LJIILL(user, arrayList);
            LJJIIJZLJL(user);
            LJIJ(user);
            TimonTransmit.android_view_View_post(this, new RunnableC2247231Cqk(this, user));
            LJIJI(user);
        }
        LJIIIZ();
    }

    public final void LJIJI(User user) {
        float fDip2Px;
        if (C1675920tbX.LIZJ(user) && C1675920tbX.LIZIZ(user)) {
            this.d.setVisibility(4);
            C1682500tm9.LIZ("??lyd bindProfileBackground 无背景图");
            return;
        }
        this.d.setVisibility(0);
        UserProfileCardBackgroundImageView userProfileCardBackgroundImageView = this.d;
        if (LJJIII(this.v)) {
            fDip2Px = UIUtils.dip2Px(getContext(), 128.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(getContext(), 210.0f);
        }
        userProfileCardBackgroundImageView.setAvatarSize((int) fDip2Px);
        ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
        UserProfileCardBackgroundImageView userProfileCardBackgroundImageView2 = this.d;
        UrlModel urlModelLIZ = C1675920tbX.LIZ(user);
        imFrescoUtils.getClass();
        ImFrescoUtils.LIZ(userProfileCardBackgroundImageView2, urlModelLIZ, "IMGreetCardView");
    }

    public final void LJJIIJZLJL(User user) {
        User user2;
        User user3;
        User user4;
        if (user != null) {
            UrgeStruct urgeDetail = user.getUrgeDetail();
            if (urgeDetail != null && (user4 = this.r) != null) {
                user4.setUrgeDetail(urgeDetail);
            }
            User user5 = this.r;
            if (user5 != null) {
                user5.isProfileDigged = user.isProfileDigged;
                user5.setGender(user.getGender());
            }
            User user6 = this.r;
            if (user6 != null) {
                user6.userAge = user.userAge;
                user6.setShowGenderStrategy(user.getShowGenderStrategy());
            }
            User user7 = this.r;
            if (user7 != null) {
                user7.hideCity = user.hideCity;
                user7.setIsoCountryCode(user.getIsoCountryCode());
            }
            User user8 = this.r;
            if (user8 != null) {
                user8.setCity(user.getCity());
            }
            User user9 = this.r;
            if (user9 != null) {
                user9.setCountry(user.getCountry());
            }
            User user10 = this.r;
            if (user10 != null) {
                user10.setProvince(user.getProvince());
            }
            User user11 = this.r;
            if (user11 != null) {
                user11.setCityName(user.getCityName());
            }
            User user12 = this.r;
            if (user12 != null) {
                user12.setDistrict(user.getDistrict());
            }
            User user13 = this.r;
            if (user13 != null) {
                user13.hometownFellowship = user.hometownFellowship;
                user13.schoolName = user.schoolName;
            }
            UserAwemeCover dynamicCover = user.getDynamicCover();
            if (dynamicCover != null && (user3 = this.r) != null) {
                user3.setDynamicCover(dynamicCover);
            }
            User user14 = this.r;
            if (user14 != null) {
                user14.isBlock = user.isBlock;
                user14.setBlocked(user.isBlocked());
            }
            CoverAndHeadImageInfo coverInfo = user.getCoverInfo();
            if (coverInfo != null && (user2 = this.r) != null) {
                user2.setCoverInfo(coverInfo);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(com.ss.android.ugc.aweme.profile.model.User r7) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.feed.greet.IMGreetCardView.LJIJ(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    public final void LJIILL(User user, List<? extends Aweme> list) {
        ImFrescoHelper.LIZ(this.f, user.avatar168x168, "IMGreetCardView");
        HollowAvatarView hollowAvatarView = this.f;
        hollowAvatarView.getLayoutParams().width = LJIJJ(list);
        hollowAvatarView.getLayoutParams().height = LJIJJ(list);
        hollowAvatarView.requestLayout();
        ImageView imageView = this.g;
        imageView.getLayoutParams().width = LJJ(list);
        imageView.getLayoutParams().height = LJJ(list);
        C1214150hak.LJIIIIZZ(imageView, LJIL(list));
        ViewExtKt.setMarginStart(imageView, LJIL(list));
        imageView.requestLayout();
        this.f.setClipSize(LJJ(list) + UIUtils.dip2Px(getContext(), 8.0f));
        this.f.setClipMargin(LJIL(list) + (LJJ(list) / 2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMGreetCardView(Context context, InterfaceC2245011CnA helper) {
        super(context, helper);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(helper, "helper");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d17d8, this);
        setImportantForAccessibility(2);
        this.d = (UserProfileCardBackgroundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k79);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8h);
        this.f = (HollowAvatarView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8v);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8u);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ob2);
        this.j = (RelationTagLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u7x);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.os5);
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8o);
        this.f10689m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.os7);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fce);
        this.o = (LargeCardRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bc__res_0x7f0a0d5d);
        this.p = new ViewOnTouchListenerC2204408db(0.5f, 1.0f);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 231));
        this.y = new C2244951Cn4(context);
        this.C = "";
        this.D = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 229));
        this.E = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 230));
        this.F = true;
    }

    @Override // X.InterfaceC2247491CrA
    public final void LJI(Aweme aweme, final User user) {
        C2247261Cqn c2247261Cqn;
        Integer numValueOf;
        Integer numValueOf2;
        List<? extends Aweme> arrayList;
        String strLJIIZILJ;
        C2247351Cqw c2247351Cqw;
        String secUid;
        IMGreetUserProfileCardInfoProvider iMGreetUserProfileCardInfoProvider;
        C2247351Cqw c2247351Cqw2;
        List<? extends Aweme> list;
        C2247351Cqw c2247351Cqw3;
        String secUid2;
        IMGreetUserProfileCardInfoProvider iMGreetUserProfileCardInfoProvider2;
        Intrinsics.checkNotNullParameter(user, "user");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("??lyd CardView bind aweme = ");
        sb.append(aweme);
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        AbsIMGreetFeedDataProvider absIMGreetFeedDataProviderLJFF = C2247371Cqy.LJFF();
        User user2 = null;
        if ((absIMGreetFeedDataProviderLJFF instanceof C2247351Cqw) && (c2247351Cqw3 = (C2247351Cqw) absIMGreetFeedDataProviderLJFF) != null && (secUid2 = user.getSecUid()) != null && (iMGreetUserProfileCardInfoProvider2 = (IMGreetUserProfileCardInfoProvider) ((LinkedHashMap) c2247351Cqw3.LIZJ).get(secUid2)) != null) {
            c2247261Cqn = iMGreetUserProfileCardInfoProvider2.LIZLLL;
        } else {
            c2247261Cqn = null;
        }
        this.B = c2247261Cqn;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("??lyd CardView bind Provider:");
        AbsIMGreetFeedDataProvider absIMGreetFeedDataProviderLJFF2 = C2247371Cqy.LJFF();
        if ((absIMGreetFeedDataProviderLJFF2 instanceof C2247351Cqw) && absIMGreetFeedDataProviderLJFF2 != null) {
            numValueOf = Integer.valueOf(absIMGreetFeedDataProviderLJFF2.hashCode());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append("user:");
        sb2.append(user.getUid());
        sb2.append(" mCardInfo:");
        sb2.append(this.B);
        sb2.append(" mCardInfo?.awemeList?.size:");
        C2247261Cqn c2247261Cqn2 = this.B;
        if (c2247261Cqn2 != null && (list = c2247261Cqn2.LIZIZ) != null) {
            numValueOf2 = Integer.valueOf(list.size());
        } else {
            numValueOf2 = null;
        }
        sb2.append(numValueOf2);
        sb2.append(' ');
        C1682500tm9.LIZ(StringBuilderCache.release(sb2));
        if (this.B == null) {
            AbsIMGreetFeedDataProvider absIMGreetFeedDataProviderLJFF3 = C2247371Cqy.LJFF();
            if ((absIMGreetFeedDataProviderLJFF3 instanceof C2247351Cqw) && (c2247351Cqw2 = (C2247351Cqw) absIMGreetFeedDataProviderLJFF3) != null) {
                c2247351Cqw2.LJFF(user, this);
            }
            C1682500tm9.LIZ("??lyd CardView bind addDataListener ");
        }
        C2247261Cqn c2247261Cqn3 = this.B;
        if (c2247261Cqn3 == null || (arrayList = c2247261Cqn3.LIZIZ) == null) {
            arrayList = new ArrayList<>();
        }
        if (Intrinsics.areEqual(C2247371Cqy.LJFF().LJ(user.getSecUid()), Boolean.FALSE)) {
            AbsIMGreetFeedDataProvider absIMGreetFeedDataProviderLJFF4 = C2247371Cqy.LJFF();
            if ((absIMGreetFeedDataProviderLJFF4 instanceof C2247351Cqw) && (c2247351Cqw = (C2247351Cqw) absIMGreetFeedDataProviderLJFF4) != null && (secUid = user.getSecUid()) != null && (iMGreetUserProfileCardInfoProvider = (IMGreetUserProfileCardInfoProvider) ((LinkedHashMap) c2247351Cqw.LIZJ).get(secUid)) != null) {
                iMGreetUserProfileCardInfoProvider.LIZ();
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("??lyd CardView bind awemelist.size: ");
        sb3.append(Integer.valueOf(arrayList.size()));
        C1682500tm9.LIZ(StringBuilderCache.release(sb3));
        this.r = user;
        this.s = aweme;
        C2247261Cqn c2247261Cqn4 = this.B;
        if (c2247261Cqn4 != null) {
            user2 = c2247261Cqn4.LIZ;
        }
        LJJIIJZLJL(user2);
        LJIILL(user, arrayList);
        DmtTextView dmtTextView = this.i;
        if (dmtTextView != null) {
            String uid = user.getUid();
            if (uid != null) {
                strLJIIZILJ = C1729700v0H.LJIIZILJ("familiar_feed.name", Long.parseLong(uid), null, null, null, 60);
            } else {
                strLJIIZILJ = "";
            }
            dmtTextView.setText(strLJIIZILJ);
        }
        LJIJ(user);
        LJIIZILJ();
        LJIILLIIL(arrayList);
        DmtTextView mPositiveBtn = getMPositiveBtn();
        if (mPositiveBtn != null) {
            C1744080vNT.LIZLLL(mPositiveBtn, user.getUid());
        }
        LJIIIZ();
        if (this.B != null) {
            TimonTransmit.android_view_View_post(this, new RunnableC2247231Cqk(this, user));
            LJIJI(user);
        }
        ActiveStatusViewHolderHolder activeStatusViewHolderHolder = this.x;
        if (activeStatusViewHolderHolder != null) {
            activeStatusViewHolderHolder.LIZIZ(user.getSecUid(), 0, new InterfaceC781030Ude() { // from class: X.1Cqm
                @Override // X.InterfaceC781030Ude
                public final void LIZ(Pair<Boolean, String> pair) {
                    this.LIZ.LJIJ(user);
                    if (pair.getFirst().booleanValue()) {
                        this.LIZ.f.setNeedClip(true);
                    } else {
                        this.LIZ.f.setNeedClip(false);
                    }
                }
            });
        }
        boolean zLIZLLL = getMHelper().LIZLLL();
        if (this.f10690t != zLIZLLL) {
            this.f10690t = zLIZLLL;
            LJIIIZ();
        }
    }

    @Override // X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
        List<? extends Aweme> mutableList;
        String uid;
        String secUid;
        String aid;
        String uid2;
        Object obj;
        String uid3;
        InterfaceC2247311Cqs interfaceC2247311Cqs = this.q;
        if (interfaceC2247311Cqs != null) {
            interfaceC2247311Cqs.LIZ();
        }
        if (NoDoubleClickUtils.LIZ(this, 500L)) {
            return;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
            return;
        }
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        C2247371Cqy.LJJI("点击视频列表");
        List<? extends Aweme> list = this.v;
        String secUid2 = null;
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        User user = this.r;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        User user2 = this.r;
        if (user2 != null) {
            secUid = user2.getSecUid();
        } else {
            secUid = null;
        }
        C562600LvD.LIZ = c19512111Fk.getAwemeModel(mutableList, uid, secUid, true, "im_greet_card");
        Bundle bundle = new Bundle();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        bundle.putString("id", aid);
        bundle.putString("enter_method", "click_friend_homepage_card");
        bundle.putString("video_from", "from_rec_large_card");
        int enterpriseType = 0;
        bundle.putInt("video_type", 0);
        User user3 = this.r;
        if (user3 != null) {
            uid2 = user3.getUid();
        } else {
            uid2 = null;
        }
        bundle.putString("userid", uid2);
        User user4 = this.r;
        if (user4 != null) {
            secUid2 = user4.getSecUid();
        }
        bundle.putString("sec_userid", secUid2);
        if (aweme != null) {
            enterpriseType = aweme.getEnterpriseType();
        }
        bundle.putInt("profile_enterprise_type", enterpriseType);
        bundle.putString("refer", "others_homepage");
        bundle.putInt("from_post_list", 1);
        bundle.putString("card_type", "friend_homepage_card");
        HashMap map = new HashMap();
        boolean mIsNextCard = getMIsNextCard();
        String str2 = ProfileManager.VERSION;
        if (!mIsNextCard) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_next_card", obj);
        bundle.putSerializable("feed_param_log_extra", map);
        if (view == null) {
            C16ET c16etLIZ = C1726060uuP.LIZ("aweme://aweme/detail/", "feed_familiar_userprofile");
            c16etLIZ.LJFF = "smart_router";
            c16etLIZ.LIZIZ();
        } else {
            C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
            Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
            C16ET c16etLIZ2 = C1726060uuP.LIZ("aweme://aweme/detail/", "feed_familiar_userprofile");
            c16etLIZ2.LJFF = "smart_router";
            c16etLIZ2.LIZLLL(bundle);
            c16etLIZ2.LJII = c1eaqLIZ.toBundle();
            c16etLIZ2.LIZIZ();
        }
        LJJIIJ("enter_video");
        User user5 = this.r;
        if (user5 != null && (uid3 = user5.getUid()) != null) {
            String str3 = this.C;
            if (!getMIsOnLine()) {
                str2 = "0";
            }
            C2247371Cqy.LJIJI(str3, uid3, "enter_video", str2);
        }
    }

    @Override // X.InterfaceC2247491CrA
    public final void LIZIZ(FragmentActivity fragmentActivity, String str, LifecycleOwner owner, InterfaceC2247311Cqs interfaceC2247311Cqs) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.A = fragmentActivity;
        if (str == null) {
            str = "";
        }
        this.C = str;
        this.u = owner;
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        this.x = C396430FZm.LIZ().LJ(this.g, UserActiveFetchScene.FEED_FAMILIAR_PULL, getContext());
        this.q = interfaceC2247311Cqs;
        CardView mCardView = getMCardView();
        mCardView.setCardElevation(0.0f);
        TimonTransmit.android_view_View_post(mCardView, new Runnable() { // from class: X.1Cn9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.LJIIIIZZ();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mCardView, new ACListenerS16S0200000_2(this, mCardView, 704));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(mCardView, new View.OnLongClickListener() { // from class: X.0517
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, AnonymousClass0517.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(AnonymousClass0517 anonymousClass0517, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(anonymousClass0517.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.gre.AbsFeedCardView$initCardView$1$3", "com_ss_android_ugc_aweme_im_sdk_feed_greet_AbsFeedCardView$initCardView$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Boolean boolValueOf = Boolean.valueOf(this.LJIILIIL());
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        LJJII();
        LJJIFFI();
        ImageView mCloseBtn = getMCloseBtn();
        InterfaceC19378810kx relationUtils = RelationService.INSTANCE.getRelationUtils();
        Context context = mCloseBtn.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable drawableLIZIZ = relationUtils.LIZIZ(R.drawable.__res_0x7f082ecd, R.color.__res_0x7f060095, context);
        if (drawableLIZIZ != null) {
            mCloseBtn.setImageDrawable(drawableLIZIZ);
        }
        mCloseBtn.setBackground(ContextCompat.getDrawable(mCloseBtn.getContext(), R.drawable.im_friends_bg_circle_bginput));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mCloseBtn, new ACListenerS16S0200000_2(this, mCloseBtn, 705));
        DuxAccessibilityUtil.INSTANCE.setButtonAccessibilityDelegate(mCloseBtn, "关闭");
        LJIILJJIL();
        final LargeCardRecyclerView largeCardRecyclerView = this.o;
        largeCardRecyclerView.setAdapter(getMAdapter());
        largeCardRecyclerView.setAwemeListener(new IMGreetCardView$initAwemeRecyclerView$1$1(this));
        InterfaceC2247311Cqs interfaceC2247311Cqs2 = this.q;
        if (interfaceC2247311Cqs2 != null) {
            largeCardRecyclerView.setCardLongPressListener(new IMGreetCardView$initAwemeRecyclerView$1$2$1(interfaceC2247311Cqs2));
        }
        largeCardRecyclerView.setCardClickListener(new IMGreetCardView$initAwemeRecyclerView$1$3(this));
        largeCardRecyclerView.setLayoutManager(new WrapGridLayoutManager(largeCardRecyclerView.getContext(), 3, 0));
        largeCardRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0E5F
            public final Path a = new Path();
            public final RectF b = new RectF();
            public final Rect c = new Rect();
            public final float d;

            {
                this.d = UIUtils.dip2Px(this.e.getContext(), 8.0f);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, 0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
                    return;
                }
                parent.getDecoratedBoundsWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this.c);
                RectF rectF = this.b;
                Rect rect = this.c;
                rectF.left = rect.left;
                rectF.right = Float.MAX_VALUE;
                rectF.top = rect.top;
                rectF.bottom = Float.MAX_VALUE;
                Path path = this.a;
                float f = this.d;
                path.addRoundRect(rectF, f, f, Path.Direction.CW);
                c.clipPath(this.a);
                this.a.reset();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, parent.getChildCount() - 1);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 == null) {
                    return;
                }
                parent.getDecoratedBoundsWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, this.c);
                RectF rectF2 = this.b;
                LargeCardRecyclerView largeCardRecyclerView2 = this.e;
                rectF2.left = 0.0f;
                rectF2.right = this.c.right - UIUtils.dip2Px(largeCardRecyclerView2.getContext(), 2.0f);
                rectF2.top = 0.0f;
                rectF2.bottom = this.c.bottom - UIUtils.dip2Px(largeCardRecyclerView2.getContext(), 2.0f);
                Path path2 = this.a;
                RectF rectF3 = this.b;
                float f2 = this.d;
                path2.addRoundRect(rectF3, f2, f2, Path.Direction.CW);
                c.clipPath(this.a);
                this.a.reset();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.set(0, 0, (int) UIUtils.dip2Px(this.e.getContext(), 2.0f), 0);
            }
        });
        largeCardRecyclerView.setNestedScrollingEnabled(false);
    }
}

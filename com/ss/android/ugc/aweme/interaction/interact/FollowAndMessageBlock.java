package com.ss.android.ugc.aweme.interaction.interact;

import X.C08CP;
import X.C0LKR;
import X.C1382170lxk;
import X.C1733260v61;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C1737590vD0;
import X.C1752380var;
import X.C1848030y58;
import X.C19312810aJ;
import X.C19315810an;
import X.C19437210uN;
import X.C19437910uU;
import X.C19442610vF;
import X.C19444510vY;
import X.C19444710va;
import X.C21629519e6;
import X.C2253641D2p;
import X.C556160Lkp;
import X.C817760Vvn;
import X.InterfaceC1382030lxW;
import X.InterfaceC19438510ua;
import X.InterfaceC19442910vI;
import X.InterfaceC19443110vK;
import X.InterfaceC19443510vO;
import X.InterfaceC19444010vT;
import X.InterfaceC19446610vt;
import Y.ACListenerS50S0200000_38;
import Y.AObjectS327S0100000_38;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ImLightInteractionButtonEnhanceExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.ui.view.CustomBgFollowUserBtn;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.LightInteractiveReplyParams;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.ILightInteractionService;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes33.dex */
public class FollowAndMessageBlock extends C19442610vF implements InterfaceC19446610vt {
    public boolean A;
    public Boolean B;
    public long C;
    public String D;
    public boolean E;
    public Boolean F;
    public boolean G;
    public String H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10948J;
    public InterfaceC19438510ua K;
    public Aweme u;
    public Boolean v;
    public String w;
    public String x;
    public View y;
    public EntryLightInteractionConf z;

    @Override // X.InterfaceC19446610vt
    public final void LIZJ() {
    }

    @Override // X.InterfaceC19446610vt
    public final Boolean LIZLLL() {
        return this.F;
    }

    public final TextView LJIILIIL() {
        InterfaceC1382030lxW interfaceC1382030lxW = this.a;
        if (interfaceC1382030lxW instanceof FollowUserBtn) {
            return ((FollowUserBtn) interfaceC1382030lxW).getTextView();
        }
        if (interfaceC1382030lxW instanceof FollowUserButton) {
            return ((FollowUserButton) interfaceC1382030lxW).getTextView();
        }
        return null;
    }

    public final String LJIILLIIL() {
        if (this instanceof C19444710va) {
            return "friends_like_list";
        }
        if (C21629519e6.LJIJI(this.u) && "homepage_familiar".equals(this.w)) {
            return this.w;
        }
        return "";
    }

    public final int LJIJ() {
        if (this.E && (this instanceof C19444710va) && LJJ() && !LJIILL()) {
            return 0;
        }
        return 1;
    }

    public final String LJIILJJIL() {
        String uid = this.d.getUid();
        Aweme aweme = this.u;
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uid);
            sb.append("_");
            sb.append(this.u.getAid());
            return StringBuilderCache.release(sb);
        }
        return uid;
    }

    public final boolean LJIILL() {
        if (this.F == null) {
            this.F = Boolean.valueOf(IMProxy.get().getExperimentService().LIZIZ(this.d.getSecUid()));
        }
        return this.F.booleanValue();
    }

    public final String LJIJI() {
        if (this.d.getRemarkName() != null) {
            return this.d.getRemarkName();
        }
        if (this.d.getNickname() != null) {
            return this.d.getNickname();
        }
        return "";
    }

    public final boolean LJJ() {
        if (this.G) {
            return false;
        }
        boolean z = this instanceof C19444710va;
        if (this.z == null || LJIILL() || IMProxy.get().getInteractionService().LJII(this.D, LJIILJJIL()) || this.I) {
            return false;
        }
        return true;
    }

    public CharSequence LJIIZILJ() throws Resources.NotFoundException {
        CharSequence charSequenceLJIIIZ;
        int lineHeight;
        if (LJIILL()) {
            return AppContextManager.INSTANCE.getApplicationContext().getResources().getText(R.string.__res_0x7f1125b7);
        }
        if (LJJ()) {
            InterfaceC1382030lxW interfaceC1382030lxW = this.a;
            if ((interfaceC1382030lxW instanceof FollowUserBtn) && ((FollowUserBtn) interfaceC1382030lxW).getTextView() != null) {
                lineHeight = ((FollowUserBtn) this.a).getTextView().getLineHeight();
            } else {
                InterfaceC1382030lxW interfaceC1382030lxW2 = this.a;
                if ((interfaceC1382030lxW2 instanceof FollowUserButton) && ((FollowUserButton) interfaceC1382030lxW2).getTextView() != null) {
                    lineHeight = ((FollowUserButton) this.a).getTextView().getLineHeight();
                } else {
                    lineHeight = 0;
                }
            }
            charSequenceLJIIIZ = IMProxy.get().getInteractionService().LJIIIZ(this.z, lineHeight);
        } else {
            charSequenceLJIIIZ = "";
        }
        if (TextUtils.isEmpty(charSequenceLJIIIZ)) {
            String string = this.b.getResources().getString(R.string.__res_0x7f117ac6);
            this.E = false;
            return string;
        }
        this.E = true;
        return charSequenceLJIIIZ;
    }

    public final void LJJI() throws Resources.NotFoundException {
        if (this.f10948J && LJJ()) {
            if (LJIILIIL() != null) {
                CharSequence text = LJIILIIL().getText();
                InterfaceC1382030lxW interfaceC1382030lxW = this.a;
                if (interfaceC1382030lxW instanceof FollowUserBtn) {
                    ((FollowUserBtn) interfaceC1382030lxW).setFollowedText(text);
                } else if (interfaceC1382030lxW instanceof FollowUserButton) {
                    ((FollowUserButton) interfaceC1382030lxW).setFollowedText(text);
                }
                RelationLog.i("follow_msg_block", "showLightInteractionWithIcon");
                if (this.K == null) {
                    C19437210uN c19437210uN = new C19437210uN(this.a.getLifeCycleOwner(), this.H);
                    c19437210uN.LIZJ = (int) UIUtils.dip2Px(this.b, 16.0f);
                    c19437210uN.LIZLLL = (int) UIUtils.dip2Px(this.b, 16.0f);
                    c19437210uN.LJFF = (int) UIUtils.dip2Px(this.b, 2.0f);
                    this.K = RelationService.INSTANCE.lightInteractionService().LIZJ(c19437210uN);
                }
                this.K.LIZ(new C19437910uU(this.d, LJIILIIL()));
                return;
            }
            return;
        }
        CharSequence charSequenceLJIIZILJ = LJIIZILJ();
        InterfaceC1382030lxW interfaceC1382030lxW2 = this.a;
        if (interfaceC1382030lxW2 instanceof FollowUserBtn) {
            ((FollowUserBtn) interfaceC1382030lxW2).setFollowedText(charSequenceLJIIZILJ);
        } else {
            if (!(interfaceC1382030lxW2 instanceof FollowUserButton)) {
                return;
            }
            ((FollowUserButton) interfaceC1382030lxW2).setFollowedText(charSequenceLJIIZILJ);
        }
    }

    public final void LJIIL() {
        boolean z;
        String str;
        String strLJFF;
        HashMap map = new HashMap();
        map.put("send_reason", "send_message");
        UrlModel awemeCover = ShareServiceImpl.LIZIZ().getAwemeCover(this.b, this.u);
        if (this.v.booleanValue()) {
            map.put("send_message_method", "only_send_im");
            awemeCover = null;
            z = true;
        } else {
            z = false;
        }
        map.put("quote_reply", "share");
        if (this instanceof C19444710va) {
            map.put("previous_page", this.w);
            map.put("enter_method", this.x);
            map.put("enter_from", this.w);
            map.put("click_from", "quick_reply");
            if (C2253641D2p.LIZIZ.LJJJJJ(this.u)) {
                map.put("quote_reply", "recommend");
            }
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113355);
            map.put("custom_hint_left", strLJFF);
            User user = this.d;
            user.setRemarkName(UserNameUtils.LIZ(user));
        } else {
            if (this.u.getVideo() != null && !C21629519e6.LJJJJLL(this.u)) {
                str = "others";
            } else {
                str = "self";
            }
            map.put("enter_method", str);
            map.put("enter_from", this.x);
            strLJFF = "私信给";
        }
        User user2 = this.d;
        if (user2 == null) {
            return;
        }
        IMUser iMUserFromUser = IMUser.fromUser(user2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ");
        sb.append(LJIJI());
        sb.append(" ");
        C1848030y58 c1848030y58 = new C1848030y58(this.u, StringBuilderCache.release(sb), awemeCover, strLJFF, "");
        c1848030y58.LJFF = map;
        if (!z) {
            C1733260v61 c1733260v61 = new C1733260v61();
            if (TextUtils.equals(this.D, "friends_like_list")) {
                c1733260v61.LIZ = 2;
            }
            c1733260v61.LJ = LJIJI();
            c1848030y58.LIZLLL = c1733260v61;
            c1848030y58.LIZJ = new C1752380var(IMProxy.get().getShareService().LJZL(1));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("authorized_sharing", true);
        c1848030y58.LJ = bundle;
        IMProxy.get().getShareService().LJJLIIIJILLIZJL(this.b, c1848030y58, iMUserFromUser, new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock.2
            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareSuccess(SharePackage sharePackage, boolean z2) {
                FollowAndMessageBlock followAndMessageBlock = FollowAndMessageBlock.this;
                followAndMessageBlock.LJIJJLI(followAndMessageBlock.LJIJ(), "send");
            }
        });
    }

    @Override // X.C19442610vF, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((FollowStatus) obj);
    }

    @Override // X.C19442610vF
    public final void LJI(C19312810aJ c19312810aJ) throws Resources.NotFoundException {
        if (c19312810aJ != null && TextUtils.equals(c19312810aJ.LIZ, this.d.getUid())) {
            this.d.setFollowerStatus(c19312810aJ.LIZJ);
            LJIL(this.d.getFollowStatus(), c19312810aJ.LIZJ);
        }
    }

    public final void LJIJJ(String str) {
        boolean z;
        this.H = str;
        User curUser = AccountProxyService.userService().getCurUser();
        if (IMProxy.get().getExperimentService().LJIIIZ() || (curUser != null && curUser.isBusinessAccount())) {
            z = true;
        } else {
            z = false;
        }
        this.G = z;
        if (!z) {
            this.z = IMProxy.get().getInteractionService().LJIIIIZZ(str, null);
        }
    }

    @Override // X.InterfaceC19446610vt
    public final void LIZ(boolean z) throws Resources.NotFoundException {
        this.B = Boolean.valueOf(z);
        boolean z2 = this instanceof C19444710va;
        if (!LJIILL() && ImLightInteractionButtonEnhanceExperiment.LIZ() && this.d.getFollowStatus() == 2) {
            if (z) {
                if (this.z != null || this.G) {
                    this.A = true;
                    InterfaceC1382030lxW interfaceC1382030lxW = this.a;
                    if (interfaceC1382030lxW instanceof FollowUserBtn) {
                        FollowUserBtn followUserBtn = (FollowUserBtn) interfaceC1382030lxW;
                        followUserBtn.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(followUserBtn.getResources(), R.color.__res_0x7f060c5c));
                        followUserBtn.a.setBackground(ContextCompat.getDrawable(followUserBtn.getContext(), R.drawable.__res_0x7f080eb7));
                        return;
                    } else {
                        if (!(interfaceC1382030lxW instanceof FollowUserButton)) {
                            return;
                        }
                        FollowUserButton followUserButton = (FollowUserButton) interfaceC1382030lxW;
                        followUserButton.getMTextView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(followUserButton.getContext(), R.color.__res_0x7f060c5c));
                        followUserButton.setBackgroundDrawable(ContextCompat.getDrawable(followUserButton.getContext(), R.drawable.__res_0x7f080eb7));
                        return;
                    }
                }
                return;
            }
            if (!this.A) {
                return;
            }
            this.A = false;
            LJJI();
        }
    }

    @Override // X.C19442610vF
    /* renamed from: LJFF */
    public final void onChanged(FollowStatus followStatus) throws Resources.NotFoundException {
        if (followStatus != null && TextUtils.equals(followStatus.getUserId(), this.d.getUid())) {
            if (this.d.getFollowStatus() != followStatus.getFollowStatus()) {
                this.d.setFollowStatus(followStatus.getFollowStatus());
            }
            if (followStatus.getFollowerStatus() != -1 && followStatus.getFollowerStatus() != this.d.getFollowerStatus()) {
                this.d.setFollowerStatus(followStatus.getFollowerStatus());
            }
            InterfaceC19443110vK interfaceC19443110vK = this.f;
            if (interfaceC19443110vK != null) {
                interfaceC19443110vK.LIZIZ();
            }
            LJIL(this.d.getFollowStatus(), this.d.getFollowerStatus());
            InterfaceC19443510vO interfaceC19443510vO = this.e;
            if (interfaceC19443510vO != null) {
                interfaceC19443510vO.LIZ(followStatus);
            }
            InterfaceC19443110vK interfaceC19443110vK2 = this.f;
            if (interfaceC19443110vK2 != null) {
                interfaceC19443110vK2.onFollowSuccess(followStatus);
            }
        }
    }

    @Override // X.C19442610vF
    public void LJ(User user) throws Resources.NotFoundException {
        if (this.d != null) {
            IUserService iUserService = C556160Lkp.LIZ;
            iUserService.LIZIZ(this);
            iUserService.LJJJLL(this.n);
        }
        this.d = user;
        this.F = null;
        LJIILL();
        if (this.F == null && C19315810an.LIZJ(this.d)) {
            this.F = Boolean.FALSE;
        }
        int followStatus = user.getFollowStatus();
        int i = 0;
        if (TextUtils.equals(user.getUid(), AccountProxyService.userService().getCurUserId())) {
            if (this.d.getFollowerStatus() == 1) {
                i = 1;
            }
            LJIL(3, i);
            this.a.setOnClickListener(null);
            return;
        }
        if (this.d.getFollowerStatus() == 1) {
            i = 1;
        }
        LJIL(followStatus, i);
        IUserService iUserService2 = C556160Lkp.LIZ;
        iUserService2.LJJJ(C08CP.LIZ(new AObjectS327S0100000_38(this, 8)), this);
        iUserService2.LJIIZILJ(C08CP.LIZ(new AObjectS327S0100000_38(this, 9)), this.n);
        this.a.setOnClickListener(new ACListenerS50S0200000_38(user, this, 17));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    @Override // X.C19442610vF
    public void LJIIJ(User user) throws Resources.NotFoundException {
        ?? BooleanValue;
        if (LJIILL()) {
            super.LJIIJ(user);
            return;
        }
        if (IMProxy.get().getExperimentService().LJJIJIIJI() && user.getFollowStatus() == 2) {
            String aid = "";
            if (this.E) {
                if (this.u != null) {
                    LightInteractiveReplyParams lightInteractiveReplyParams = new LightInteractiveReplyParams();
                    lightInteractiveReplyParams.setUid(this.d.getUid());
                    lightInteractiveReplyParams.setAweme(this.u);
                    lightInteractiveReplyParams.setFromType(0);
                    if (this instanceof C19444710va) {
                        lightInteractiveReplyParams.setShareType(4);
                    }
                    lightInteractiveReplyParams.setEnterMethod(this.x);
                    lightInteractiveReplyParams.setEnterFrom(LJIILLIIL());
                    HashMap map = new HashMap();
                    Aweme aweme = this.u;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                    map.put("fw_group_id", aid);
                    map.put("friend_user_id", C2253641D2p.LIZIZ.LJIIIZ(this.u, true));
                    map.put("previous_page", this.c.getPreviousPage());
                    map.put("tab_name", this.c.getTabName());
                    if (this.u.isCloseMoment()) {
                        if (TextUtils.equals(this.w, "close_friends_moment_video_play_list")) {
                            map.put("moment_privacy_status", MomentService.INSTANCE.LIZ(this.u));
                        }
                        if (TextUtils.equals(this.x, "close_friends_moment_video_play_list")) {
                            map.put("moment_type", C21629519e6.LJI(this.u));
                        }
                    }
                    lightInteractiveReplyParams.setExtraMob(map);
                    C1734970v8m c1734970v8m = new C1734970v8m(lightInteractiveReplyParams.getEnterMethod(), lightInteractiveReplyParams.getEnterFrom(), lightInteractiveReplyParams);
                    c1734970v8m.LIZ(this.u);
                    ILightInteractionService interactionService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getInteractionService();
                    C1735060v8v c1735060v8v = new C1735060v8v();
                    c1735060v8v.LJFF(this.z);
                    c1735060v8v.LJIILIIL(lightInteractiveReplyParams.getUid());
                    c1735060v8v.LJI(c1734970v8m);
                    c1735060v8v.LJII(new C1382170lxk(false, lightInteractiveReplyParams.getNoticeId()));
                    c1735060v8v.LIZIZ(new C1737590vD0((View) this.a, this.y));
                    interactionService.LIZJ(c1735060v8v.LIZ());
                } else if (this.d != null) {
                    ILightInteractionService interactionService2 = IMProxy.get().getInteractionService();
                    C1735060v8v c1735060v8v2 = new C1735060v8v();
                    c1735060v8v2.LJFF(this.z);
                    c1735060v8v2.LJIILIIL(this.d.getUid());
                    c1735060v8v2.LJI(new C1734970v8m(this.x, LJIILLIIL(), (LightInteractiveReplyParams) null));
                    c1735060v8v2.LIZIZ(new C1737590vD0((View) this.a, this.y));
                    c1735060v8v2.LJII(new C1382170lxk(true, (String) null));
                    interactionService2.LIZJ(c1735060v8v2.LIZ());
                }
                LJIJJLI(LJIJ(), "click");
                IMProxy.get().getInteractionService().LJ(this.D, LJIILJJIL(), true);
                LJJI();
                Boolean bool = this.B;
                if (bool != null) {
                    LIZ(bool.booleanValue());
                }
                if (this instanceof C19444710va) {
                    LJIJJLI(LJIJ(), "show");
                    return;
                }
                return;
            }
            if (ILightInteractionService.CC.isSupportScene(this.D)) {
                if (this.d != null && this.b != null) {
                    String str = "video_like_list";
                    String str2 = "click_button";
                    if (!"video_like_list".equals(this.D)) {
                        if ("video_scan_list".equals(this.D)) {
                            str = "video_play_list";
                        } else {
                            str = "profile_visitor_list";
                            if (!"profile_visitor_list".equals(this.D)) {
                                str = "friends_like_list";
                                if ("friends_like_list".equals(this.D)) {
                                    str2 = "friends_like_list";
                                } else {
                                    str = "video_favourite_list";
                                    if (!"video_favourite_list".equals(this.D)) {
                                        str = "light_entry_default";
                                        str2 = "light_entry_click";
                                    }
                                }
                            }
                        }
                    }
                    Boolean bool2 = this.B;
                    if (bool2 == null) {
                        BooleanValue = 0;
                    } else {
                        BooleanValue = bool2.booleanValue();
                    }
                    HashMap map2 = new HashMap();
                    Aweme aweme2 = this.u;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    }
                    map2.put("fw_group_id", aid);
                    map2.put("friend_user_id", C2253641D2p.LIZIZ.LJIIIZ(this.u, true));
                    IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                    EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra();
                    businessExtra.setExtStatus(Integer.valueOf((int) BooleanValue));
                    C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                    c0lkr.LIZIZ = this.d.getUid();
                    c0lkr.LJI = str;
                    c0lkr.LJII = str2;
                    c0lkr.LJIIIIZZ = businessExtra;
                    c0lkr.LIZIZ(map2);
                    iIMServiceCreateIIMServicebyMonsterPlugin.getConversationService().LJIILL(this.b, c0lkr.LIZ(), null);
                }
            } else {
                LJIIL();
            }
            LJIJJLI(LJIJ(), "click");
            return;
        }
        super.LJIIJ(user);
    }

    public final void LJIJJLI(final int i, final String str) {
        int i2;
        if (TextUtils.equals(str, "show")) {
            if (System.currentTimeMillis() - this.C < 700) {
                return;
            }
            this.C = System.currentTimeMillis();
            i2 = CameraPositionSearchWaitTime.DEFAULT;
        } else {
            i2 = 1;
        }
        Task.delay(i2).continueWith(new Continuation() { // from class: X.10vZ
            @Override // bolts.Continuation
            public final Object then(Task task) {
                String str2;
                int i3;
                FollowAndMessageBlock followAndMessageBlock = this.a;
                String str3 = str;
                int i4 = i;
                followAndMessageBlock.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (followAndMessageBlock.B != null && IMProxy.get().getUserActiveStatusService().LJFF()) {
                    if (followAndMessageBlock.B.booleanValue()) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                } else {
                    str2 = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                String str4 = followAndMessageBlock.x;
                eventMapBuilderNewBuilder.appendParam("enter_from", followAndMessageBlock.w);
                eventMapBuilderNewBuilder.appendParam("enter_method", str4);
                eventMapBuilderNewBuilder.appendParam("event_type", str3);
                eventMapBuilderNewBuilder.appendParam("tab_name", followAndMessageBlock.c.getTabName());
                if (followAndMessageBlock.B != null) {
                    eventMapBuilderNewBuilder.appendParam("is_online", str2);
                }
                if ("homepage_familiar".equals(followAndMessageBlock.w)) {
                    if (followAndMessageBlock.u.getVideo() != null && !C21629519e6.LJJJJLL(followAndMessageBlock.u)) {
                        i3 = 0;
                    } else {
                        i3 = 1;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_self", i3);
                }
                if (followAndMessageBlock instanceof C19444710va) {
                    eventMapBuilderNewBuilder.appendParam("is_friend_watching", C2253641D2p.LIZIZ.LJJZ(followAndMessageBlock.u));
                    eventMapBuilderNewBuilder.appendParam("type", i4);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("reply_friend_im", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock", "com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock", "lambda$logEvent$2", "(Ljava/lang/String;ILbolts/Task;)Ljava/lang/Object;", "0");
                return null;
            }
        });
    }

    public void LJIL(int i, int i2) throws Resources.NotFoundException {
        if (LJIILL()) {
            this.a.LJIIIZ(i, i2);
        } else {
            if (i == 2) {
                this.A = false;
                LJJI();
                LJIJJLI(LJIJ(), "show");
                return;
            }
            this.a.LJIIIZ(i, i2);
        }
    }

    public FollowAndMessageBlock(InterfaceC1382030lxW interfaceC1382030lxW, InterfaceC19442910vI interfaceC19442910vI) {
        super(interfaceC1382030lxW, interfaceC19442910vI, false);
        this.v = Boolean.FALSE;
        this.w = "";
        this.x = "";
        this.y = null;
        this.A = false;
        this.B = null;
        this.C = 0L;
        this.D = "";
        this.E = true;
        this.F = null;
        this.G = false;
        this.I = false;
        this.f10948J = false;
        this.K = null;
    }

    public FollowAndMessageBlock(CustomBgFollowUserBtn customBgFollowUserBtn, C19444510vY c19444510vY, Function0 function0) {
        super(customBgFollowUserBtn, c19444510vY, function0);
        this.v = Boolean.FALSE;
        this.w = "";
        this.x = "";
        this.y = null;
        this.A = false;
        this.B = null;
        this.C = 0L;
        this.D = "";
        this.E = true;
        this.F = null;
        this.G = false;
        this.I = false;
        this.f10948J = false;
        this.K = null;
    }

    public static void LJJIFFI(int i, InterfaceC19444010vT interfaceC19444010vT, boolean z) {
        if (IMProxy.get().getExperimentService().LJJIJIIJI() && interfaceC19444010vT != null && !IMProxy.get().getExperimentService().LIZIZ(null) && !z) {
            if (i != 2) {
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LIZ().getClass();
                interfaceC19444010vT.LIZIZ(R.id.bhm);
                CommentServiceImpl.LLLL().LIZ().getClass();
                interfaceC19444010vT.LIZJ(R.id.bhi);
                return;
            }
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LIZ().getClass();
            interfaceC19444010vT.LIZJ(R.id.bhm);
            CommentServiceImpl.LLLL().LIZ().getClass();
            interfaceC19444010vT.LIZIZ(R.id.bhi);
        }
    }

    @Override // X.InterfaceC19446610vt
    public final void LIZIZ(Aweme aweme, String str, boolean z, String str2) {
        if (aweme == null) {
            this.u = new Aweme();
        } else {
            this.u = aweme;
        }
        this.w = str;
        this.x = str2;
        this.v = Boolean.valueOf(z);
    }
}

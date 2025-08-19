package com.ss.android.ugc.aweme.im.sdk.group.viewholder;

import X.AbstractC396590Fa2;
import X.C0FXC;
import X.C1435805cv;
import X.C1712550uYc;
import X.C1712560uYd;
import X.C1723450uqC;
import X.C1724400urj;
import X.C1730320v1H;
import X.C1740710vI2;
import X.C1866710yZG;
import X.C20433414qf;
import X.C375730EhU;
import X.C396370FZg;
import X.C397260Fb7;
import X.C397650Fbk;
import X.C562980Lvp;
import Y.ACListenerS21S0200000_8;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.compatible.GroupMemberTagComponent2;
import com.ss.android.ugc.aweme.im.group.api.exp.IMCreateGroupPanelDataConfigExp;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.GroupSilentSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagContainer;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagHelper;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagView;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.exview.ExTextView;
import com.ss.android.ugc.exview.ImAvatarImageView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* loaded from: classes54.dex */
public final class GroupMemberSelectViewHolder extends AbstractC396590Fa2<IMContact> {
    public final GroupMemberTagContainer A;
    public final DmtTextView B;
    public final ConstraintLayout C;
    public final DmtTextView D;
    public final DmtTextView E;
    public final RemoteImageView F;
    public final RemoteImageView G;
    public final ExTextView H;
    public final DuxTextView I;

    /* renamed from: J, reason: collision with root package name */
    public IMMember f10731J;
    public final Lazy K;
    public final GroupMemberListViewModel r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10732t;
    public final View u;
    public final DuxTextView v;
    public final ImageView w;
    public final ImageView x;
    public final ImageView y;
    public final DmtTextView z;

    public final void onViewAttachedToWindow() {
        BaseImComponent baseImComponentLJIILJJIL;
        Set<String> set;
        Set<String> set2;
        String uidS;
        IMMember iMMember;
        String uidS2;
        BaseImComponent baseImComponent;
        GroupMemberListViewModel groupMemberListViewModel = this.r;
        String uidS3 = null;
        if (groupMemberListViewModel != null && (baseImComponent = groupMemberListViewModel.v) != null) {
            baseImComponentLJIILJJIL = baseImComponent.LJIILJJIL(GroupMemberTagComponent2.class);
        } else {
            baseImComponentLJIILJJIL = null;
        }
        GroupMemberTagComponent2 groupMemberTagComponent2 = (GroupMemberTagComponent2) baseImComponentLJIILJJIL;
        if (groupMemberTagComponent2 != null && (iMMember = this.f10731J) != null && (uidS2 = iMMember.getUidS()) != null && iMMember.getLiveSubscriptionInfo() != null && !groupMemberTagComponent2.j.contains(uidS2)) {
            String str = groupMemberTagComponent2.g;
            HashMap map = new HashMap();
            map.put("conversation_id", str);
            map.put("expired_user_id", uidS2);
            C1866710yZG.LJFF("livesdk_livevip_anchor_group_exipred_member_show", map);
            groupMemberTagComponent2.j.add(uidS2);
        }
        GroupMemberListViewModel groupMemberListViewModel2 = this.r;
        if (groupMemberListViewModel2 != null && (set = groupMemberListViewModel2.E) != null) {
            IMMember iMMember2 = this.f10731J;
            if (iMMember2 != null) {
                uidS3 = iMMember2.getUidS();
            }
            if (!CollectionsKt___CollectionsKt.contains(set, uidS3)) {
                GroupMemberListViewModel groupMemberListViewModel3 = this.r;
                if (groupMemberListViewModel3 != null && (set2 = groupMemberListViewModel3.E) != null) {
                    IMMember iMMember3 = this.f10731J;
                    if (iMMember3 == null || (uidS = iMMember3.getUidS()) == null) {
                        uidS = "";
                    }
                    set2.add(uidS);
                }
                this.A.LIZJ();
            }
        }
    }

    public final boolean o2(IMMember iMMember) {
        Conversation conversation;
        GroupMemberListViewModel groupMemberListViewModel = this.r;
        if (groupMemberListViewModel != null) {
            conversation = groupMemberListViewModel.B;
        } else {
            conversation = null;
        }
        return C1724400urj.LIZ(iMMember, conversation, this.B);
    }

    public final boolean p2(IMMember iMMember) {
        GroupMemberListViewModel groupMemberListViewModel = this.r;
        if (groupMemberListViewModel != null && groupMemberListViewModel.f == 15) {
            DmtTextView dmtTextView = this.z;
            if (dmtTextView != null) {
                ViewExtensionsKt.makeGone(dmtTextView);
            }
            return false;
        }
        return C1724400urj.LIZLLL(iMMember, this.z, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GroupMemberSelectViewHolder(ViewGroup parent, Fragment fragment, GroupMemberListViewModel groupMemberListViewModel) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d190d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
        this.r = groupMemberListViewModel;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(fragment, 281));
        this.f10732t = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(fragment, 282));
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zub);
        this.v = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vz6);
        this.w = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lp__res_0x7f0a4f61);
        this.x = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ntz);
        this.y = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nt3);
        this.z = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j___res_0x7f0a45a7);
        this.A = (GroupMemberTagContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j_x);
        this.B = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j_u_res_0x7f0a45e7);
        this.C = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dz8);
        this.D = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j_v_res_0x7f0a45e8);
        this.E = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kng);
        this.F = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.r4e);
        this.G = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zev);
        this.H = (ExTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wex);
        this.I = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jk__res_0x7f0a4195);
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 283));
    }

    @Override // X.AbstractC396590Fa2
    public final void h2(int i, Object obj, Object obj2) {
        IMMember iMMember;
        boolean z;
        ImAvatarImageView imAvatarImageView;
        List<IMContact> listEmptyList;
        boolean z2;
        List<? extends IMContact> list;
        boolean z3;
        int type;
        String string;
        List<C397260Fb7> listLIZIZ;
        C397260Fb7 c397260Fb7;
        int i2;
        int i3;
        int i4;
        Conversation conversation;
        Conversation conversation2;
        int i5;
        Conversation conversation3;
        Conversation conversation4;
        Conversation conversation5;
        GroupMemberListViewModel groupMemberListViewModel;
        Conversation conversation6;
        Conversation conversation7;
        int i6;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        List<? extends IMContact> list2;
        boolean z4;
        AvatarImageView avatarImageView;
        ImAvatarImageView imAvatarImageView2;
        IMContact item = (IMContact) obj;
        IMContact iMContact = (IMContact) obj2;
        Intrinsics.checkNotNullParameter(item, "item");
        UrlModel urlModelLIZJ = C0FXC.LIZJ(item);
        if (urlModelLIZJ == null) {
            urlModelLIZJ = item.getDisplayAvatar();
        }
        CharSequence text = null;
        if (urlModelLIZJ != null) {
            AvatarImageView avatarImageView2 = this.e;
            if (!(avatarImageView2 instanceof ImAvatarImageView)) {
                avatarImageView2 = null;
            }
            ImFrescoHelper.LIZ(avatarImageView2, urlModelLIZJ, "GroupMemberSelectViewHolder");
        } else {
            this.e.setActualImageResource(R.drawable.im_ic_img_signin_defaultavatar);
        }
        if (item instanceof IMMember) {
            iMMember = (IMMember) item;
        } else {
            iMMember = null;
        }
        if (iMMember != null && iMMember.isAI()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.y.setVisibility(0);
            AvatarImageView avatarImageView3 = this.e;
            if ((avatarImageView3 instanceof ImAvatarImageView) && (imAvatarImageView2 = (ImAvatarImageView) avatarImageView3) != null) {
                imAvatarImageView2.LJIIL(7.5f, 3.0f, true);
            }
            C562980Lvp.LIZ(this.itemView.getContext(), this.y);
        } else {
            this.y.setVisibility(8);
            AvatarImageView avatarImageView4 = this.e;
            if ((avatarImageView4 instanceof ImAvatarImageView) && (imAvatarImageView = (ImAvatarImageView) avatarImageView4) != null) {
                imAvatarImageView.LJIIL(0.0f, 2.0f, false);
            }
        }
        GroupMemberListViewModel groupMemberListViewModel2 = this.r;
        if (groupMemberListViewModel2 != null && groupMemberListViewModel2.f == 15 && (avatarImageView = this.e) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS21S0200000_8(item, this, 32));
        }
        this.h.setText(item.getDisplayName());
        C1435805cv.LIZIZ(this.e, this.h.getText().toString());
        this.i.setVisibility(8);
        if (Intrinsics.areEqual(this.f10732t.getValue(), "source_chat_room")) {
            View view = this.c;
            view.setBackground(ContextCompat.getDrawable(view.getContext(), R.color.transparent));
            this.u.setBackground(ContextCompat.getDrawable(this.c.getContext(), R.color.transparent));
            this.j.setBackground(ContextCompat.getDrawable(this.c.getContext(), R.color.transparent));
        }
        IMMember iMMember2 = (IMMember) item;
        this.f10731J = iMMember2;
        boolean z5 = iMContact instanceof IMMember;
        GroupMemberListViewModel groupMemberListViewModel3 = this.r;
        if (groupMemberListViewModel3 == null || (listEmptyList = groupMemberListViewModel3.pl1()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        GroupMemberListViewModel groupMemberListViewModel4 = this.r;
        if (groupMemberListViewModel4 != null && groupMemberListViewModel4.rl1()) {
            m2();
            Iterator<T> it = listEmptyList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((IMContact) it.next()).userEquals(iMMember2)) {
                        z4 = true;
                        break;
                    }
                } else {
                    z4 = false;
                    break;
                }
            }
            ImageView imageView = this.k;
            if (imageView != null) {
                imageView.setSelected(z4);
            }
        } else {
            k2();
            ImageView imageView2 = this.k;
            if (imageView2 != null) {
                imageView2.setSelected(false);
            }
        }
        GroupMemberListViewModel groupMemberListViewModel5 = this.r;
        if (groupMemberListViewModel5 != null && (list2 = groupMemberListViewModel5.w) != null && list2.contains(item)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.c.setEnabled(false);
            ImageView imageView3 = this.k;
            if (imageView3 != null) {
                imageView3.setSelected(true);
            }
            ImageView imageView4 = this.k;
            if (imageView4 != null) {
                imageView4.setEnabled(false);
            }
            this.e.setEnabled(false);
            this.c.setAlpha(0.34f);
        } else {
            GroupMemberListViewModel groupMemberListViewModel6 = this.r;
            if (groupMemberListViewModel6 != null && (list = groupMemberListViewModel6.x) != null && list.contains(item)) {
                this.c.setEnabled(true);
                ImageView imageView5 = this.k;
                if (imageView5 != null) {
                    imageView5.setEnabled(false);
                }
                this.e.setEnabled(false);
                this.c.setAlpha(0.34f);
            } else {
                this.c.setEnabled(true);
                ImageView imageView6 = this.k;
                if (imageView6 != null) {
                    imageView6.setEnabled(true);
                }
                this.e.setEnabled(true);
                this.c.setAlpha(1.0f);
            }
        }
        l2();
        GroupMemberListViewModel groupMemberListViewModel7 = this.r;
        if (groupMemberListViewModel7 != null && groupMemberListViewModel7.f == 10) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && iMMember2.getType() == 12) {
            this.u.setVisibility(0);
            this.w.setVisibility(8);
            this.v.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114149));
        } else {
            GroupMemberListViewModel groupMemberListViewModel8 = this.r;
            if (groupMemberListViewModel8 != null && (groupMemberListViewModel8.f == 14 || groupMemberListViewModel8.f == 18 || groupMemberListViewModel8.f == 19 || groupMemberListViewModel8.f == 15)) {
                this.u.setVisibility(0);
                this.w.setVisibility(8);
                GroupMemberListViewModel groupMemberListViewModel9 = this.r;
                if (groupMemberListViewModel9 != null && groupMemberListViewModel9.sl1()) {
                    type = iMMember2.getRelationListItemTypeWhenSearch();
                } else {
                    type = iMMember2.getType();
                }
                if (type != 28) {
                    switch (type) {
                        case 12:
                            this.v.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114149));
                            break;
                        case 13:
                            this.v.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141b5));
                            break;
                        case 14:
                            this.v.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114153));
                            break;
                        case 15:
                            GroupMemberListViewModel groupMemberListViewModel10 = this.r;
                            if (groupMemberListViewModel10 != null) {
                                i3 = groupMemberListViewModel10.y;
                                i4 = groupMemberListViewModel10.z;
                            } else {
                                i3 = 0;
                                i4 = 0;
                            }
                            int i7 = i3 + i4;
                            Member member = iMMember2.getMember();
                            if (member != null && member.getRole() == GroupRole.OWNER.getValue()) {
                                this.v.setText(this.itemView.getContext().getString(R.string.__res_0x7f11413d, Integer.valueOf(i7)));
                                break;
                            } else {
                                this.v.setText(this.itemView.getContext().getString(R.string.__res_0x7f11414a, Integer.valueOf(i7)));
                                break;
                            }
                            break;
                        case 16:
                            GroupMemberListViewModel groupMemberListViewModel11 = this.r;
                            if (groupMemberListViewModel11 != null) {
                                i2 = groupMemberListViewModel11.A;
                            } else {
                                i2 = 0;
                            }
                            this.v.setText(this.itemView.getContext().getString(R.string.__res_0x7f114154, Integer.valueOf(i2)));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            int iInActiveStageIndex = iMMember2.inActiveStageIndex();
                            DuxTextView duxTextView = this.v;
                            C375730EhU c375730EhULIZ = C1730320v1H.LIZ();
                            if (c375730EhULIZ == null || (listLIZIZ = c375730EhULIZ.LIZIZ()) == null || (c397260Fb7 = listLIZIZ.get(iInActiveStageIndex)) == null || (string = c397260Fb7.LIZIZ()) == null) {
                                string = this.itemView.getContext().getString(R.string.__res_0x7f113f48);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            }
                            duxTextView.setText(string);
                            break;
                        default:
                            this.u.setVisibility(8);
                            break;
                    }
                } else {
                    C562980Lvp.LIZIZ(this.v);
                }
            } else {
                IMUser imUser = iMMember2.getImUser();
                if (imUser != null && imUser.getType() == 18 && iMContact == null) {
                    this.u.setVisibility(0);
                    this.w.setVisibility(8);
                    if (Intrinsics.areEqual(this.f10732t.getValue(), "source_chat_room")) {
                        this.v.setVisibility(0);
                        this.v.setText(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1143cf));
                    } else {
                        this.v.setVisibility(8);
                    }
                } else {
                    this.u.setVisibility(8);
                }
            }
        }
        GroupMemberListViewModel groupMemberListViewModel12 = this.r;
        if (groupMemberListViewModel12 != null) {
            conversation = groupMemberListViewModel12.B;
        } else {
            conversation = null;
        }
        CharSequence text2 = "";
        if (ConversationExtKt.LLJLLIL(conversation)) {
            this.z.setVisibility(8);
            this.C.setVisibility(8);
            this.B.setVisibility(8);
            this.D.setVisibility(8);
            this.E.setVisibility(8);
            this.F.setVisibility(8);
            this.G.setVisibility(8);
            GroupMemberListViewModel groupMemberListViewModel13 = this.r;
            if (groupMemberListViewModel13 != null && (groupMemberListViewModel13.f == 14 || groupMemberListViewModel13.f == 18 || groupMemberListViewModel13.f == 15)) {
                GroupMemberTagContainer groupMemberTagContainer = this.A;
                Set<String> set = GroupMemberTagHelper.LIZ;
                if (groupMemberListViewModel13 == null || (str4 = groupMemberListViewModel13.f10742t) == null) {
                    str4 = "";
                }
                List<UserTagModel> listLIZJ = GroupMemberTagHelper.LIZJ(str4, iMMember2, CollectionsKt__CollectionsKt.listOf((Object[]) new GroupMemberTagHelper.TagType[]{GroupMemberTagHelper.TagType.IDENTITY, GroupMemberTagHelper.TagType.MEMBER_TAG}));
                C1712560uYd c1712560uYd = new C1712560uYd();
                c1712560uYd.LIZIZ(GroupMemberTagView.f);
                c1712560uYd.LIZ.LIZJ = true;
                GroupMemberListViewModel groupMemberListViewModel14 = this.r;
                if (groupMemberListViewModel14 == null || (str5 = groupMemberListViewModel14.f10742t) == null) {
                    str5 = "";
                }
                C1712550uYc c1712550uYc = c1712560uYd.LIZ;
                c1712550uYc.LIZLLL = str5;
                c1712550uYc.LJ = iMMember2;
                C1712550uYc c1712550uYc2 = c1712560uYd.LIZ;
                c1712550uYc2.LJFF = "group_member_list";
                groupMemberTagContainer.LIZ(listLIZJ, c1712550uYc2);
            }
        } else {
            GroupMemberListViewModel groupMemberListViewModel15 = this.r;
            if (groupMemberListViewModel15 != null && ((groupMemberListViewModel15.f == 14 || groupMemberListViewModel15.f == 18) && ConversationExtKt.LIZJ(groupMemberListViewModel15.B))) {
                ConstraintLayout constraintLayout = this.C;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(8);
                }
                p2(iMMember2);
                o2(iMMember2);
                GroupMemberListViewModel groupMemberListViewModel16 = this.r;
                if (groupMemberListViewModel16 != null) {
                    conversation7 = groupMemberListViewModel16.B;
                } else {
                    conversation7 = null;
                }
                C1724400urj.LIZIZ(iMMember2, conversation7, 2, this.E, this.F, this.G, null);
            } else {
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                GroupMemberListViewModel groupMemberListViewModel17 = this.r;
                if (groupMemberListViewModel17 != null) {
                    conversation2 = groupMemberListViewModel17.B;
                    i5 = groupMemberListViewModel17.f;
                } else {
                    conversation2 = null;
                    i5 = 0;
                }
                if (GroupConfigsManager.LJJIII(conversation2, i5)) {
                    this.z.setVisibility(8);
                    this.C.setVisibility(8);
                    this.B.setVisibility(8);
                    Iterator it2 = ((List) this.K.getValue()).iterator();
                    int i8 = 0;
                    while (it2.hasNext() && (!((Boolean) ((Function1) ((KFunction) it2.next())).invoke(iMMember2)).booleanValue() || (i8 = i8 + 1) < 2)) {
                    }
                } else {
                    GroupMemberListViewModel groupMemberListViewModel18 = this.r;
                    if (groupMemberListViewModel18 != null) {
                        conversation3 = groupMemberListViewModel18.B;
                    } else {
                        conversation3 = null;
                    }
                    if (ConversationExtKt.LJ(conversation3)) {
                        GroupMemberListViewModel groupMemberListViewModel19 = this.r;
                        if (groupMemberListViewModel19 != null) {
                            conversation4 = groupMemberListViewModel19.B;
                        } else {
                            conversation4 = null;
                        }
                        if (!Intrinsics.areEqual(ConversationExtKt.LJJJLZIJ(conversation4), "official_group")) {
                            p2(iMMember2);
                            GroupMemberListViewModel groupMemberListViewModel20 = this.r;
                            if (groupMemberListViewModel20 != null) {
                                conversation5 = groupMemberListViewModel20.B;
                            } else {
                                conversation5 = null;
                            }
                            if (ConversationExtKt.LIZJ(conversation5) && (groupMemberListViewModel = this.r) != null && groupMemberListViewModel.f == 15) {
                                this.C.setVisibility(8);
                                GroupMemberListViewModel groupMemberListViewModel21 = this.r;
                                if (groupMemberListViewModel21 != null) {
                                    conversation6 = groupMemberListViewModel21.B;
                                } else {
                                    conversation6 = null;
                                }
                                C1724400urj.LIZIZ(iMMember2, conversation6, 2, this.E, this.F, this.G, null);
                            }
                            if (!(this.s.getValue() instanceof GroupSilentSelectFragment)) {
                                o2(iMMember2);
                            }
                        }
                    }
                }
            }
        }
        ExTextView exTextView = this.H;
        String roleTag = iMMember2.getRoleTag();
        if (roleTag != null && roleTag.length() > 0) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        exTextView.setVisibility(i6);
        this.H.setText(iMMember2.getRoleTag());
        this.H.setEllipsize(null);
        TextView textView = this.h;
        Intrinsics.checkNotNullExpressionValue(textView, "<get-mNameTv>(...)");
        DmtTextView dmtTextView = this.i;
        Intrinsics.checkNotNullExpressionValue(dmtTextView, "<get-mDetailTv>(...)");
        DmtTextView dmtTextView2 = this.j;
        ImageView imageView7 = this.g;
        Intrinsics.checkNotNullExpressionValue(imageView7, "<get-mVerifyIv>(...)");
        GroupMemberListViewModel groupMemberListViewModel22 = this.r;
        if (groupMemberListViewModel22 != null) {
            str = groupMemberListViewModel22.f10742t;
        } else {
            str = null;
        }
        C396370FZg.LIZ(item, iMContact, textView, dmtTextView, dmtTextView2, imageView7, groupMemberListViewModel22, str);
        GroupMemberListViewModel groupMemberListViewModel23 = this.r;
        if (groupMemberListViewModel23 != null && groupMemberListViewModel23.f == 35) {
            this.h.setText(iMMember2.getNickName());
        }
        if (GroupMemberManager.LJ.contains(iMMember2.getSecUid()) && this.g.getVisibility() != 0) {
            this.x.setVisibility(0);
        } else {
            this.x.setVisibility(8);
        }
        this.I.setVisibility(8);
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        GroupMemberListViewModel groupMemberListViewModel24 = this.r;
        if (groupMemberListViewModel24 != null) {
            str2 = groupMemberListViewModel24.f10742t;
        } else {
            str2 = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(str2);
        if (IMCreateGroupPanelDataConfigExp.LIZ() && conversationLJII != null && ConversationExtKt.LLJILLL(conversationLJII) && (item instanceof IMMember) && iMMember2.getImUser() != null) {
            this.i.setVisibility(8);
            IMUser imUser2 = iMMember2.getImUser();
            Intrinsics.checkNotNull(imUser2);
            C397650Fbk.LIZ(imUser2, this.I, true);
        }
        View view2 = this.c;
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.h.getText());
        sb.append((char) 65292);
        DmtTextView mIdentityTag = this.z;
        Intrinsics.checkNotNullExpressionValue(mIdentityTag, "mIdentityTag");
        if (!ViewExtensionsKt.isVisibile(mIdentityTag)) {
            text = "";
        } else {
            DmtTextView dmtTextView3 = this.z;
            if (dmtTextView3 != null) {
                text = dmtTextView3.getText();
            }
        }
        sb.append((Object) text);
        sb.append(", ");
        DmtTextView mStatusTvTag = this.B;
        Intrinsics.checkNotNullExpressionValue(mStatusTvTag, "mStatusTvTag");
        if (ViewExtensionsKt.isVisibile(mStatusTvTag)) {
            text2 = this.B.getText();
        }
        sb.append((Object) text2);
        sb.append((char) 65292);
        ImageView imageView8 = this.k;
        if (imageView8 != null && imageView8.isSelected()) {
            str3 = "已";
        } else {
            str3 = "未";
        }
        sb.append(str3);
        sb.append("选中");
        C1435805cv.LIZIZ(view2, sb.toString());
    }
}

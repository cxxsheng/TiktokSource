package com.ss.android.ugc.aweme.im.sdk.group.viewholder;

import X.AbstractC396590Fa2;
import X.C0FEA;
import X.C1435805cv;
import X.C15NY;
import X.C1740710vI2;
import X.C1749930vWu;
import X.C1849310y7C;
import X.C1858640yMF;
import X.C194978119x;
import X.C20553215Nv;
import X.C396420FZl;
import X.C396430FZm;
import X.C398590FdG;
import X.C555440Ljf;
import X.InterfaceC1861020yQ5;
import Y.ACListenerS45S0100000_8;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public final class GroupSelectViewHolder extends AbstractC396590Fa2<IMContact> {
    public final Lazy A;
    public final LifecycleOwner r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10733t;
    public final DmtTextView u;
    public final DmtTextView v;
    public final View w;
    public final DmtTextView x;
    public final ImageView y;
    public final ActiveStatusViewHolderHolder z;

    public final C396420FZl o2() {
        return (C396420FZl) this.A.getValue();
    }

    public final GroupListViewModel p2() {
        return (GroupListViewModel) this.f10733t.getValue();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GroupSelectViewHolder(LifecycleOwner owner, ViewGroup parent, boolean z) throws Throwable {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1913, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
        this.r = owner;
        this.s = z;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GroupListViewModel.class);
        this.f10733t = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 13));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e90);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.u = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iq6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.v = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zub);
        this.x = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vz6);
        this.y = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lp__res_0x7f0a4f61);
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        this.z = C396430FZm.LIZ().LJ(this.l, UserActiveFetchScene.SHARE_PULL, parent.getContext());
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 284));
    }

    @Override // X.AbstractC396590Fa2
    public final void h2(int i, Object obj, Object obj2) {
        String keyword;
        boolean zRl1;
        List<IMContact> listEmptyList;
        GroupListViewModel groupListViewModelP2;
        boolean z;
        int iOl1;
        int iQl1;
        List arrayList;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        IMContact item = (IMContact) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        AvatarImageView avatarImageView = this.e;
        Intrinsics.checkNotNullExpressionValue(avatarImageView, "<get-mAvatarIv>(...)");
        C1749930vWu.LJII(avatarImageView, item);
        C555440Ljf c555440Ljf = new C555440Ljf(this.e);
        c555440Ljf.LIZ("cause_GroupSelectViewHolder");
        c555440Ljf.LIZ.setUrlModel(item.getDisplayAvatar());
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        this.i.setVisibility(8);
        IMConversation c = (IMConversation) item;
        GroupListViewModel groupListViewModelP22 = p2();
        if (groupListViewModelP22 != null) {
            keyword = groupListViewModelP22.nl1();
        } else {
            keyword = "";
        }
        TextView textView = this.h;
        Intrinsics.checkNotNullExpressionValue(textView, "<get-mNameTv>(...)");
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (keyword.length() == 0) {
            textView.setText(c.getConversationName());
        } else {
            if (c.getSearchType() == 5) {
                keyword = C194978119x.LIZIZ(c.getConversationName(), c.getPinYinName(), c.getInitialName(), keyword);
                Intrinsics.checkNotNullExpressionValue(keyword, "convertPinyinToHanzi(...)");
            }
            String conversationName = c.getConversationName();
            Intrinsics.checkNotNullExpressionValue(conversationName, "getConversationName(...)");
            C398590FdG.LJFF(textView, conversationName, keyword, 0, true);
        }
        if (c.getConversationMemberCount() > 0) {
            this.u.setText(" " + C1740710vI2.LIZJ().getString(R.string.__res_0x7f11414d, Integer.valueOf(c.getConversationMemberCount())));
        }
        GroupListViewModel groupListViewModelP23 = p2();
        if (groupListViewModelP23 != null) {
            zRl1 = groupListViewModelP23.rl1();
        } else {
            zRl1 = false;
        }
        GroupListViewModel groupListViewModelP24 = p2();
        if (groupListViewModelP24 == null || (listEmptyList = groupListViewModelP24.pl1()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (zRl1) {
            m2();
            ImageView imageView = this.k;
            if (imageView != null) {
                imageView.setSelected(listEmptyList.contains(c));
            }
        } else {
            k2();
            ImageView imageView2 = this.k;
            if (imageView2 != null) {
                imageView2.setSelected(false);
            }
        }
        l2();
        View view = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) this.h.getText());
        sb.append(',');
        sb.append((Object) this.u.getText());
        sb.append(',');
        sb.append(this.c.getContext().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(view, StringBuilderCache.release(sb));
        ActiveStatusViewHolderHolder activeStatusViewHolderHolder = this.z;
        if (activeStatusViewHolderHolder != null) {
            activeStatusViewHolderHolder.LIZ(item, null);
        }
        if (this.s) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tgh).setVisibility(0);
        }
        if (o2().hasInflate()) {
            o2().setVisibility(8);
        }
        GroupListViewModel groupListViewModelP25 = p2();
        if ((groupListViewModelP25 == null || !groupListViewModelP25.sl1()) && (groupListViewModelP2 = p2()) != null && groupListViewModelP2.f == 29) {
            if (c.getType() == 8) {
                this.w.setVisibility(0);
                this.y.setVisibility(8);
                this.x.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114510));
            } else if (c.getType() == 10) {
                this.w.setVisibility(0);
                this.y.setVisibility(8);
                this.x.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114513));
            } else if (c.getType() == 25) {
                this.w.setVisibility(0);
                this.y.setVisibility(8);
                if (p2() != null) {
                    if (!o2().hasInflate()) {
                        o2().tryInflate();
                    }
                    o2().setVisibility(0);
                    C396420FZl c396420FZlO2 = o2();
                    GroupListViewModel groupListViewModelP26 = p2();
                    if (groupListViewModelP26 != null && groupListViewModelP26.Cl1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView3 = c396420FZlO2.a;
                    if (imageView3 != null) {
                        imageView3.setSelected(z);
                    }
                    View view2 = this.w;
                    if (view2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS45S0100000_8(this, 59));
                    }
                    this.x.setVisibility(0);
                    GroupListViewModel groupListViewModelP27 = p2();
                    if (groupListViewModelP27 != null && groupListViewModelP27.ql1() > 0) {
                        DmtTextView dmtTextView = this.x;
                        GroupListViewModel groupListViewModelP28 = p2();
                        if (groupListViewModelP28 != null) {
                            iQl1 = groupListViewModelP28.ql1();
                        } else {
                            iQl1 = 0;
                        }
                        dmtTextView.setText(C0FEA.LIZIZ(R.string.__res_0x7f113f7c, Integer.valueOf(iQl1)));
                    } else {
                        DmtTextView dmtTextView2 = this.x;
                        GroupListViewModel groupListViewModelP29 = p2();
                        if (groupListViewModelP29 != null) {
                            iOl1 = groupListViewModelP29.ol1();
                        } else {
                            iOl1 = 0;
                        }
                        dmtTextView2.setText(C0FEA.LIZIZ(R.string.__res_0x7f113f7b, Integer.valueOf(iOl1)));
                    }
                } else {
                    this.w.setVisibility(8);
                }
            } else {
                this.w.setVisibility(8);
            }
        } else {
            this.w.setVisibility(8);
        }
        GroupListViewModel groupListViewModelP210 = p2();
        if (groupListViewModelP210 == null || (arrayList = groupListViewModelP210.H) == null) {
            arrayList = new ArrayList();
        }
        if (arrayList.contains(item)) {
            this.c.setEnabled(false);
            ImageView imageView4 = this.k;
            if (imageView4 != null) {
                imageView4.setSelected(true);
            }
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
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getHostEnv().LJIIZILJ().getClass();
        if (C1858640yMF.LJIILL) {
            this.v.setVisibility(8);
            InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.n;
            if (interfaceC1861020yQ5 != null) {
                interfaceC1861020yQ5.setViewVisibility(8);
            }
            String conversationId = c.getConversationId();
            if (conversationId != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y_m)) != null) {
                if (this.n == null) {
                    this.n = C20553215Nv.LIZIZ.LJIILLIIL();
                }
                StreakUIConfigParams.Companion.getClass();
                C1849310y7C c1849310y7C = new C1849310y7C();
                c1849310y7C.LIZ.setIconWidth(14);
                c1849310y7C.LIZ.setIconHeight(18);
                c1849310y7C.LIZ.setIcon2TextMargin(2);
                c1849310y7C.LIZ.setTextSizeSp(15);
                C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, conversationId, "has_join_group", false, c1849310y7C.LIZ, 32);
                this.v.setVisibility(8);
                InterfaceC1861020yQ5 interfaceC1861020yQ52 = this.n;
                if (interfaceC1861020yQ52 != null) {
                    interfaceC1861020yQ52.setViewVisibility(0);
                }
                if (platformAbility.getAccount().LJI()) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                InterfaceC1861020yQ5 interfaceC1861020yQ53 = this.n;
                if (interfaceC1861020yQ53 != null) {
                    interfaceC1861020yQ53.LIZ(c15ny);
                }
            }
        }
    }
}

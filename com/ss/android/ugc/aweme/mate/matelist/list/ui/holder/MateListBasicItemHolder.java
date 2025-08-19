package com.ss.android.ugc.aweme.mate.matelist.list.ui.holder;

import X.C1918960zvX;
import X.C19368510jI;
import X.C19373010k1;
import X.C19375010kL;
import X.C19375310kO;
import X.C19375510kQ;
import X.C375070EgQ;
import X.InterfaceC19372810jz;
import X.InterfaceC19373110k2;
import X.InterfaceC19374710kI;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzLayoutViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.mate.matelist.experiment.MateListShowSendMsgAndMoreSettings;
import com.ss.android.ugc.aweme.mate.matelist.list.ui.MateListItemLeftArea;
import com.ss.android.ugc.aweme.mate.matelist.list.ui.MateListItemRightArea;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public abstract class MateListBasicItemHolder extends EzLayoutViewHolder<C375070EgQ> {
    public MateListItemLeftArea b;
    public MateListItemRightArea c;
    public C375070EgQ d;
    public boolean e;
    public IUserActiveViewModel f;
    public UserVerify g;

    public abstract View h2(C19375010kL c19375010kL);

    public MateListBasicItemHolder() {
        super(R.layout.__res_0x7f0d1332);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onCreate() {
        Fragment fragment;
        super.onCreate();
        if (this.e) {
            return;
        }
        this.e = true;
        LifecycleOwner parent = getParent();
        if (parent != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C19375010kL c19375010kL = new C19375010kL(parent, new C19368510jI(context, parent));
            MateListItemLeftArea mateListItemLeftArea = (MateListItemLeftArea) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._383_res_0x7f0ac3e2);
            this.b = mateListItemLeftArea;
            if (mateListItemLeftArea != null) {
                mateListItemLeftArea.LIZ(c19375010kL);
            }
            MateListItemRightArea mateListItemRightArea = (MateListItemRightArea) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3_c_res_0x7f0ac417);
            if (((Boolean) MateListShowSendMsgAndMoreSettings.LIZ.getValue()).booleanValue()) {
                this.c = mateListItemRightArea;
                if (mateListItemRightArea != null) {
                    mateListItemRightArea.c = c19375010kL;
                    LifecycleOwner lifecycleOwner = c19375010kL.LIZ;
                    C19375310kO c19375310kO = null;
                    if ((lifecycleOwner instanceof Fragment) && (fragment = (Fragment) lifecycleOwner) != null && fragment.isAdded()) {
                        c19375310kO = (C19375310kO) ViewModelProviders.of(fragment).get(C19375310kO.class);
                    }
                    mateListItemRightArea.e = c19375310kO;
                }
            } else if (mateListItemRightArea != null) {
                mateListItemRightArea.setVisibility(8);
            }
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iwe);
            if (viewGroup != null) {
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                viewGroup.addView(h2(c19375010kL), layoutParams);
            }
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewExtensionFunctionsKt.onDebounceClick(500L, itemView, new ALambdaS922S0100000_38(this, 576));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C19375510kQ i2(com.ss.android.ugc.aweme.profile.model.User r6) {
        /*
            r5 = this;
            r4 = 0
            r1 = 1
            if (r6 == 0) goto L14
            boolean r0 = X.C19315810an.LJIIIZ(r6)
            if (r0 != r1) goto L14
        La:
            java.lang.String r3 = ""
            if (r1 != 0) goto L16
            X.10kQ r0 = new X.10kQ
            r0.<init>(r4, r3)
            return r0
        L14:
            r1 = 0
            goto La
        L16:
            androidx.lifecycle.LifecycleOwner r2 = r5.getParent()
            boolean r0 = r2 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L6d
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
        L20:
            com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel r0 = r5.f
            if (r0 != 0) goto L34
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(r4)
            com.ss.android.ugc.aweme.im.service.IImUserActiveService r1 = r0.getUserActiveStatusService()
            com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene r0 = com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene.FOLLOWING_LIST_PULL
            com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel r0 = r1.getUserViewModel(r2, r0)
            r5.f = r0
        L34:
            com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel r2 = r5.f
            if (r2 == 0) goto L49
            if (r6 == 0) goto L40
            java.lang.String r1 = r6.getSecUid()
            if (r1 != 0) goto L41
        L40:
            r1 = r3
        L41:
            com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene r0 = com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene.FOLLOWING_LIST_PULL
            kotlin.Pair r1 = r2.SE(r1, r4, r0)
            if (r1 != 0) goto L4f
        L49:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r3)
        L4f:
            java.lang.Object r0 = r1.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r2 = r0.booleanValue()
            java.lang.Object r0 = r1.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            X.10kQ r1 = new X.10kQ
            if (r0 == 0) goto L64
            r3 = r0
        L64:
            r1.<init>(r2, r3)
            com.ss.android.ugc.aweme.utils.UserVerify r0 = r5.g
            com.ss.android.ugc.aweme.friends.friendlist.FriendsListUtils.LIZLLL(r0)
            return r1
        L6d:
            r2 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.matelist.list.ui.holder.MateListBasicItemHolder.i2(com.ss.android.ugc.aweme.profile.model.User):X.10kQ");
    }

    public void j2(C375070EgQ item, int i, List<? extends Object> list) {
        String customVerify;
        String enterpriseVerifyReason;
        Integer numValueOf;
        String weiboVerify;
        UserCertInfo accountCertInfoStruct;
        User user;
        InterfaceC19374710kI<InterfaceC19373110k2, C19373010k1, InterfaceC19372810jz> interfaceC19374710kI;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        this.d = item;
        User user2 = item.LIZ;
        UrlModel avatarThumb = null;
        if (user2 != null) {
            avatarThumb = user2.getAvatarThumb();
            customVerify = user2.getCustomVerify();
            enterpriseVerifyReason = user2.getEnterpriseVerifyReason();
            numValueOf = Integer.valueOf(user2.getVerificationType());
            weiboVerify = user2.getWeiboVerify();
            accountCertInfoStruct = user2.getAccountCertInfoStruct();
        } else {
            customVerify = null;
            enterpriseVerifyReason = null;
            numValueOf = null;
            weiboVerify = null;
            accountCertInfoStruct = null;
        }
        this.g = new UserVerify(avatarThumb, customVerify, enterpriseVerifyReason, numValueOf, weiboVerify, accountCertInfoStruct);
        MateListItemLeftArea mateListItemLeftArea = this.b;
        if (mateListItemLeftArea != null && (user = item.LIZ) != null && (interfaceC19374710kI = mateListItemLeftArea.a) != null) {
            interfaceC19374710kI.LIZIZ(new C1918960zvX(user));
        }
        C19375510kQ c19375510kQI2 = i2(item.LIZ);
        MateListItemRightArea mateListItemRightArea = this.c;
        if (mateListItemRightArea != null) {
            mateListItemRightArea.LIZ(item, c19375510kQI2);
        }
    }
}

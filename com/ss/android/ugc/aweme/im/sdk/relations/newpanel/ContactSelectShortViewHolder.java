package com.ss.android.ugc.aweme.im.sdk.relations.newpanel;

import X.C0MYV;
import X.C1707880uR5;
import X.C1744080vNT;
import X.C1748520vUd;
import X.C1840150xsQ;
import X.C1843550xxu;
import X.C1843660xy5;
import X.C1855070yGU;
import X.C397650Fbk;
import X.C501000Je3;
import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.common.utils.UExKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.group.api.exp.IMCreateGroupPanelDataConfigExp;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.IncentiveAvatarDecorView;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.IPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS47S0001000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ContactSelectShortViewHolder extends ContactSelectBaseViewHolder {
    public final DmtTextView D;
    public final DuxTextView E;
    public boolean F;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectBaseViewHolder
    public final void k2(IMConversation con) {
        Intrinsics.checkNotNullParameter(con, "con");
        super.k2(con);
        o2(con);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectBaseViewHolder
    public final void m2(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
        SimpleDraweeView simpleDraweeView = this.q;
        if (simpleDraweeView != null) {
            C1707880uR5.LIZLLL(simpleDraweeView);
        }
        AppImageUri appImageUriLJ = C1855070yGU.LIZIZ.ui().LJ(item);
        SimpleDraweeView simpleDraweeView2 = this.q;
        if (simpleDraweeView2 != null && appImageUriLJ != null) {
            C1707880uR5.LJFF(simpleDraweeView2);
            ImFrescoHelper.LJJIIZ(this.q, appImageUriLJ, "ContactSelectHighViewHolder");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectBaseViewHolder
    public final void t2(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isStickTop() && this.a.LJIIZILJ && !this.b.ol1()) {
            View view = this.itemView;
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060040));
        } else {
            this.itemView.setBackground(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectBaseViewHolder
    public final void q2(IMContact item) throws Resources.NotFoundException {
        String strInvoke;
        List<IMContact> listEmptyList;
        String string;
        String str;
        MutableLiveData<List<IMContact>> mutableLiveData;
        Intrinsics.checkNotNullParameter(item, "item");
        super.q2(item);
        ChooseMode chooseMode = this.a.LIZJ;
        if (chooseMode instanceof ChooseMode.Button) {
            ContactSelectListViewModel contactSelectListViewModel = this.b;
            if (contactSelectListViewModel == null || (mutableLiveData = contactSelectListViewModel.g) == null || (listEmptyList = mutableLiveData.getValue()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.D.setVisibility(0);
            if (listEmptyList.contains(item)) {
                C1840150xsQ c1840150xsQ = this.a.LJJIJIL;
                if (c1840150xsQ == null || (string = c1840150xsQ.LIZ) == null) {
                    string = this.itemView.getResources().getString(R.string.__res_0x7f114917);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                C1840150xsQ c1840150xsQ2 = this.a.LJJIJIL;
                if (c1840150xsQ2 != null) {
                    str = c1840150xsQ2.LIZLLL;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                    DmtTextView dmtTextView = this.D;
                    if (dmtTextView != null) {
                        dmtTextView.setText(string);
                    }
                    DmtTextView dmtTextView2 = this.D;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.__res_0x7f060097));
                    }
                    DmtTextView dmtTextView3 = this.D;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setBackgroundResource(R.drawable.im_search_after_click_lyxn_update_button);
                    }
                    DmtTextView dmtTextView4 = this.D;
                    if (dmtTextView4 != null) {
                        dmtTextView4.setContentDescription(string);
                    }
                    this.F = true;
                    DmtTextView dmtTextView5 = this.D;
                    if (dmtTextView5 != null) {
                        dmtTextView5.setEnabled(false);
                        return;
                    }
                    return;
                }
                DmtTextView dmtTextView6 = this.D;
                if (dmtTextView6 != null) {
                    dmtTextView6.setText(string);
                }
                DmtTextView dmtTextView7 = this.D;
                if (dmtTextView7 != null) {
                    dmtTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView7.getContext(), R.color.__res_0x7f0610f8));
                }
                DmtTextView dmtTextView8 = this.D;
                if (dmtTextView8 != null) {
                    dmtTextView8.setBackgroundResource(R.drawable.im_search_take_message_btn_bg);
                }
                DmtTextView dmtTextView9 = this.D;
                if (dmtTextView9 != null) {
                    dmtTextView9.setContentDescription(string);
                }
                this.F = true;
                return;
            }
            ChooseMode chooseMode2 = this.a.LIZJ;
            Intrinsics.checkNotNull(chooseMode2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.ChooseMode.Button");
            String str2 = ((ChooseMode.Button) chooseMode2).LIZIZ;
            DmtTextView dmtTextView10 = this.D;
            if (dmtTextView10 != null) {
                dmtTextView10.setEnabled(true);
            }
            DmtTextView dmtTextView11 = this.D;
            if (dmtTextView11 != null) {
                dmtTextView11.setText(str2);
            }
            DmtTextView dmtTextView12 = this.D;
            if (dmtTextView12 != null) {
                dmtTextView12.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView12.getContext(), R.color.ConstTextInverse));
            }
            DmtTextView dmtTextView13 = this.D;
            if (dmtTextView13 != null) {
                dmtTextView13.setBackgroundResource(R.drawable.im_search_share_btn_bg);
            }
            DmtTextView dmtTextView14 = this.D;
            if (dmtTextView14 != null) {
                dmtTextView14.setContentDescription(str2);
            }
            this.F = false;
            return;
        }
        if (chooseMode instanceof C1843660xy5) {
            this.D.setVisibility(0);
            DmtTextView dmtTextView15 = this.D;
            if (dmtTextView15 != null) {
                dmtTextView15.setEnabled(true);
            }
            ChooseMode chooseMode3 = this.a.LIZJ;
            Intrinsics.checkNotNull(chooseMode3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.ChooseMode.CommonButtonCell");
            C501000Je3 c501000Je3 = ((C1843660xy5) chooseMode3).LIZIZ;
            if (c501000Je3 == null) {
                return;
            }
            Function1<IMContact, String> function1 = c501000Je3.LIZ;
            if (function1 != null && (strInvoke = function1.invoke(this.z)) != null) {
                DmtTextView dmtTextView16 = this.D;
                if (dmtTextView16 != null) {
                    dmtTextView16.setText(strInvoke);
                }
                DmtTextView dmtTextView17 = this.D;
                if (dmtTextView17 != null) {
                    dmtTextView17.setContentDescription(strInvoke);
                }
            }
            Function1<IMContact, Integer> function12 = c501000Je3.LIZIZ;
            if (function12 != null) {
                int iIntValue = function12.invoke(this.z).intValue();
                DmtTextView dmtTextView18 = this.D;
                if (dmtTextView18 != null) {
                    dmtTextView18.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView18.getContext(), iIntValue));
                }
            }
            Function1<IMContact, Integer> function13 = c501000Je3.LIZJ;
            if (function13 == null) {
                return;
            }
            int iIntValue2 = function13.invoke(this.z).intValue();
            DmtTextView dmtTextView19 = this.D;
            if (dmtTextView19 == null) {
                return;
            }
            dmtTextView19.setBackgroundResource(iIntValue2);
            return;
        }
        this.D.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectBaseViewHolder
    public void h2(IMContact item, IMContact iMContact, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.h2(item, iMContact, i);
        DmtTextView mShareBtn = this.D;
        Intrinsics.checkNotNullExpressionValue(mShareBtn, "mShareBtn");
        C1744080vNT.LIZJ(mShareBtn, C1748520vUd.LIZLLL(item));
        this.E.setVisibility(8);
        if ((item instanceof IMUser) && IMCreateGroupPanelDataConfigExp.LIZ()) {
            C397650Fbk.LIZ((IMUser) item, this.E, false);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ContactSelectShortViewHolder(ContactSelectFragmentAdapter adapter, ContactSelectListViewModel viewModel, ViewGroup parent, ListParams listParams, Set<? extends IPanelEventListener> panelEventListenerSet, boolean z, Fragment fragment) throws Throwable {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(listParams, "listParams");
        Intrinsics.checkNotNullParameter(panelEventListenerSet, "panelEventListenerSet");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1751, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, listParams, viewModel, panelEventListenerSet, z, fragment, adapter);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.x1q);
        this.D = dmtTextView;
        this.E = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jk__res_0x7f0a4195);
        C1843550xxu c1843550xxu = listParams.LJIIL;
        if (c1843550xxu != null) {
            Integer num = c1843550xxu.LIZ;
            if (num != null) {
                int iIntValue = num.intValue();
                AvatarImageView avatarImageView = this.k;
                Intrinsics.checkNotNullExpressionValue(avatarImageView, "<get-mAvatarIv>(...)");
                C0MYV.LIZJ(avatarImageView, new ALambdaS47S0001000_34(iIntValue, 9));
            }
            if (c1843550xxu.LIZIZ != null) {
                this.l.setTextSize(r0.intValue());
            }
            Integer num2 = c1843550xxu.LIZJ;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                if (dmtTextView != null) {
                    dmtTextView.setTextSize(iIntValue2);
                }
            }
            Integer num3 = c1843550xxu.LIZLLL;
            if (num3 != null) {
                int iIntValue3 = num3.intValue();
                View view = this.u;
                if (view != null) {
                    C0MYV.LIZJ(view, new ALambdaS47S0001000_34(iIntValue3, 10));
                }
            }
            Integer num4 = c1843550xxu.LJ;
            if (num4 != null) {
                int iIntValue4 = num4.intValue();
                if (dmtTextView != null) {
                    dmtTextView.setMinHeight(UExKt.LIZIZ(iIntValue4));
                }
            }
            Integer num5 = c1843550xxu.LJFF;
            if (num5 != null) {
                int iIntValue5 = num5.intValue();
                if (dmtTextView != null) {
                    dmtTextView.setMinWidth(UExKt.LIZIZ(iIntValue5));
                }
            }
            Integer num6 = c1843550xxu.LJI;
            if (num6 != null) {
                int iIntValue6 = num6.intValue();
                if (dmtTextView != null) {
                    dmtTextView.setPadding(UExKt.LIZIZ(iIntValue6), 0, UExKt.LIZIZ(iIntValue6), 0);
                }
            }
        }
        View view2 = this.u;
        if (view2 != null) {
            view2.setBackground(null);
        }
        ChooseMode chooseMode = listParams.LIZJ;
        if (chooseMode instanceof ChooseMode.Button) {
            Intrinsics.checkNotNull(chooseMode, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.ChooseMode.Button");
            String str = ((ChooseMode.Button) chooseMode).LIZIZ;
            if (dmtTextView != null) {
                dmtTextView.setText(str);
            }
            if (!TextUtils.isEmpty(str)) {
                if (dmtTextView != null) {
                    dmtTextView.setContentDescription(str);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2883));
                }
            } else if (dmtTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2883));
            }
        }
        if ((listParams.LIZJ instanceof C1843660xy5) && dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2884));
        }
        IncentiveAvatarDecorView incentiveAvatarDecorView = this.f10821t;
        if (incentiveAvatarDecorView != null) {
            incentiveAvatarDecorView.LIZ(false);
        }
    }
}

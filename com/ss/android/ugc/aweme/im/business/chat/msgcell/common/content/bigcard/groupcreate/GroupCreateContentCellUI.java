package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.groupcreate;

import X.C05I4;
import X.C0MF2;
import X.C1710880uVv;
import X.C2234501CQz;
import X.C569420MEv;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABGroupCreateSuccessSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSocialGroupCreateGuildSetting;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes6.dex */
public final class GroupCreateContentCellUI extends AbsCellUI<GroupCreateContentState> {
    public View itemBg1;
    public View itemBg2;
    public View itemBg3;
    public View itemBg4;
    public View itemClickArea1;
    public View itemClickArea2;
    public View itemClickArea3;
    public View itemClickArea4;
    public Group itemGroup1;
    public Group itemGroup2;
    public Group itemGroup3;
    public Group itemGroup4;
    public RemoteImageView itemImage1;
    public RemoteImageView itemImage2;
    public RemoteImageView itemImage3;
    public RemoteImageView itemImage4;
    public DuxTextView itemText1;
    public DuxTextView itemText2;
    public DuxTextView itemText3;
    public DuxTextView itemText4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.l_2_res_0x7f0a52a4;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        Function1<String, Unit> onReportMob;
        GroupCreateContentState mState = getMState();
        if (mState != null && (onReportMob = mState.getOnReportMob()) != null) {
            onReportMob.invoke("show");
        }
    }

    private final List<C569420MEv> getBottomFuncList(GroupCreateContentState groupCreateContentState) {
        int iIntValue;
        Integer intOrNull;
        if (groupCreateContentState.isSocialGroup()) {
            List<C569420MEv> listLIZ = ((C0MF2) IMSocialGroupCreateGuildSetting.LIZIZ.getValue()).LIZ();
            if (listLIZ == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return listLIZ;
        }
        String groupType = groupCreateContentState.getGroupType();
        if (groupType != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(groupType)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = -1;
        }
        Lazy lazy = ABGroupCreateSuccessSetting.LIZIZ;
        List<Integer> listLIZIZ = ((C0MF2) lazy.getValue()).LIZIZ();
        if (listLIZIZ == null || !listLIZIZ.contains(Integer.valueOf(iIntValue))) {
            iIntValue = 1000;
        }
        List<C569420MEv> listLIZ2 = ((C0MF2) lazy.getValue()).LIZ();
        ArrayList arrayList = new ArrayList();
        if (listLIZ2 != null) {
            for (C569420MEv c569420MEv : listLIZ2) {
                List<Integer> listLIZ3 = c569420MEv.LIZ();
                if (listLIZ3 != null && listLIZ3.contains(Integer.valueOf(iIntValue))) {
                    arrayList.add(c569420MEv);
                }
            }
        }
        return arrayList;
    }

    private final int getDefaultResId(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return R.drawable.im_ic_group_create_share;
            }
            if (num.intValue() == 2) {
                return R.drawable.im_ic_group_create_announce;
            }
            if (num.intValue() == 3) {
                return R.drawable.im_ic_group_create_avatar;
            }
            if (num.intValue() == 4) {
                return R.drawable.im_ic_group_create_introduce;
            }
            if (num.intValue() == 0) {
                return R.drawable.im_ic_group_create_invite;
            }
            if (num.intValue() == 6) {
                return R.drawable.im_ic_group_name_modify;
            }
            if (num.intValue() == 7) {
                return R.drawable.im_ic_group_create_greet;
            }
            return R.drawable.__res_0x7f08170c;
        }
        return R.drawable.__res_0x7f08170c;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.itemBg1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_img_bg_1);
        this.itemBg2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_img_bg_2);
        this.itemBg3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_img_bg_3);
        this.itemBg4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_img_bg_4);
        this.itemText1 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_set_1);
        this.itemText2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_set_2);
        this.itemText3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_set_3);
        this.itemText4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_set_4);
        this.itemGroup1 = (Group) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.l_g_res_0x7f0a52de);
        this.itemGroup2 = (Group) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.l_h_res_0x7f0a52df);
        this.itemGroup3 = (Group) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.l_i_res_0x7f0a52e0);
        this.itemGroup4 = (Group) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.l_j_res_0x7f0a52e1);
        this.itemImage1 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_img_1);
        this.itemImage2 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_img_2);
        this.itemImage3 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_img_3);
        this.itemImage4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_img_4);
        this.itemClickArea1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_click_area_1);
        this.itemClickArea2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_click_area_2);
        this.itemClickArea3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_click_area_3);
        this.itemClickArea4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.item_group_click_area_4);
        Group group = this.itemGroup1;
        if (group != null) {
            group.setVisibility(8);
        }
        Group group2 = this.itemGroup2;
        if (group2 != null) {
            group2.setVisibility(8);
        }
        Group group3 = this.itemGroup3;
        if (group3 != null) {
            group3.setVisibility(8);
        }
        Group group4 = this.itemGroup4;
        if (group4 != null) {
            group4.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (C1710880uVv.LIZ()) {
            View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d194a, itemView, false, -1);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            return viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d194a, itemView, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((GroupCreateContentState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GroupCreateContentState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        List<C569420MEv> bottomFuncList = getBottomFuncList(state);
        if (bottomFuncList.size() > 0) {
            C569420MEv c569420MEv = bottomFuncList.get(0);
            setItemData(this.itemBg1, this.itemText1, this.itemImage1, this.itemGroup1, this.itemClickArea1, c569420MEv, getDefaultResId(Integer.valueOf(c569420MEv.LJFF())));
            Function1<String, Unit> onReportMob = state.getOnReportMob();
            if (onReportMob != null) {
                onReportMob.invoke(String.valueOf(c569420MEv.LJFF()));
            }
        }
        if (bottomFuncList.size() > 1) {
            C569420MEv c569420MEv2 = bottomFuncList.get(1);
            setItemData(this.itemBg2, this.itemText2, this.itemImage2, this.itemGroup2, this.itemClickArea2, c569420MEv2, getDefaultResId(Integer.valueOf(c569420MEv2.LJFF())));
            Function1<String, Unit> onReportMob2 = state.getOnReportMob();
            if (onReportMob2 != null) {
                onReportMob2.invoke(String.valueOf(c569420MEv2.LJFF()));
            }
        }
        if (bottomFuncList.size() > 2) {
            C569420MEv c569420MEv3 = bottomFuncList.get(2);
            setItemData(this.itemBg3, this.itemText3, this.itemImage3, this.itemGroup3, this.itemClickArea3, c569420MEv3, getDefaultResId(Integer.valueOf(c569420MEv3.LJFF())));
            Function1<String, Unit> onReportMob3 = state.getOnReportMob();
            if (onReportMob3 != null) {
                onReportMob3.invoke(String.valueOf(c569420MEv3.LJFF()));
            }
        }
        if (bottomFuncList.size() > 3) {
            C569420MEv c569420MEv4 = bottomFuncList.get(3);
            setItemData(this.itemBg4, this.itemText4, this.itemImage4, this.itemGroup4, this.itemClickArea4, c569420MEv4, getDefaultResId(Integer.valueOf(c569420MEv4.LJFF())));
            Function1<String, Unit> onReportMob4 = state.getOnReportMob();
            if (onReportMob4 != null) {
                onReportMob4.invoke(String.valueOf(c569420MEv4.LJFF()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setItemData(android.view.View r6, com.bytedance.dux.text.DuxTextView r7, com.ss.android.ugc.aweme.base.ui.RemoteImageView r8, androidx.constraintlayout.widget.Group r9, android.view.View r10, X.C569420MEv r11, int r12) {
        /*
            r5 = this;
            r2 = 0
            if (r6 == 0) goto L18
            X.05I4 r0 = r5.getMState()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.groupcreate.GroupCreateContentState r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.groupcreate.GroupCreateContentState) r0
            if (r0 == 0) goto L99
            boolean r1 = r0.isWallpaperSet()
            r0 = 1
            if (r1 != r0) goto L99
            r0 = 2131246538(0x7f083dca, float:1.8109583E38)
        L15:
            r6.setBackgroundResource(r0)
        L18:
            if (r9 == 0) goto L1d
            r9.setVisibility(r2)
        L1d:
            if (r7 == 0) goto L2a
            if (r11 == 0) goto L96
            java.lang.String r0 = r11.LJ()
            if (r0 == 0) goto L96
        L27:
            r7.setText(r0)
        L2a:
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vI1 r0 = r0.getApplication()
            boolean r0 = r0.isNightMode()
            if (r0 == 0) goto L8d
            if (r11 == 0) goto L94
            java.lang.String r4 = r11.LIZIZ()
        L3c:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L54
            if (r8 == 0) goto L47
            r8.setImageResource(r12)
        L47:
            if (r10 == 0) goto L53
            Y.ACListenerS26S0200000_13 r1 = new Y.ACListenerS26S0200000_13
            r0 = 30
            r1.<init>(r5, r11, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r10, r1)
        L53:
            return
        L54:
            X.0Ljf r2 = new X.0Ljf
            r2.<init>(r8)
            r3 = 26
            float r0 = com.common.utils.UExKt.dp(r3)
            int r1 = (int) r0
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r2.LIZ
            r0.LJI = r1
            float r0 = com.common.utils.UExKt.dp(r3)
            int r1 = (int) r0
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r2.LIZ
            r0.LJFF = r1
            java.lang.String r0 = "GroupCreateContentCellHolder-setItemData2"
            r2.LIZ(r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r2.LIZ
            r0.LIZLLL = r4
            android.view.View r0 = r5.getMMyView()
            android.content.Context r1 = r0.getContext()
            r0 = 2131236620(0x7f08170c, float:1.8089467E38)
            android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r2.LIZ
            r0.LJJIIZ = r1
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.loadFresco(r0)
            goto L47
        L8d:
            if (r11 == 0) goto L94
            java.lang.String r4 = r11.LIZJ()
            goto L3c
        L94:
            r4 = 0
            goto L3c
        L96:
            java.lang.String r0 = ""
            goto L27
        L99:
            r0 = 2131246537(0x7f083dc9, float:1.8109581E38)
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.groupcreate.GroupCreateContentCellUI.setItemData(android.view.View, com.bytedance.dux.text.DuxTextView, com.ss.android.ugc.aweme.base.ui.RemoteImageView, androidx.constraintlayout.widget.Group, android.view.View, X.0MEv, int):void");
    }
}

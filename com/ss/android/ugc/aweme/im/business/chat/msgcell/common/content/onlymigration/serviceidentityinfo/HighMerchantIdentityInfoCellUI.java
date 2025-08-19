package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.serviceidentityinfo;

import X.AnonymousClass1639;
import X.C0MOR;
import X.C1866710yZG;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.ABManager;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.OfficialIdentityInfoContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HighMerchantIdentityInfoCellUI extends ServiceIdentityInfoCellUI {
    public DuxImageView bgIconIv;
    public DuxTextView identityDescIv;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.serviceidentityinfo.ServiceIdentityInfoCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.serviceidentityinfo.ServiceIdentityInfoCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        String string;
        Pair[] pairArr = new Pair[2];
        List<Integer> tagList = getTagList();
        List<Long> roleIds = null;
        if (tagList != null) {
            string = tagList.toString();
        } else {
            string = null;
        }
        pairArr[0] = TuplesKt.to("tag_list", string);
        IMUser imUser = getImUser();
        if (imUser != null) {
            roleIds = imUser.getRoleIds();
        }
        pairArr[1] = TuplesKt.to("to_role_ids", String.valueOf(roleIds));
        C1866710yZG.LJFF("C_qualified_card_show", MapsKt__MapsKt.mapOf(pairArr));
    }

    private final List<Integer> getTagList() {
        C0MOR expression;
        List<AnonymousClass1639> listLIZIZ;
        C0MOR expression2;
        List<AnonymousClass1639> listLIZ;
        ArrayList arrayList = new ArrayList();
        OfficialIdentityInfoContent content = getContent();
        if (content != null && (expression2 = content.getExpression()) != null && (listLIZ = expression2.LIZ()) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                Integer numLJIIIZ = ((AnonymousClass1639) it.next()).LJIIIZ();
                if (numLJIIIZ != null) {
                    arrayList2.add(numLJIIIZ);
                }
            }
            arrayList.addAll(arrayList2);
        }
        OfficialIdentityInfoContent content2 = getContent();
        if (content2 != null && (expression = content2.getExpression()) != null && (listLIZIZ = expression.LIZIZ()) != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it2 = listLIZIZ.iterator();
            while (it2.hasNext()) {
                Integer numLJIIIZ2 = ((AnonymousClass1639) it2.next()).LJIIIZ();
                if (numLJIIIZ2 != null) {
                    arrayList3.add(numLJIIIZ2);
                }
            }
            arrayList.addAll(arrayList3);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.serviceidentityinfo.ServiceIdentityInfoCellUI
    public void showRoleVerify() {
        String labelText;
        UserCertInfo certInfo;
        super.showRoleVerify();
        IMUser imUser = getImUser();
        DuxTextView duxTextView = null;
        if (imUser != null && (certInfo = imUser.getCertInfo()) != null) {
            labelText = certInfo.getLabelText();
        } else {
            labelText = null;
        }
        if (!TextUtils.isEmpty(labelText) && !ABManager.getInstance().getBooleanValue(true, "im_top_card_account_info_hidden", 31744, false)) {
            DuxTextView duxTextView2 = this.identityDescIv;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("identityDescIv");
                duxTextView2 = null;
            }
            duxTextView2.setText(labelText);
            DuxTextView duxTextView3 = this.identityDescIv;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("identityDescIv");
            } else {
                duxTextView = duxTextView3;
            }
            duxTextView.setVisibility(0);
            return;
        }
        DuxTextView duxTextView4 = this.identityDescIv;
        if (duxTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("identityDescIv");
        } else {
            duxTextView = duxTextView4;
        }
        duxTextView.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.serviceidentityinfo.ServiceIdentityInfoCellUI
    public void showFollowIv(IMUser iMUser) {
        getFollowIv().setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.serviceidentityinfo.ServiceIdentityInfoCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.k3t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.identityDescIv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.bli);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.bgIconIv = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(getItemView().getResources(), BitmapFactory.decodeResource(getItemView().getResources(), R.drawable.im_ic_high_merchant_icon));
        Intrinsics.checkNotNullExpressionValue(roundedBitmapDrawableCreate, "create(...)");
        roundedBitmapDrawableCreate.setCornerRadius(UExKt.dp(12));
        DuxImageView duxImageView = this.bgIconIv;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgIconIv");
            duxImageView = null;
        }
        duxImageView.setImageDrawable(roundedBitmapDrawableCreate);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.serviceidentityinfo.ServiceIdentityInfoCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1966, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

package com.ss.android.ugc.aweme.invite.multiselect;

import X.AbstractC20604515dA;
import X.C0G0D;
import X.C19391710n2;
import X.C20603415cz;
import X.C20604415d9;
import X.C20605015dF;
import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.metrics.RecommendUserEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.ugc.aweme.RecommendReasonData;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class FamiliarInviteRecommendUserViewHolder extends AbstractC20604515dA {
    public final DmtTextView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public AnimatorSet f10968m;

    public final String p2() {
        IMUser iMUser;
        IMContact iMContact = this.h;
        if (!(iMContact instanceof IMUser) || (iMUser = (IMUser) iMContact) == null) {
            return null;
        }
        return iMUser.getUid();
    }

    public final boolean q2() {
        Boolean boolValueOf;
        boolean zContains;
        C20603415cz c20603415czI2 = i2();
        if (c20603415czI2 != null) {
            String strP2 = p2();
            if (strP2 == null) {
                zContains = false;
            } else {
                zContains = c20603415czI2.g.contains(strP2);
            }
            boolValueOf = Boolean.valueOf(zContains);
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }

    @Override // com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder
    public final void j2() {
        DmtTextView dmtTextView = this.k;
        if (dmtTextView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, dmtTextView, new ALambdaS926S0100000_42(this, 303));
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewExtensionFunctionsKt.onDebounceClick(500L, itemView, new ALambdaS926S0100000_42(this, 304));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarInviteRecommendUserViewHolder(Context ctx) {
        super(ctx, C20604415d9.LIZ(R.layout.__res_0x7f0d1034, ctx));
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vil);
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vmo);
    }

    public final void s2(float f) {
        ViewGroup.LayoutParams layoutParams;
        DmtTextView dmtTextView = this.k;
        if (dmtTextView != null && (layoutParams = dmtTextView.getLayoutParams()) != null) {
            layoutParams.width = (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 62, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
            dmtTextView.setAlpha(f);
        }
    }

    @Override // X.AbstractC20604515dA, com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder
    public final void h2(C20605015dF c20605015dF) {
        String strLJJIIJ;
        IMUser iMUser;
        IExternalContactService contactService;
        super.h2(c20605015dF);
        AnimatorSet animatorSet = this.f10968m;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        IIMService iIMService = this.i;
        if (iIMService != null && (contactService = iIMService.getContactService()) != null) {
            contactService.LJJI(this.e, this.h, "");
        }
        DmtTextView dmtTextView = this.l;
        String displayName = null;
        if (dmtTextView != null) {
            IMContact iMContact = this.h;
            if ((iMContact instanceof IMUser) && (iMUser = (IMUser) iMContact) != null) {
                IMUser.Companion.getClass();
                User userLIZLLL = IMUser.Companion.LIZLLL(iMUser);
                strLJJIIJ = C19391710n2.LIZIZ.LJJIIJ(userLIZLLL);
                if (!(!StringsKt__StringsKt.isBlank(strLJJIIJ))) {
                    strLJJIIJ = userLIZLLL.getSignature();
                }
            } else {
                strLJJIIJ = null;
            }
            dmtTextView.setText(strLJJIIJ);
        }
        if (q2()) {
            DmtTextView dmtTextView2 = this.k;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(8);
            }
            ImageView imageView = this.f;
            if (imageView != null) {
                imageView.setAlpha(1.0f);
                imageView.setVisibility(0);
                imageView.setSelected(m2());
            }
            AbstractC20604515dA.l2(c20605015dF, m2());
            DmtTextView dmtTextView3 = this.e;
            if (dmtTextView3 != null) {
                IMContact iMContact2 = this.h;
                if (iMContact2 != null) {
                    displayName = iMContact2.getDisplayName();
                }
                dmtTextView3.setContentDescription(AbstractC20604515dA.k2(c20605015dF, displayName));
                return;
            }
            return;
        }
        DmtTextView dmtTextView4 = this.k;
        if (dmtTextView4 != null) {
            dmtTextView4.setText(R.string.__res_0x7f11314f);
            dmtTextView4.setVisibility(0);
            s2(1.0f);
        }
        ImageView imageView2 = this.f;
        if (imageView2 == null) {
            return;
        }
        imageView2.setVisibility(8);
    }

    public final void r2(String str) {
        IMUser iMUser;
        Integer numValueOf;
        String string;
        String string2;
        Bundle bundle;
        String string3;
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        IMContact iMContact = this.h;
        String str2 = null;
        if ((iMContact instanceof IMUser) && (iMUser = (IMUser) iMContact) != null) {
            IMUser.Companion.getClass();
            User userLIZLLL = IMUser.Companion.LIZLLL(iMUser);
            if (userLIZLLL != null) {
                RecommendUserEvent recommendUserEvent = new RecommendUserEvent(0);
                String uid = userLIZLLL.getUid();
                String str3 = "";
                if (uid == null) {
                    uid = "";
                }
                recommendUserEvent.LJJJJZ = uid;
                recommendUserEvent.LIZJ = "sjb_match_chat_channel";
                recommendUserEvent.LJJJLIIL = str;
                C20605015dF c20605015dF = this.g;
                if (c20605015dF != null && (bundle4 = c20605015dF.LIZIZ) != null) {
                    numValueOf = Integer.valueOf(bundle4.getInt("imprOrder"));
                } else {
                    numValueOf = null;
                }
                recommendUserEvent.LJJJLZIJ = C0G0D.LJI(numValueOf);
                C20605015dF c20605015dF2 = this.g;
                if (c20605015dF2 == null || (bundle3 = c20605015dF2.LIZIZ) == null || (string = bundle3.getString("reqId")) == null) {
                    string = "";
                }
                recommendUserEvent.LJJJLL = string;
                C20605015dF c20605015dF3 = this.g;
                if (c20605015dF3 == null || (bundle2 = c20605015dF3.LIZIZ) == null || (string2 = bundle2.getString("recReason")) == null) {
                    string2 = "";
                }
                recommendUserEvent.LJJJZ = string2;
                recommendUserEvent.LJJLIIIIJ = "card";
                recommendUserEvent.LJJLIIIJILLIZJL = "nonempty";
                C20605015dF c20605015dF4 = this.g;
                if (c20605015dF4 != null && (bundle = c20605015dF4.LIZIZ) != null && (string3 = bundle.getString("recUserType")) != null) {
                    str3 = string3;
                }
                recommendUserEvent.LJJLJ = str3;
                RecommendReasonData recommendReasonData = userLIZLLL.recommendReasonData;
                if (recommendReasonData != null) {
                    str2 = recommendReasonData.followCardClientTrackInfo;
                }
                recommendUserEvent.LJLJI = str2;
                recommendUserEvent.post();
            }
        }
    }
}

package com.ss.android.ugc.aweme.im.sdk.share.panel.viewholder;

import X.AbstractC1081900e9R;
import X.C0FF8;
import X.C1081990e9a;
import X.C1082790eAs;
import X.C1435805cv;
import X.C1723450uqC;
import X.C1835430xko;
import X.C1838770xqC;
import X.C1844780xzt;
import X.C1845010y0G;
import X.C963980b5F;
import X.C964740b6T;
import Y.ACListenerS26S0200000_13;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class SharePanelRecentShareViewHolder extends AbstractC1081900e9R {
    public static final /* synthetic */ int j = 0;
    public final AvatarImageView d;
    public final AvatarImageView e;
    public final View f;
    public final TextView g;
    public final TextView h;
    public final View i;

    @Override // X.AbstractC1081900e9R
    public final Pair<View, List<View>> i2() {
        return new Pair<>(this.i, CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.d, this.e, this.f}));
    }

    @Override // X.AbstractC1081900e9R
    public final void h2(IMContact contact) {
        String nickName;
        List<C1082790eAs> listLIZIZ;
        String strLIZIZ;
        String strLIZ;
        int size;
        List<C1082790eAs> listLIZIZ2;
        String strLIZIZ2;
        Intrinsics.checkNotNullParameter(contact, "contact");
        super.h2(contact);
        TextView textView = this.g;
        C964740b6T c964740b6T = C963980b5F.LIZ;
        if (!c964740b6T.LIZJ() || (nickName = c964740b6T.LIZIZ()) == null) {
            nickName = contact.getNickName();
        }
        textView.setText(nickName);
        if (c964740b6T.LIZJ() && (strLIZ = c964740b6T.LIZ()) != null) {
            TextView textView2 = this.h;
            if (textView2 != null) {
                Object[] objArr = new Object[1];
                C1844780xzt c1844780xztLIZ = C1845010y0G.LIZ();
                if (c1844780xztLIZ != null && (listLIZIZ2 = c1844780xztLIZ.LIZIZ()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLIZIZ2) {
                        C1082790eAs c1082790eAs = (C1082790eAs) obj;
                        ImSharePanelPopoverHelper imSharePanelPopoverHelper = ImSharePanelPopoverHelper.LIZ;
                        if (c1082790eAs.LIZJ() == 1) {
                            strLIZIZ2 = c1082790eAs.LIZLLL();
                        } else if (c1082790eAs.LIZJ() == 2) {
                            strLIZIZ2 = c1082790eAs.LIZIZ();
                        } else {
                            strLIZIZ2 = null;
                        }
                        int iLIZ = c1082790eAs.LIZ();
                        imSharePanelPopoverHelper.getClass();
                        if (!ImSharePanelPopoverHelper.LIZLLL(iLIZ, strLIZIZ2) && !j2(c1082790eAs, PlatformAbility.LIZIZ.getShare().extractAwemeFromSharePackage(this.a.b))) {
                            arrayList.add(obj);
                        }
                    }
                    size = arrayList.size();
                } else {
                    size = 0;
                }
                objArr[0] = String.valueOf(size);
                String str = String.format(strLIZ, Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView2.setText(str);
            }
            TextView textView3 = this.h;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        }
        C1435805cv.LIZJ(this.i, contact.getNickName());
        C1844780xzt c1844780xztLIZ2 = C1845010y0G.LIZ();
        if (c1844780xztLIZ2 != null && (listLIZIZ = c1844780xztLIZ2.LIZIZ()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listLIZIZ) {
                C1082790eAs c1082790eAs2 = (C1082790eAs) obj2;
                ImSharePanelPopoverHelper imSharePanelPopoverHelper2 = ImSharePanelPopoverHelper.LIZ;
                if (c1082790eAs2.LIZJ() == 1) {
                    strLIZIZ = c1082790eAs2.LIZLLL();
                } else if (c1082790eAs2.LIZJ() == 2) {
                    strLIZIZ = c1082790eAs2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                int iLIZ2 = c1082790eAs2.LIZ();
                imSharePanelPopoverHelper2.getClass();
                if (!ImSharePanelPopoverHelper.LIZLLL(iLIZ2, strLIZIZ) && !j2(c1082790eAs2, PlatformAbility.LIZIZ.getShare().extractAwemeFromSharePackage(this.a.b))) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.size() > 0) {
                k2(this.d, (C1082790eAs) arrayList2.get(0));
            }
            if (arrayList2.size() > 1) {
                k2(this.e, (C1082790eAs) arrayList2.get(1));
            }
        }
    }

    public final boolean j2(C1082790eAs c1082790eAs, Aweme aweme) {
        String string;
        Bundle extras;
        SharePackage sharePackage = this.a.b;
        if (sharePackage == null || (extras = sharePackage.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
            string = "";
        }
        if (c1082790eAs.LIZ() == 1 && !PlatformAbility.LIZIZ.getFlowBiz().LJ(aweme, string)) {
            return true;
        }
        return false;
    }

    public final void k2(AvatarImageView avatarImageView, C1082790eAs c1082790eAs) {
        String strLIZLLL;
        String strLJ;
        ConversationCoreInfo coreInfo;
        if (2 == c1082790eAs.LIZJ()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1082790eAs.LIZIZ());
            if (conversationLJII != null && !ConversationExtKt.LLLFF(conversationLJII)) {
                C1838770xqC.LIZ.getClass();
                ImFrescoHelper.LIZ(avatarImageView, C1835430xko.LIZIZ(conversationLJII), "SharePanelRecentShareViewHolder");
                return;
            }
            strLIZLLL = null;
            if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
                strLJ = Long.valueOf(coreInfo.getOwner()).toString();
            } else {
                strLJ = null;
                if (conversationLJII != null) {
                }
            }
            ConversationCoreInfo coreInfo2 = conversationLJII.getCoreInfo();
            if (coreInfo2 != null) {
                strLIZLLL = coreInfo2.getSecOwner();
            }
        } else if (1 == c1082790eAs.LIZJ()) {
            strLJ = c1082790eAs.LJ();
            strLIZLLL = c1082790eAs.LIZLLL();
        } else {
            strLIZLLL = "";
            strLJ = "";
        }
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = strLJ;
        userRequestParam.LIZIZ = strLIZLLL;
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "recent_share_avatar";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS908S0100000_24(avatarImageView, 524));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePanelRecentShareViewHolder(View itemView, SharePanelViewModel viewModel, boolean z) {
        Bundle extras;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        ViewGroup.MarginLayoutParams marginLayoutParams6;
        super(itemView, viewModel, false);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.afr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AvatarImageView avatarImageView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = avatarImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.aft);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        AvatarImageView avatarImageView2 = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = avatarImageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._35e_res_0x7f0ac34f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.g = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3b0_res_0x7f0abea8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.h = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._36f_res_0x7f0ac379);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS26S0200000_13(this, viewModel, 64));
        SharePanelViewModel sharePanelViewModel = this.a;
        if (sharePanelViewModel.l && !sharePanelViewModel.q) {
            int iLIZIZ = UExKt.LIZIZ(27);
            ViewGroup.LayoutParams layoutParams = avatarImageView2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams6.width = iLIZIZ;
                marginLayoutParams6.height = iLIZIZ;
                marginLayoutParams6.topMargin = UExKt.LIZIZ(8);
            }
            ViewGroup.LayoutParams layoutParams2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._35e_res_0x7f0ac34f).getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams5.width = UExKt.LIZIZ(31);
                marginLayoutParams5.height = UExKt.LIZIZ(31);
                marginLayoutParams5.topMargin = UExKt.LIZIZ(11);
                marginLayoutParams5.setMarginEnd(UExKt.LIZIZ(11));
            }
            ViewGroup.LayoutParams layoutParams3 = avatarImageView.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams4.width = iLIZIZ;
                marginLayoutParams4.height = iLIZIZ;
                marginLayoutParams4.topMargin = UExKt.LIZIZ(2);
                marginLayoutParams4.setMarginEnd(UExKt.LIZIZ(2));
            }
        }
        if (z && PlatformAbility.LIZIZ.getShare().enableElderMode()) {
            if (textView != null) {
                C1081990e9a.LIZ(textView, Float.valueOf(18.0f));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bqe);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                C1081990e9a.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 134, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 9);
            }
        }
        try {
            SharePackage sharePackage = this.a.b;
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null && extras.getBoolean("has_benefit")) {
                ViewGroup.LayoutParams layoutParams4 = avatarImageView2.getLayoutParams();
                if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.getLayoutParams();
                if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                    marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bqe);
                if (constraintLayout != null) {
                    C1081990e9a.LIZIZ(constraintLayout, null, null, -1, 11);
                }
                ViewGroup.LayoutParams layoutParams6 = textView2.getLayoutParams();
                if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sha.pa.vie.sha119", "ubenpoi1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}

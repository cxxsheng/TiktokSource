package com.ss.android.ugc.aweme.sidebar.component;

import X.C0KUS;
import X.C0XF7;
import X.C0XNV;
import X.C0XNY;
import X.C0XP6;
import X.C2397761Imx;
import X.C849860XFl;
import X.C851880XNf;
import X.C852090XOa;
import X.C854010XVk;
import X.InterfaceC828980WXd;
import android.content.Context;
import android.net.Uri;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.UriUtilKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.HelpDeskInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.replay.setting.ReplaySdkExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayUploadExp;
import com.ss.android.ugc.aweme.sidebar.experiment.ProfileHelpDeskDynamicSchema;
import com.ss.android.ugc.aweme.sidebar.experiment.ProfileHelpDeskNewSchemaExp;
import com.ss.android.ugc.aweme.sidebar.experiment.ProfileHelpDeskRequestInterval;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes14.dex */
public final class ProfileHelpDeskComponent extends C852090XOa {
    public final User q;
    public long r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final C854010XVk f12673t;

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        User user = this.q;
        if (user == null || !user.isHasHelpDeskEntrance()) {
            return false;
        }
        return true;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        super.LJJIIZI();
        C854010XVk c854010XVk = this.f12673t;
        EventCenter.registerJsEventSubscriber("csp_im_into_page", c854010XVk.LIZ);
        EventCenter.registerJsEventSubscriber("csp_im_upload_file", c854010XVk.LIZ);
        EventCenter.registerJsEventSubscriber("csp_im_transfer_manual", c854010XVk.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void onDestroy() {
        C854010XVk c854010XVk = this.f12673t;
        EventCenter.unregisterJsEventSubscriber("csp_im_into_page", c854010XVk.LIZ);
        EventCenter.unregisterJsEventSubscriber("csp_im_upload_file", c854010XVk.LIZ);
        EventCenter.unregisterJsEventSubscriber("csp_im_transfer_manual", c854010XVk.LIZ);
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        String textBlack;
        String textBlack2;
        String textGrey;
        String textGrey2;
        String strRelease;
        HelpDeskInfo helpDeskInfo;
        int length;
        TextView textView;
        HelpDeskInfo helpDeskInfo2;
        String textBlack3;
        HelpDeskInfo helpDeskInfo3;
        HelpDeskInfo helpDeskInfo4;
        HelpDeskInfo helpDeskInfo5;
        super.LJJIJLIJ();
        User user = this.q;
        if (user != null && (helpDeskInfo5 = user.getHelpDeskInfo()) != null) {
            textBlack = helpDeskInfo5.getTextBlack();
        } else {
            textBlack = null;
        }
        if (TextUtils.isEmpty(textBlack)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        User user2 = this.q;
        if (user2 != null && (helpDeskInfo4 = user2.getHelpDeskInfo()) != null) {
            textBlack2 = helpDeskInfo4.getTextBlack();
        } else {
            textBlack2 = null;
        }
        sb.append(textBlack2);
        User user3 = this.q;
        if (user3 != null && (helpDeskInfo3 = user3.getHelpDeskInfo()) != null) {
            textGrey = helpDeskInfo3.getTextGrey();
        } else {
            textGrey = null;
        }
        if (TextUtils.isEmpty(textGrey)) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(' ');
            User user4 = this.q;
            if (user4 != null && (helpDeskInfo = user4.getHelpDeskInfo()) != null) {
                textGrey2 = helpDeskInfo.getTextGrey();
            } else {
                textGrey2 = null;
            }
            sb2.append(textGrey2);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb);
        User user5 = this.q;
        if (user5 != null && (helpDeskInfo2 = user5.getHelpDeskInfo()) != null && (textBlack3 = helpDeskInfo2.getTextBlack()) != null) {
            length = textBlack3.length();
        } else {
            length = 0;
        }
        Context context = this.a.LIZ.getContext();
        if (context != null) {
            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(strRelease2);
            spannableNewSpannable.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198)), length, strRelease2.length(), 33);
            View viewLJJ = BaseSideBarCellComponent.LJJ(this);
            if (viewLJJ != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJ, R.id.vz6)) != null) {
                textView.setText(spannableNewSpannable);
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_help_desk", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileHelpDeskComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileHelpDeskComponent", "onSideBarOpen", "()V", "0");
        if (((Boolean) ProfileHelpDeskDynamicSchema.LIZ.getValue()).booleanValue()) {
            if (this.r == 0 || System.currentTimeMillis() - this.r > ((Number) ProfileHelpDeskRequestInterval.LIZ.getValue()).longValue() * 1000) {
                this.r = System.currentTimeMillis();
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ProfileHelpDeskComponent$onSideBarOpen$2(this, null), 2, null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileHelpDeskComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.q = AccountProxyService.userService().getCurUser();
        this.s = "";
        this.f12673t = new C854010XVk();
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        boolean z;
        String helpDeskJumpUrl;
        HelpDeskInfo helpDeskInfo;
        HelpDeskInfo helpDeskInfo2;
        String strCurrentShowTab;
        Uri uri;
        String queryParameter;
        if ((ReplayUploadExp.LIZ() & 256) != 0 && ReplaySdkExp.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C851880XNf c851880XNf = C851880XNf.LIZJ;
            C0KUS c0kus = C0KUS.LIZ;
            C851880XNf.LIZJ(c851880XNf, new C0XNY(c0kus, false, null, 0L, null, 28));
            C851880XNf.LIZLLL(new C0XNV(c0kus, null, null, 0L, 14), null);
        }
        String helpDeskJumpUrl2 = (String) ProfileHelpDeskNewSchemaExp.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(helpDeskJumpUrl2, "<get-value>(...)");
        if (helpDeskJumpUrl2.length() != 0) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_profile") && (queryParameter = (uri = Uri.parse(helpDeskJumpUrl2)).getQueryParameter("url")) != null && queryParameter.length() != 0) {
                helpDeskJumpUrl2 = String.valueOf(UriUtilKt.LIZ(uri, "url", String.valueOf(UriUtilKt.LIZ(Uri.parse(queryParameter), "source", "global_sidebar"))));
            }
        }
        if (helpDeskJumpUrl2.length() <= 0) {
            if (!TextUtils.isEmpty(this.s)) {
                helpDeskJumpUrl2 = this.s;
            } else {
                User user = this.q;
                if (user != null && (helpDeskInfo2 = user.getHelpDeskInfo()) != null) {
                    helpDeskJumpUrl = helpDeskInfo2.getHelpDeskJumpUrl();
                } else {
                    helpDeskJumpUrl = null;
                }
                if (TextUtils.isEmpty(helpDeskJumpUrl)) {
                    helpDeskJumpUrl2 = C2397761Imx.LIZIZ.getHasHelpDeskEntranceSettingsUrl();
                } else {
                    User user2 = this.q;
                    if (user2 != null && (helpDeskInfo = user2.getHelpDeskInfo()) != null) {
                        helpDeskJumpUrl2 = helpDeskInfo.getHelpDeskJumpUrl();
                    } else {
                        helpDeskJumpUrl2 = null;
                    }
                }
            }
        }
        C0XP6 c0xp6 = C0XP6.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open:");
        sb.append(helpDeskJumpUrl2);
        c0xp6.LIZJ("ProfileHelpDeskComponent", StringBuilderCache.release(sb));
        if (interfaceC828980WXd != null) {
            if (helpDeskJumpUrl2 == null) {
                helpDeskJumpUrl2 = "";
            }
            interfaceC828980WXd.LJJLIIIJJIZ(null, helpDeskJumpUrl2);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_help_desk", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileHelpDeskComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileHelpDeskComponent", "clickHelpDesk", "(Lcom/ss/android/ugc/aweme/sidebar/ui/ISideBarCellView;)V", "0");
    }
}

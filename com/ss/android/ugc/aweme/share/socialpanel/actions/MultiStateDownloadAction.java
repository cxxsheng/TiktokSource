package com.ss.android.ugc.aweme.share.socialpanel.actions;

import X.AbstractC20673315oG;
import X.C0M60;
import X.C1084000eCp;
import X.C1084050eCu;
import X.InterfaceC1083860eCb;
import X.InterfaceC1094210eTI;
import X.InterfaceC19423310s8;
import X.InterfaceC549240LZf;
import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import com.ss.android.ugc.aweme.share.socialpanel.viewmodel.SocialActionsPanelVM;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MultiStateDownloadAction implements SheetAction {
    public final Context a;
    public final int b;
    public final String c;
    public DownloadAction d;
    public InterfaceC1094210eTI e;
    public SocialActionsPanelVM f;
    public final List<InterfaceC549240LZf> g;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    public final Function0<Unit> LIZ() {
        return new ALambdaS855S0100000_24(this, 710);
    }

    public final boolean LIZJ() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        String strKey;
        if (this.b == 0) {
            return "share_offsite";
        }
        InterfaceC1094210eTI interfaceC1094210eTI = this.e;
        if (interfaceC1094210eTI != null && (strKey = interfaceC1094210eTI.key()) != null) {
            return strKey;
        }
        return "share_offsite_direct";
    }

    public final String LJIIIIZZ() {
        String str;
        C1084050eCu c1084050eCuZk1;
        String str2;
        C1084050eCu c1084050eCuZk12;
        C1084050eCu c1084050eCuZk13;
        SocialActionsPanelVM socialActionsPanelVM = this.f;
        String str3 = null;
        if (socialActionsPanelVM != null && (c1084050eCuZk13 = socialActionsPanelVM.Zk1()) != null) {
            str = c1084050eCuZk13.LIZJ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "normal_share")) {
            SocialActionsPanelVM socialActionsPanelVM2 = this.f;
            if (socialActionsPanelVM2 != null && (c1084050eCuZk12 = socialActionsPanelVM2.Zk1()) != null) {
                str3 = c1084050eCuZk12.LIZJ;
            }
            if (!Intrinsics.areEqual(str3, "click_share_button")) {
                SocialActionsPanelVM socialActionsPanelVM3 = this.f;
                if (socialActionsPanelVM3 == null || (c1084050eCuZk1 = socialActionsPanelVM3.Zk1()) == null || (str2 = c1084050eCuZk1.LIZJ) == null) {
                    return "";
                }
                return str2;
            }
            return "more_button";
        }
        return "more_button";
    }

    public final void LJIILJJIL() {
        String aid;
        C1084050eCu c1084050eCuZk1;
        Aweme aweme;
        SocialActionsPanelVM socialActionsPanelVM;
        InterfaceC1083860eCb interfaceC1083860eCb;
        if ((!this.g.isEmpty()) && (socialActionsPanelVM = this.f) != null && (interfaceC1083860eCb = socialActionsPanelVM.o) != null) {
            interfaceC1083860eCb.insertActions(this.g);
        }
        InterfaceC19423310s8 interfaceC19423310s8FeedService = RelationService.INSTANCE.feedService();
        SocialActionsPanelVM socialActionsPanelVM2 = this.f;
        if (socialActionsPanelVM2 != null && (c1084050eCuZk1 = socialActionsPanelVM2.Zk1()) != null && (aweme = c1084050eCuZk1.LIZ) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        interfaceC19423310s8FeedService.LJIIL(aid, "share");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        InterfaceC1094210eTI interfaceC1094210eTI;
        String strKey;
        int i = this.b;
        if (i == 0) {
            return R.drawable.__res_0x7f0859c9;
        }
        if (i != 1) {
            if (i != 2 || (interfaceC1094210eTI = this.e) == null || (strKey = interfaceC1094210eTI.key()) == null) {
                return R.drawable.__res_0x7f0859c9;
            }
            int iHashCode = strKey.hashCode();
            if (iHashCode != -929929834) {
                if (iHashCode != -791575966) {
                    if (iHashCode != 3616 || !strKey.equals("qq")) {
                        return R.drawable.__res_0x7f0859c9;
                    }
                    return R.drawable.__res_0x7f0859e4;
                }
                if (!strKey.equals("weixin")) {
                    return R.drawable.__res_0x7f0859c9;
                }
                return R.drawable.__res_0x7f0859ef;
            }
            if (!strKey.equals("weixin_moments")) {
                return R.drawable.__res_0x7f0859c9;
            }
            return R.drawable.__res_0x7f0859f2;
        }
        return R.drawable.__res_0x7f0859c8;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        InterfaceC1094210eTI interfaceC1094210eTI;
        String strKey;
        C1084050eCu c1084050eCuZk1;
        SocialActionsPanelVM socialActionsPanelVM = this.f;
        String str = null;
        if (socialActionsPanelVM != null && (c1084050eCuZk1 = socialActionsPanelVM.Zk1()) != null) {
            str = c1084050eCuZk1.LIZIZ;
        }
        if (TextUtils.equals(str, "inside_flashback")) {
            return R.string.__res_0x7f11811c;
        }
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && (interfaceC1094210eTI = this.e) != null && (strKey = interfaceC1094210eTI.key()) != null) {
                    int iHashCode = strKey.hashCode();
                    if (iHashCode != -929929834) {
                        if (iHashCode != -791575966) {
                            if (iHashCode == 3616 && strKey.equals("qq")) {
                                return R.string.__res_0x7f11814b;
                            }
                            return R.string.__res_0x7f1181ab;
                        }
                        if (strKey.equals("weixin")) {
                            return R.string.__res_0x7f1181e1;
                        }
                        return R.string.__res_0x7f1181ab;
                    }
                    if (strKey.equals("weixin_moments")) {
                        return R.string.__res_0x7f1181e0;
                    }
                    return R.string.__res_0x7f1181ab;
                }
                return R.string.__res_0x7f1181ab;
            }
            return R.string.__res_0x7f117776;
        }
        return R.string.__res_0x7f1181ab;
    }

    public final void LJIILLIIL() {
        C1084000eCp c1084000eCp;
        SharePackage sharePackage;
        SocialActionsPanelVM socialActionsPanelVM;
        C1084000eCp c1084000eCp2;
        AbstractC20673315oG abstractC20673315oGSelectContent;
        C1084000eCp c1084000eCp3;
        C1084050eCu c1084050eCuZk1;
        SharePackage sharePackage2;
        int i = this.b;
        AbstractC20673315oG abstractC20673315oGSelectContent2 = null;
        C1084000eCp c1084000eCp4 = null;
        abstractC20673315oGSelectContent2 = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && (socialActionsPanelVM = this.f) != null && socialActionsPanelVM.e != null && this.e != null) {
                    if (socialActionsPanelVM != null) {
                        c1084000eCp2 = socialActionsPanelVM.e;
                    } else {
                        c1084000eCp2 = null;
                    }
                    Intrinsics.checkNotNull(c1084000eCp2);
                    SocialActionsPanelVM socialActionsPanelVM2 = this.f;
                    if (socialActionsPanelVM2 != null && (c1084050eCuZk1 = socialActionsPanelVM2.Zk1()) != null && (sharePackage2 = c1084050eCuZk1.LJIIL) != null) {
                        InterfaceC1094210eTI interfaceC1094210eTI = this.e;
                        Intrinsics.checkNotNull(interfaceC1094210eTI);
                        abstractC20673315oGSelectContent = sharePackage2.selectContent(interfaceC1094210eTI);
                    } else {
                        abstractC20673315oGSelectContent = null;
                    }
                    c1084000eCp2.LJIIJ = abstractC20673315oGSelectContent;
                    SocialActionsPanelVM socialActionsPanelVM3 = this.f;
                    if (socialActionsPanelVM3 != null) {
                        c1084000eCp3 = socialActionsPanelVM3.e;
                    } else {
                        c1084000eCp3 = null;
                    }
                    Intrinsics.checkNotNull(c1084000eCp3);
                    InterfaceC1094210eTI interfaceC1094210eTI2 = this.e;
                    Intrinsics.checkNotNull(interfaceC1094210eTI2);
                    c1084000eCp3.LJI = interfaceC1094210eTI2.key();
                    ShareService shareService = ShareProxyService.shareService();
                    SocialActionsPanelVM socialActionsPanelVM4 = this.f;
                    if (socialActionsPanelVM4 != null) {
                        c1084000eCp4 = socialActionsPanelVM4.e;
                    }
                    Intrinsics.checkNotNull(c1084000eCp4);
                    shareService.startCommandShare(c1084000eCp4, "");
                    return;
                }
                return;
            }
            DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f118094).show();
            return;
        }
        SocialActionsPanelVM socialActionsPanelVM5 = this.f;
        if (socialActionsPanelVM5 == null || (c1084000eCp = socialActionsPanelVM5.e) == null) {
            return;
        }
        C1084050eCu c1084050eCuZk12 = socialActionsPanelVM5.Zk1();
        if (c1084050eCuZk12 != null && (sharePackage = c1084050eCuZk12.LJIIL) != null) {
            abstractC20673315oGSelectContent2 = sharePackage.selectContent(new WechatChannel());
        }
        c1084000eCp.LJIIJ = abstractC20673315oGSelectContent2;
        ShareProxyService.shareService().startCommandShare(c1084000eCp, this.c);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    public final String LJ(C1084050eCu c1084050eCu) {
        String str;
        int i = this.b;
        if (i != 0 && i != 2) {
            if (c1084050eCu != null) {
                str = c1084050eCu.LIZJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "long_press")) {
                return "long_press_download";
            }
            return "click_download_icon";
        }
        return "download_to_share";
    }

    public MultiStateDownloadAction(Context ctx, int i) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = ctx;
        this.b = i;
        String string = ctx.getString(R.string.__res_0x7f118036);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.c = string;
        this.g = new ArrayList();
    }

    public final void LJIILL(String str, String str2) {
        String str3;
        String authorUid;
        C1084050eCu c1084050eCuZk1;
        Aweme aweme;
        String groupIdForMob;
        C1084050eCu c1084050eCuZk12;
        Aweme aweme2;
        C1084050eCu c1084050eCuZk13;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        SocialActionsPanelVM socialActionsPanelVM = this.f;
        if (socialActionsPanelVM != null && (c1084050eCuZk13 = socialActionsPanelVM.Zk1()) != null) {
            str3 = c1084050eCuZk13.LIZIZ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        SocialActionsPanelVM socialActionsPanelVM2 = this.f;
        String str4 = "";
        if (socialActionsPanelVM2 == null || (c1084050eCuZk12 = socialActionsPanelVM2.Zk1()) == null || (aweme2 = c1084050eCuZk12.LIZ) == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        SocialActionsPanelVM socialActionsPanelVM3 = this.f;
        if (socialActionsPanelVM3 != null && (c1084050eCuZk1 = socialActionsPanelVM3.Zk1()) != null && (aweme = c1084050eCuZk1.LIZ) != null && (groupIdForMob = aweme.getGroupIdForMob()) != null) {
            str4 = groupIdForMob;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str4);
        eventMapBuilderNewBuilder.appendParam("platform", str2);
        eventMapBuilderNewBuilder.appendParam("enter_type", LJIIIIZZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("copy_code", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.socialpanel.actions.MultiStateDownloadAction", "com.ss.android.ugc.aweme.share.socialpanel.actions.MultiStateDownloadAction", "mobCopyCode", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}

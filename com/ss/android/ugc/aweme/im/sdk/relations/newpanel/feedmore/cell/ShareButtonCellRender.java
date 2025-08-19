package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.cell;

import X.AbstractC1749860vWn;
import X.C05NZ;
import X.C0MQ6;
import X.C1373505Ja;
import X.C1744080vNT;
import X.C1752360vap;
import X.C1838580xpt;
import X.C1838710xq6;
import X.C1839400xrD;
import X.C1840270xsc;
import X.C1840280xsd;
import X.C1842120xvb;
import X.C1842350xvy;
import X.C1842960xwx;
import X.C1843500xxp;
import X.C1843540xxt;
import X.InterfaceC1838030xp0;
import X.InterfaceC1838040xp1;
import X.InterfaceC1838610xpw;
import X.InterfaceC1838620xpx;
import X.InterfaceC1840010xsC;
import X.InterfaceC1840020xsD;
import X.InterfaceC1840290xse;
import X.InterfaceC555920LkR;
import X.InterfaceC857550Xdm;
import Y.ACListenerS258S0200000_36;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.abtest.ImPickerFeedMoreAbExp;
import com.ss.android.ugc.aweme.im.picker.CellStyle;
import com.ss.android.ugc.aweme.im.picker.ChangeType;
import com.ss.android.ugc.aweme.im.picker.params.provided.render.BadgeType;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.utils.ShareAction;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.PickerTitleTagRender;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.IncentiveAvatarDecorView;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.share.model.IncentiveFeedShareTask;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS612S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class ShareButtonCellRender extends AbstractC1749860vWn implements InterfaceC1840020xsD {
    public final SharePackage LIZLLL;
    public final IImShareCallback LJ;
    public final String LJFF;
    public final InterfaceC1840010xsC LJI;
    public final C1843500xxp LJII;
    public final CellStyle LJIIIIZZ;
    public final PickerTitleTagRender LJIIIZ;
    public final Map<String, C1838580xpt> LJIIJ;
    public final List<IMContact> LJIIJJI;

    /* loaded from: classes13.dex */
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class ButtonType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ ButtonType[] $VALUES;
            public static final ButtonType MESSAGE;
            public static final ButtonType SHARE;
            public final String value;

            public static EnumEntries<ButtonType> getEntries() {
                return $ENTRIES;
            }

            public final String getValue() {
                return this.value;
            }

            public static ButtonType[] values() {
                return (ButtonType[]) $VALUES.clone();
            }

            static {
                ButtonType buttonType = new ButtonType("SHARE", 0, "share");
                SHARE = buttonType;
                ButtonType buttonType2 = new ButtonType("MESSAGE", 1, "take_message");
                MESSAGE = buttonType2;
                ButtonType[] buttonTypeArr = {buttonType, buttonType2};
                $VALUES = buttonTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(buttonTypeArr);
            }

            public static ButtonType valueOf(String str) {
                return (ButtonType) Enum.valueOf(ButtonType.class, str);
            }

            public ButtonType(String str, int i, String str2) {
                this.value = str2;
            }
        }
    }

    @Override // X.AbstractC1749860vWn, X.C0MRD
    public final InterfaceC1838620xpx LIZ() {
        return this.LJIIIZ;
    }

    @Override // X.C0MRD
    public final InterfaceC1838610xpw LIZIZ() {
        return this.LJII;
    }

    @Override // X.InterfaceC1840020xsD
    public final List<IMContact> LIZJ() {
        return this.LJIIJJI;
    }

    @Override // X.C0MR9
    public final CellStyle LJI() {
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC549530La8
    public final Map<String, C1838580xpt> LJIIL() {
        return this.LJIIJ;
    }

    @Override // X.C0MR9
    public final C1840270xsc LJII() {
        if (((Boolean) ImPickerFeedMoreAbExp.LIZIZ.getValue()).booleanValue()) {
            return new C1840270xsc(null, null, false, true, null, 223);
        }
        return null;
    }

    @Override // X.AbstractC549530La8
    public final String LJIILIIL(C1842120xvb model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return Companion.ButtonType.SHARE.getValue();
    }

    @Override // X.C0MR9
    public final void LJIIJ(final View view, final C1842120xvb model) {
        final IMContact iMContact;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        if ((C1839400xrD.LIZ & 8) != 0) {
            Object obj = model.LIZJ;
            if (!(obj instanceof IMContact) || (iMContact = (IMContact) obj) == null || C1373505Ja.LIZIZ(view, 500L) || Intrinsics.areEqual(model.LJI, Companion.ButtonType.MESSAGE.getValue())) {
                return;
            }
            final Context context = view.getContext();
            final UrlModel urlModelLIZIZ = C1842960xwx.LIZIZ(context, this.LIZLLL);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("分享给 ");
            sb.append(iMContact.getDisplayName());
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNull(context);
            final C05NZ c05nz = new C05NZ(context);
            c05nz.LIZ.setHint("输入留言");
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.title(strRelease);
            duxAlertDialogBuilder.LJIILL(new InterfaceC857550Xdm() { // from class: X.05MR
                @Override // X.InterfaceC857550Xdm
                public final void loadTopImg(final ImageView imageView) {
                    Intrinsics.checkNotNullParameter(imageView, "imageView");
                    UrlModel urlModel = urlModelLIZIZ;
                    if (urlModel == null) {
                        imageView.setVisibility(8);
                        return;
                    }
                    Context context2 = context;
                    TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.04HG
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                            layoutParams.height = DuxUnitExtensionKt.dp2px(60);
                            layoutParams.width = DuxUnitExtensionKt.dp2px(60);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                        }
                    });
                    LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(C2227308hI.LIZ(urlModel));
                    CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                    builderNewBuilder.cornersRadius(UIUtils.dip2Px(context2, 12.0f));
                    lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.circle(builderNewBuilder.build());
                    lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.intoImageView(imageView);
                    lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.display();
                }
            }, 0);
            duxAlertDialogBuilder.body(c05nz);
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f1144d0, new ACListenerS258S0200000_36(this, c05nz, 8), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f1144d1, new DialogInterface.OnClickListener() { // from class: X.0xsa
                /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
                @Override // android.content.DialogInterface.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onClick(android.content.DialogInterface r6, int r7) {
                    /*
                        r5 = this;
                        com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.cell.ShareButtonCellRender r2 = r5.a
                        android.view.View r1 = r2
                        X.0xvb r0 = r3
                        r2.LJIILL(r1, r0)
                        com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.cell.ShareButtonCellRender r2 = r5.a
                        com.ss.android.ugc.aweme.im.service.model.IMContact r1 = r4
                        X.05NZ r0 = r5
                        r2.getClass()
                        android.widget.EditText r0 = r0.LIZ
                        android.text.Editable r4 = r0.getText()
                        r3 = 0
                        if (r4 == 0) goto L40
                        int r0 = r4.length()
                        if (r0 == 0) goto L3a
                        boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
                        if (r0 == 0) goto L50
                        com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = com.ss.android.ugc.aweme.im.IMInternalProxy.get()
                        com.ss.android.ugc.aweme.im.service.service.IImMessageService r2 = r0.getMessageService()
                        com.ss.android.ugc.aweme.im.service.model.IMUser r1 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r1
                        java.lang.String r1 = r1.getUid()
                        java.lang.String r0 = r4.toString()
                        r2.LJIIZILJ(r1, r0)
                    L3a:
                        int r0 = r4.length()
                        if (r0 != 0) goto L41
                    L40:
                        r3 = 1
                    L41:
                        r0 = r3 ^ 1
                        java.lang.String r1 = "confirm"
                        java.lang.String r0 = java.lang.String.valueOf(r0)
                        X.C1840280xsd.LIZIZ(r1, r0)
                        r6.dismiss()
                        return
                    L50:
                        boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
                        if (r0 == 0) goto L6a
                        com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = com.ss.android.ugc.aweme.im.IMInternalProxy.get()
                        com.ss.android.ugc.aweme.im.service.service.IImMessageService r2 = r0.getMessageService()
                        com.ss.android.ugc.aweme.im.service.model.IMConversation r1 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r1
                        java.lang.String r1 = r1.getConversationId()
                        java.lang.String r0 = r4.toString()
                        r2.LJIIJJI(r1, r0)
                        goto L3a
                    L6a:
                        if (r4 == 0) goto L40
                        goto L3a
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC1840250xsa.onClick(android.content.DialogInterface, int):void");
                }
            }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.cancelable(true);
            DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
            TextView titleView = duxAlertDialogBuild.getTitleView();
            if (titleView != null) {
                titleView.setMaxLines(2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
            C1840280xsd.LIZIZ("show", "0");
        }
    }

    @Override // X.AbstractC549530La8
    public final void LJIILJJIL(View view, C1842120xvb model) {
        IMContact iMContact;
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        Context context;
        Object obj;
        Bundle extras;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        String str = model.LJI;
        if (Intrinsics.areEqual(str, Companion.ButtonType.SHARE.getValue())) {
            LJIILL(view, model);
            return;
        }
        if (!Intrinsics.areEqual(str, Companion.ButtonType.MESSAGE.getValue())) {
            return;
        }
        Object obj2 = model.LIZJ;
        FragmentActivity fragmentActivityLIZJ = null;
        if (!(obj2 instanceof IMContact) || (iMContact = (IMContact) obj2) == null) {
            return;
        }
        C1744080vNT.LJI(view, this.LIZLLL, LinkScene.OUT_SHARE);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Aweme awemeExtractAwemeFromSharePackage = platformAbility.getShare().extractAwemeFromSharePackage(this.LIZLLL);
        if (awemeExtractAwemeFromSharePackage == null) {
            SharePackage sharePackage = this.LIZLLL;
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                obj = extras.get("item_id_string");
            } else {
                obj = null;
            }
            awemeExtractAwemeFromSharePackage = platformAbility.getAweme().getAwemeById((String) obj);
        }
        C1752360vap c1752360vap = C1752360vap.LIZ;
        SharePackage sharePackage2 = this.LIZLLL;
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
        if (interfaceC1838040xp1 != null && (context = interfaceC1838040xp1.context()) != null) {
            fragmentActivityLIZJ = IMExtensionsKt.LIZJ(context);
        }
        C1752360vap.LIZ(c1752360vap, awemeExtractAwemeFromSharePackage, iMContact, sharePackage2, fragmentActivityLIZJ, this.LJ, null, null, null, null, null, 992);
        InterfaceC1838040xp1 interfaceC1838040xp12 = this.LIZ;
        if (interfaceC1838040xp12 == null || (interfaceC1838030xp0LIZIZ = interfaceC1838040xp12.LIZIZ()) == null) {
            return;
        }
        interfaceC1838030xp0LIZIZ.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [com.ss.android.ugc.aweme.im.service.model.IMContact[], java.io.Serializable] */
    public final void LJIILL(View view, C1842120xvb c1842120xvb) {
        IMContact iMContact;
        String string;
        Context context;
        Bundle extras;
        InterfaceC555920LkR interfaceC555920LkRLIZ;
        Object obj = c1842120xvb.LIZJ;
        if ((obj instanceof IMContact) && (iMContact = (IMContact) obj) != null) {
            InterfaceC1840010xsC interfaceC1840010xsC = this.LJI;
            if (interfaceC1840010xsC != null) {
                Bundle bundle = new Bundle();
                bundle.putStringArray("conversation_ids", (String[]) IMInternalProxy.get().getShareService().LJIILL(new IMContact[]{iMContact}).toArray(new String[0]));
                bundle.putSerializable("im_share_more_panel_contact", iMContact);
                bundle.putString("im_share_enter_method", this.LJFF);
                bundle.putSerializable("edit_page_share_contactS", new IMContact[]{iMContact});
                interfaceC1840010xsC.LIZJ(bundle);
            }
            if (C1842960xwx.LIZ(iMContact, this.LIZLLL, false)) {
                ((ArrayList) this.LJIIJJI).add(iMContact);
                InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
                if (interfaceC1838040xp1 != null && (interfaceC555920LkRLIZ = interfaceC1838040xp1.LIZ()) != null) {
                    c1842120xvb.LJI = Companion.ButtonType.MESSAGE.getValue();
                    interfaceC555920LkRLIZ.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(new C0MQ6(c1842120xvb, "changeToTakeMessage", ChangeType.BUTTON_STATE)));
                }
                if (this.LIZLLL != null) {
                    C1744080vNT.LJI(view, this.LIZLLL, LinkScene.OUT_SHARE);
                    C1842350xvy c1842350xvy = new C1842350xvy();
                    c1842350xvy.LIZJ = this.LIZLLL;
                    c1842350xvy.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(iMContact);
                    c1842350xvy.LJFF = this.LJ;
                    InterfaceC1840290xse jingxuanBiz = PlatformAbility.LIZIZ.getJingxuanBiz();
                    SharePackage sharePackage = this.LIZLLL;
                    if (sharePackage == null || (extras = sharePackage.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
                        string = "";
                    }
                    boolean zLIZ = jingxuanBiz.LIZ(string, true);
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity != null) {
                        c1842350xvy.LJIIIIZZ = new FloatingTipsParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(topActivity.getWindow()), null, null, null, null, null, 62);
                    }
                    if (zLIZ) {
                        c1842350xvy.LJIIIIZZ = new C1838710xq6(0);
                    }
                    ShareParams shareParamsLIZ = c1842350xvy.LIZ();
                    InterfaceC1838040xp1 interfaceC1838040xp12 = this.LIZ;
                    if (interfaceC1838040xp12 != null && (context = interfaceC1838040xp12.context()) != null) {
                        ShareAction.LIZIZ(context, shareParamsLIZ, new ALambdaS612S0200000_36(shareParamsLIZ, iMContact, 8));
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0xxp] */
    public ShareButtonCellRender(final SharePackage sharePackage, IImShareCallback iImShareCallback, String str, InterfaceC1840010xsC interfaceC1840010xsC) {
        CellStyle cellStyle;
        this.LIZLLL = sharePackage;
        this.LJ = iImShareCallback;
        this.LJFF = str;
        this.LJI = interfaceC1840010xsC;
        this.LJII = new C1843540xxt(sharePackage) { // from class: X.0xxp
            public final SharePackage LJ;

            {
                super(((Boolean) ImPickerFeedMoreAbExp.LIZIZ.getValue()).booleanValue());
                this.LJ = sharePackage;
            }

            @Override // X.C1843510xxq, X.InterfaceC1838610xpw
            public final List<C319460CXl> LJ(C1842120xvb model) {
                String strLIZIZ;
                Long longOrNull;
                IMUser iMUser;
                Intrinsics.checkNotNullParameter(model, "model");
                List<C319460CXl> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C319460CXl(BadgeType.ACTIVE.getValue(), new Object()));
                Object obj = model.LIZJ;
                if ((obj instanceof IMUser) && (iMUser = (IMUser) obj) != null && ConversationExtKt.LLJJJIL(iMUser)) {
                    listMutableListOf.add(new C319460CXl(BadgeType.AITAG.getValue(), new Object()));
                } else if (listMutableListOf == null) {
                    listMutableListOf = CollectionsKt__CollectionsKt.emptyList();
                }
                Object obj2 = model.LIZJ;
                if ((obj2 instanceof IMContact) && obj2 != null && (strLIZIZ = C1749190vVi.LIZIZ(obj2)) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZIZ)) != null) {
                    long jLongValue = longOrNull.longValue();
                    C1082410eAG c1082410eAG = IncentiveFeedShareTask.Companion;
                    SharePackage sharePackage2 = this.LJ;
                    c1082410eAG.getClass();
                    IncentiveFeedShareTask incentiveFeedShareTaskLIZ = C1082410eAG.LIZ(sharePackage2);
                    if (incentiveFeedShareTaskLIZ == null) {
                        return listMutableListOf;
                    }
                    List<Long> friendWhiteList = incentiveFeedShareTaskLIZ.getFriendWhiteList();
                    if (friendWhiteList == null) {
                        friendWhiteList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (friendWhiteList.contains(Long.valueOf(jLongValue))) {
                        return CollectionsKt__CollectionsJVMKt.listOf(new C319460CXl(BadgeType.INCENTIVE.getValue(), new Object()));
                    }
                }
                return listMutableListOf;
            }

            @Override // X.C1843510xxq, X.InterfaceC1838610xpw
            public final View LIZJ(Context context, C319460CXl badgeData, C1842120xvb model, InterfaceC1838040xp1 interfaceC1838040xp1) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(badgeData, "badgeData");
                Intrinsics.checkNotNullParameter(model, "model");
                if (badgeData.LIZ == BadgeType.INCENTIVE.getValue()) {
                    IncentiveAvatarDecorView incentiveAvatarDecorView = new IncentiveAvatarDecorView(context, null, 6);
                    incentiveAvatarDecorView.LIZ(this.LIZJ);
                    return incentiveAvatarDecorView;
                }
                int i = badgeData.LIZ;
                if (i == BadgeType.ACTIVE.getValue()) {
                    return new C1843520xxr(context, interfaceC1838040xp1, this.LIZJ, 2);
                }
                if (i != BadgeType.AITAG.getValue()) {
                    return null;
                }
                return new C1107004En(context, this.LIZJ) { // from class: X.04Eo
                    @Override // android.widget.ImageView, android.view.View
                    public final void onDetachedFromWindow() {
                        super.onDetachedFromWindow();
                        ImageStopLossLanect.clearImage(this);
                    }

                    @Override // X.C1107004En, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pic.par2.provided.v.AvatarAITagView", "com_ss_android_ugc_aweme_im_picker_params_provided_view_AvatarAITagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, Integer.valueOf(R.drawable.im_icon_ai), null, z);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }
                };
            }
        };
        if (((Boolean) ImPickerFeedMoreAbExp.LIZIZ.getValue()).booleanValue()) {
            cellStyle = CellStyle.SMALL;
        } else {
            cellStyle = CellStyle.NORMAL;
        }
        this.LJIIIIZZ = cellStyle;
        this.LJIIIZ = new PickerTitleTagRender("more_share", false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Companion.ButtonType buttonType = Companion.ButtonType.SHARE;
        linkedHashMap.put(buttonType.getValue(), new C1838580xpt(buttonType.getValue(), "分享", Integer.valueOf(R.color.ConstTextInverse), Integer.valueOf(R.drawable.im_search_share_btn_bg), true, 96));
        Companion.ButtonType buttonType2 = Companion.ButtonType.MESSAGE;
        linkedHashMap.put(buttonType2.getValue(), new C1838580xpt(buttonType2.getValue(), "捎句话", Integer.valueOf(R.color.__res_0x7f0610f8), Integer.valueOf(R.drawable.im_search_take_message_btn_bg), true, 96));
        this.LJIIJ = linkedHashMap;
        this.LJIIJJI = new ArrayList();
    }
}

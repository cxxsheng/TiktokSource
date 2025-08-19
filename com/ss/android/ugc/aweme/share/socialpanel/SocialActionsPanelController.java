package com.ss.android.ugc.aweme.share.socialpanel;

import X.C0LND;
import X.C0MZA;
import X.C1067490dmC;
import X.C1068800doJ;
import X.C1079320e5H;
import X.C1081320e8V;
import X.C1082710eAk;
import X.C1082860eAz;
import X.C1083260eBd;
import X.C1083300eBh;
import X.C1083430eBu;
import X.C1083450eBw;
import X.C1083510eC2;
import X.C1083540eC5;
import X.C1083550eC6;
import X.C1083830eCY;
import X.C1083870eCc;
import X.C1083880eCd;
import X.C1084000eCp;
import X.C1084050eCu;
import X.C1084280eDH;
import X.C1084290eDI;
import X.C1087900eJ7;
import X.C1093580eSH;
import X.C10W6;
import X.C1387040m5b;
import X.C1390260mAn;
import X.C14BS;
import X.C1656390t62;
import X.C1844200xyx;
import X.C194868115r;
import X.C21621719cq;
import X.C421970GZs;
import X.InterfaceC1067450dm8;
import X.InterfaceC1067480dmB;
import X.InterfaceC1083010eBE;
import X.InterfaceC1083380eBp;
import X.InterfaceC1083810eCW;
import X.InterfaceC1083840eCZ;
import X.InterfaceC1083850eCa;
import X.InterfaceC1083860eCb;
import X.InterfaceC1084240eDD;
import X.InterfaceC1087550eIY;
import X.InterfaceC1094210eTI;
import X.InterfaceC1428605bl;
import X.InterfaceC19423310s8;
import X.InterfaceC549240LZf;
import X.InterfaceC549260LZh;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.hitrank.IHitRankService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionActionExtension;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.socialpanel.SocialActionsPanelController;
import com.ss.android.ugc.aweme.share.socialpanel.actions.DanmakuSwitchAction;
import com.ss.android.ugc.aweme.share.socialpanel.actions.MultiStateDownloadAction;
import com.ss.android.ugc.aweme.share.socialpanel.viewmodel.SocialActionsPanelVM;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS600S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes18.dex */
public final class SocialActionsPanelController extends SimpleImShareCallback implements InterfaceC549260LZh, InterfaceC1428605bl, InterfaceC1083010eBE, InterfaceC1083860eCb {
    public final C1083830eCY components;
    public final Context context;
    public final InterfaceC1083810eCW dialogCallback;
    public InterfaceC1083850eCa mActionBarCallback;
    public ActionsManager mActionsManager;
    public C1084000eCp mCommandShareParams;
    public final List<InterfaceC1083380eBp> panelItems;
    public final Observer<Pair<Boolean, Float>> speedPlayObserver;
    public static final C1083880eCd Companion = new Object() { // from class: X.0eCd
    };
    public static final Lazy<Integer> messageItemHeight$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(596));
    public static final Lazy<Float> maxVisibleCellCount$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(595));

    @Override // X.InterfaceC1083860eCb
    public InterfaceC549260LZh getActionListener() {
        return this;
    }

    @Override // X.InterfaceC1083860eCb
    public InterfaceC1428605bl getChannelListener() {
        return this;
    }

    @Override // X.InterfaceC1083860eCb
    public InterfaceC1083010eBE getContactSelectListener() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onChannelShare(String channel, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareCancel(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // X.InterfaceC1083860eCb
    public Context getContext() {
        return this.context;
    }

    public final LinkedHashSet<IMContact> LIZIZ() {
        return this.components.LIZJ.g;
    }

    public final void cancelDownload() {
        InterfaceC1083850eCa interfaceC1083850eCa = this.mActionBarCallback;
        if (interfaceC1083850eCa != null) {
            interfaceC1083850eCa.cancelDownload();
        }
    }

    @Override // X.InterfaceC1083010eBE
    public void closeDialog() {
        this.dialogCallback.doDismiss();
    }

    @Override // X.InterfaceC1083860eCb
    public void closePanel() {
        this.dialogCallback.doDismiss();
    }

    @Override // X.InterfaceC1083860eCb
    public SocialActionsPanelVM getViewModel() {
        return this.components.LIZJ;
    }

    public final int getCompletelyVisibleMsgCellCount() {
        return this.components.LIZLLL.getCompletelyVisibleItemCount();
    }

    public final String getPanelType() {
        if (Intrinsics.areEqual(this.components.LIZIZ.LIZJ, "long_press")) {
            return "long_press";
        }
        return "share_panel";
    }

    public final String getPlatformForShareMob() {
        if (Intrinsics.areEqual(this.components.LIZIZ.LIZJ, "long_press")) {
            return "chat";
        }
        return "chat_head";
    }

    public final boolean needShareToDailyCell() {
        if ((this.components.LIZIZ.LJIIL instanceof AwemeSharePackage) && C1093580eSH.LIZIZ.getCommonService().LJFF(this.components.LIZIZ.LIZ)) {
            return true;
        }
        return false;
    }

    public final boolean LIZ() {
        if (!C1083510eC2.LIZIZ() && !C1083510eC2.LIZJ()) {
            if (!C0MZA.LIZ() || !Intrinsics.areEqual(this.components.LIZIZ.LIZIZ, "inside_flashback")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final String getEnterMethodForMob() {
        if (!Intrinsics.areEqual(this.components.LIZIZ.LIZJ, "normal_share") && !Intrinsics.areEqual(this.components.LIZIZ.LIZJ, "click_share_button")) {
            return this.components.LIZIZ.LIZJ;
        }
        return "more_button";
    }

    public final void resetSpeedPlayStatus() {
        NextLiveData<Pair<Boolean, Float>> nextLiveData;
        NextLiveData<Pair<Boolean, Float>> nextLiveData2;
        C1656390t62 c1656390t62LJJJJIZL = this.mActionsManager.LJJJJIZL();
        if (c1656390t62LJJJJIZL != null && (nextLiveData2 = c1656390t62LJJJJIZL.b) != null) {
            nextLiveData2.setValue(new Pair<>(Boolean.FALSE, Float.valueOf(0.0f)));
        }
        C1656390t62 c1656390t62LJJJJIZL2 = this.mActionsManager.LJJJJIZL();
        if (c1656390t62LJJJJIZL2 != null && (nextLiveData = c1656390t62LJJJJIZL2.b) != null) {
            nextLiveData.removeObserver(this.speedPlayObserver);
        }
    }

    public final int getContactAreaHeight() {
        int iIntValue;
        int i = 0;
        for (Object obj : this.panelItems) {
            if (!(obj instanceof C1083550eC6) && !(obj instanceof C1083540eC5)) {
                if (obj instanceof C1083430eBu) {
                    iIntValue = UnitUtils.dp2px(68.0d);
                } else {
                    Companion.getClass();
                    iIntValue = messageItemHeight$delegate.getValue().intValue();
                }
            } else {
                iIntValue = 0;
            }
            i += iIntValue;
        }
        Companion.getClass();
        return RangesKt___RangesKt.coerceAtMost(i, (int) (maxVisibleCellCount$delegate.getValue().floatValue() * messageItemHeight$delegate.getValue().intValue()));
    }

    public final void sendMessages() {
        if (C1083510eC2.LIZIZ()) {
            return;
        }
        SharePackage sharePackage = this.components.LIZIZ.LJIIL;
        sharePackage.getExtras().putString("click_btn", this.mActionsManager.n.getExtras().getString("click_btn"));
        LinkedHashSet<IMContact> linkedHashSetLIZIZ = LIZIZ();
        if (linkedHashSetLIZIZ.size() > 0) {
            final List<? extends IMContact> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.toList(linkedHashSetLIZIZ));
            IMProxy.get().getShareService().LJJIIJ(this.context, mutableList, sharePackage, new Callback(this) { // from class: X.0eCU
                public final /* synthetic */ SocialActionsPanelController LIZIZ;

                {
                    this.LIZIZ = this;
                }

                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    Boolean bool = (Boolean) obj;
                    for (IMContact iMContact : mutableList) {
                        C1082860eAz c1082860eAz = new C1082860eAz();
                        SocialActionsPanelController socialActionsPanelController = this.LIZIZ;
                        C1084050eCu c1084050eCu = socialActionsPanelController.components.LIZIZ;
                        c1082860eAz.LIZ = c1084050eCu.LIZ;
                        c1082860eAz.LIZIZ = iMContact;
                        c1082860eAz.LIZJ = c1084050eCu.LIZIZ;
                        c1082860eAz.LIZLLL = socialActionsPanelController.getEnterMethodForMob();
                        c1082860eAz.LJ = socialActionsPanelController.getPlatformForShareMob();
                        c1082860eAz.LJIIIIZZ = Integer.valueOf(FeedPinchService.INSTANCE.isFromPinchStableView(socialActionsPanelController.mActionsManager.f, socialActionsPanelController.components.LIZIZ.LIZIZ, c1082860eAz.LIZ));
                        c1082860eAz.LJIIIZ = socialActionsPanelController.mActionsManager.n.getExtras().getString("click_btn");
                        if (bool.booleanValue()) {
                            Map<String, String> mapLIZIZ = C21621719cq.LIZIZ(c1082860eAz);
                            SocialActionsPanelController socialActionsPanelController2 = this.LIZIZ;
                            Intrinsics.checkNotNull(mapLIZIZ);
                            C1068800doJ.LJIIIIZZ(mapLIZIZ, socialActionsPanelController2.getTrackNode(c1082860eAz));
                            mapLIZIZ.put("panel_type", socialActionsPanelController2.getPanelType());
                            IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
                            if (iPoiMobServiceLJJIJIL != null) {
                                iPoiMobServiceLJJIJIL.LJJII(socialActionsPanelController2.components.LIZIZ.LIZ, mapLIZIZ);
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_video_success", mapLIZIZ, "com.ss.android.ugc.aweme.share.socialpanel.SocialActionsPanelController", "com.ss.android.ugc.aweme.share.socialpanel.SocialActionsPanelController$sendMessages$2$1", "run", "(Ljava/lang/Boolean;)V", "0");
                        } else {
                            IMProxy.get().getShareService().LJLLLLLL(this.LIZIZ.components.LIZIZ.LJIIL, CollectionsKt__CollectionsKt.arrayListOf(iMContact));
                        }
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1083860eCb
    public void onActionBarReady(InterfaceC1083850eCa actionBarCallback) {
        Intrinsics.checkNotNullParameter(actionBarCallback, "actionBarCallback");
        this.mActionBarCallback = actionBarCallback;
    }

    @Override // X.InterfaceC1083860eCb
    public void insertActions(List<? extends InterfaceC549240LZf> actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        InterfaceC1083850eCa interfaceC1083850eCa = this.mActionBarCallback;
        if (interfaceC1083850eCa != null) {
            interfaceC1083850eCa.insertActions(actions);
        }
    }

    @Override // X.InterfaceC1083860eCb
    public void insertDanSettingActions(List<? extends InterfaceC549240LZf> actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        InterfaceC1083850eCa interfaceC1083850eCa = this.mActionBarCallback;
        if (interfaceC1083850eCa != null) {
            interfaceC1083850eCa.insertDanSettingActions(actions);
        }
    }

    public boolean isContactSelected(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        return LIZIZ().contains(contact);
    }

    @Override // X.InterfaceC1083860eCb
    public boolean isIMContactSelected(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        return this.components.LIZJ.h.contains(contact);
    }

    @Override // X.InterfaceC1083860eCb
    public void removeActions(List<? extends InterfaceC549240LZf> actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        InterfaceC1083850eCa interfaceC1083850eCa = this.mActionBarCallback;
        if (interfaceC1083850eCa != null) {
            interfaceC1083850eCa.removeActions(actions);
        }
    }

    @Override // X.InterfaceC1083860eCb
    public void contactClickedAtPosition(Rect position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.dialogCallback.adjustMessagePanel(CollectionsKt___CollectionsKt.toList(LIZIZ()), position);
    }

    public final InterfaceC1067450dm8 getTrackNode(C1082860eAz c1082860eAz) {
        String aid;
        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
        Context context = this.components.LIZ;
        String str = c1082860eAz.LIZJ;
        Aweme aweme = c1082860eAz.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(context, str, aid);
        c1067490dmC.getClass();
        return C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ);
    }

    @Override // X.InterfaceC1083010eBE
    public boolean checkSelectLimit(IMContact iMContact) {
        int iLIZIZ = IMProxy.get().getSpService().LIZIZ();
        if (LIZIZ().size() < iLIZIZ || CollectionsKt___CollectionsKt.contains(LIZIZ(), iMContact)) {
            return true;
        }
        Context context = this.context;
        DmtToast.makeNeutralToast(context, context.getString(R.string.__res_0x7f1181d2, Integer.valueOf(iLIZIZ))).show();
        return false;
    }

    @Override // X.InterfaceC1083010eBE
    public void onDeselect(IMContact iMContact) {
        if (iMContact != null && !LIZ()) {
            LinkedHashSet<IMContact> linkedHashSetLIZIZ = LIZIZ();
            if (linkedHashSetLIZIZ.contains(iMContact)) {
                linkedHashSetLIZIZ.remove(iMContact);
            }
            if (C1083510eC2.LIZIZ()) {
                List<? extends IMContact> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ());
                InterfaceC1083840eCZ interfaceC1083840eCZ = this.components.LJ;
                if (interfaceC1083840eCZ != null) {
                    interfaceC1083840eCZ.LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ()));
                }
                this.dialogCallback.adjustMessagePanel(mutableList, null);
            }
        }
    }

    @Override // X.InterfaceC1083010eBE
    public void onIMContactSelect(IMContact iMContact) {
        if (iMContact != null && C0MZA.LIZ() && Intrinsics.areEqual(this.components.LIZIZ.LIZIZ, "inside_flashback")) {
            LinkedHashSet<IMContact> linkedHashSet = this.components.LIZJ.h;
            if (!linkedHashSet.contains(iMContact)) {
                linkedHashSet.add(iMContact);
            }
            this.components.LIZLLL.LIZ();
        }
    }

    public final void insertShareToDailyCell(boolean z) {
        Object next;
        if (!z) {
            return;
        }
        String string = BrandService.INSTANCE.getString("分享到{social_brand}");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            string = orNull.abTestService().shareToDailyText();
        }
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_ui_masklayer2_OptionActionExtension = MonsterSingleTon.com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionActionExtension(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_ui_masklayer2_OptionActionExtension, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_ui_masklayer2_OptionActionExtension.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((OptionActionExtension) next).actionType() == 100) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        OptionActionExtension optionActionExtension = (OptionActionExtension) next;
        if (optionActionExtension != null) {
            C1083870eCc c1083870eCc = new C1083870eCc();
            c1083870eCc.LIZ = this.mActionsManager;
            c1083870eCc.LIZIZ = z;
            OptionAction optionActionLIZ = optionActionExtension.LIZ(c1083870eCc);
            if (optionActionLIZ != null) {
                this.components.LIZJ.Yk1(new C1083300eBh(new C1083260eBd(C10W6.LJ(C10W6.LIZJ()), string, 0, 12, 0), optionActionLIZ, z), -1);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public boolean onPreShare(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String str = "";
        String string = sharePackage.getExtras().getString("aid", "");
        if (string != null) {
            str = string;
        }
        if (ShareDependServiceImpl.LJJLIIIJ().LIZLLL(AwemeService.LJIJI().LJI(str))) {
            DmtToast.makeNegativeToast(this.context, R.string.__res_0x7f110288).show();
            return false;
        }
        InterfaceC1087550eIY interfaceC1087550eIY = this.components.LIZIZ.LJIIJJI;
        if (interfaceC1087550eIY != null) {
            return interfaceC1087550eIY.onPreShare(sharePackage);
        }
        return true;
    }

    @Override // X.InterfaceC1428605bl
    public void onChannelClicked(InterfaceC1094210eTI channel) {
        boolean zLJI;
        Intrinsics.checkNotNullParameter(channel, "channel");
        boolean zIntercept = this.components.LIZIZ.LJIIL.intercept(channel, this.context);
        if (!zIntercept) {
            Context context = this.context;
            Intrinsics.checkNotNullParameter(context, "context");
            zLJI = UGFileUtilsKt.checkPermission();
        } else {
            zLJI = true;
        }
        String strKey = channel.key();
        if (!Intrinsics.areEqual(strKey, "weixin") && !Intrinsics.areEqual(strKey, "qq")) {
            if (!zIntercept) {
                zLJI = channel.LJI(this.context, this.components.LIZIZ.LJIIL.selectContent(channel));
            }
            InterfaceC1084240eDD interfaceC1084240eDD = this.components.LIZIZ.LJIIJ;
            if (interfaceC1084240eDD != null) {
                interfaceC1084240eDD.onChannelShare(channel.key(), zLJI, this.components.LIZIZ.LJIIL, this.context);
            }
        } else {
            C1084000eCp c1084000eCp = this.mCommandShareParams;
            c1084000eCp.LJIIJ = this.components.LIZIZ.LJIIL.selectContent(channel);
            c1084000eCp.LJI = channel.key();
            ShareProxyService.shareService().startCommandShare(this.mCommandShareParams, "");
            InterfaceC1084240eDD interfaceC1084240eDD2 = this.components.LIZIZ.LJIIJ;
            if (interfaceC1084240eDD2 != null) {
                interfaceC1084240eDD2.onChannelShare(channel.key(), zLJI, this.components.LIZIZ.LJIIL, this.context);
            }
        }
        if (!channel.s2()) {
            this.dialogCallback.doDismiss();
        }
    }

    @Override // X.InterfaceC1083010eBE
    public void onSelect(IMContact iMContact) {
        String str;
        if (iMContact == null) {
            return;
        }
        ShareDependService.LIZ.getClass();
        C1081320e8V.LIZ().LJIJ(this.context, this.components.LIZIZ.LIZ);
        if (LIZ()) {
            this.dialogCallback.doDismiss();
            return;
        }
        String aid = null;
        if (C1083510eC2.LIZJ()) {
            LinkedHashSet<IMContact> linkedHashSetLIZIZ = LIZIZ();
            if (true ^ linkedHashSetLIZIZ.contains(iMContact)) {
                linkedHashSetLIZIZ.add(iMContact);
            }
            InterfaceC19423310s8 interfaceC19423310s8FeedService = RelationService.INSTANCE.feedService();
            Aweme aweme = this.components.LIZIZ.LIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            interfaceC19423310s8FeedService.LJIIL(aid, "share");
            return;
        }
        if (!checkSelectLimit(iMContact)) {
            return;
        }
        LinkedHashSet<IMContact> linkedHashSetLIZIZ2 = LIZIZ();
        if (!linkedHashSetLIZIZ2.contains(iMContact)) {
            linkedHashSetLIZIZ2.add(iMContact);
        }
        if (!C1083510eC2.LIZIZ()) {
            return;
        }
        C1082860eAz c1082860eAz = new C1082860eAz();
        C1084050eCu c1084050eCu = this.components.LIZIZ;
        c1082860eAz.LIZ = c1084050eCu.LIZ;
        c1082860eAz.LIZIZ = iMContact;
        c1082860eAz.LIZJ = c1084050eCu.LIZIZ;
        if (Intrinsics.areEqual(c1084050eCu.LIZJ, "long_press")) {
            str = this.components.LIZIZ.LIZJ;
        } else {
            str = "icon";
        }
        c1082860eAz.LIZLLL = str;
        c1082860eAz.LJ = getPlatformForShareMob();
        c1082860eAz.LJIIIIZZ = Integer.valueOf(FeedPinchService.INSTANCE.isFromPinchStableView(this.mActionsManager.f, this.components.LIZIZ.LIZIZ, c1082860eAz.LIZ));
        Map<String, String> mapLIZIZ = C21621719cq.LIZIZ(c1082860eAz);
        Intrinsics.checkNotNull(mapLIZIZ);
        C1068800doJ.LJIIIIZZ(mapLIZIZ, getTrackNode(c1082860eAz));
        mapLIZIZ.put("panel_type", getPanelType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_video", mapLIZIZ, "com.ss.android.ugc.aweme.share.socialpanel.SocialActionsPanelController", "com.ss.android.ugc.aweme.share.socialpanel.SocialActionsPanelController", "onSelect", "(Lcom/ss/android/ugc/aweme/im/service/model/IMContact;)V", "0");
        List<IMContact> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ());
        InterfaceC1083840eCZ interfaceC1083840eCZ = this.components.LJ;
        if (interfaceC1083840eCZ != null) {
            interfaceC1083840eCZ.LIZ(mutableList);
        }
        if (LIZIZ().size() == 1) {
            this.dialogCallback.adjustMessagePanel(mutableList, null);
        } else {
            this.dialogCallback.adjustMessagePanel(mutableList, null);
        }
    }

    public final void shareProcedure(boolean z) {
        int length;
        String editContent;
        String editContent2;
        if (!onPreShare(this.components.LIZIZ.LJIIL)) {
            CrashlyticsWrapper.log("NewSharePanelController cancel share by callback");
            return;
        }
        if (LIZIZ().isEmpty()) {
            DmtToast.makeNegativeToast(this.context, R.string.__res_0x7f118135).show();
            return;
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ());
        InterfaceC1083840eCZ interfaceC1083840eCZ = this.components.LJ;
        if (interfaceC1083840eCZ != null && (editContent2 = interfaceC1083840eCZ.getEditContent()) != null) {
            length = editContent2.length();
        } else {
            length = 0;
        }
        if (length > IMProxy.get().getMessageService().LJJI()) {
            DmtToast.makeNegativeToast(this.context, R.string.__res_0x7f11811a).show();
            return;
        }
        Context context = this.context;
        C1083830eCY c1083830eCY = this.components;
        SharePackage sharePackage = c1083830eCY.LIZIZ.LJIIL;
        InterfaceC1083840eCZ interfaceC1083840eCZ2 = c1083830eCY.LJ;
        if (interfaceC1083840eCZ2 == null || (editContent = interfaceC1083840eCZ2.getEditContent()) == null) {
            editContent = "";
        }
        IMProxy.get().getShareService().LJLJLJ(new C1844200xyx(context, sharePackage, mutableList, z, editContent, new ALambdaS600S0200000_24(this, (SocialActionsPanelController) mutableList, (List<IMContact>) 15)));
    }

    public boolean isTouchInsideActionBar(float f, float f2) {
        InterfaceC1083850eCa interfaceC1083850eCa = this.mActionBarCallback;
        if (interfaceC1083850eCa != null) {
            return interfaceC1083850eCa.LIZ(f, f2);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> contractList) {
        int i;
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        if (sharePackage != null) {
            this.dialogCallback.doDismiss();
            if (Intrinsics.areEqual(sharePackage.getItemType(), "live")) {
                if (sharePackage.isFeedLiveShare()) {
                    i = R.string.__res_0x7f114965;
                } else {
                    i = R.string.__res_0x7f114964;
                }
                DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), i).show();
            }
            Bundle extras = sharePackage.getExtras();
            if (Intrinsics.areEqual(extras.getString("is_star"), ProfileManager.VERSION)) {
                IHitRankService.LIZ.getClass();
                C194868115r.LIZ();
                C421970GZs.LIZ.LIZJ(3, extras.getString("author_id", ""), extras.getString("sec_author_id", ""), null);
            }
            EventBusWrapper.post(new C0LND(null));
        }
        InterfaceC1087550eIY interfaceC1087550eIY = this.components.LIZIZ.LJIIJJI;
        if (interfaceC1087550eIY != null) {
            interfaceC1087550eIY.onShareSuccessWithUser(sharePackage, contractList);
        }
    }

    public final void doReport(SharePackage sharePackage, List<IMContact> list) {
        String uid;
        if (sharePackage != null && sharePackage.isFeedLiveShare() && list != null && list.size() > 0) {
            String string = sharePackage.getExtras().getString("enter_from");
            long j = sharePackage.getExtras().getLong("anchor_id");
            long j2 = sharePackage.getExtras().getLong("room_id");
            long j3 = sharePackage.getExtras().getLong("privacy_status");
            String string2 = sharePackage.getExtras().getString("event_page");
            if (list != null) {
                for (IMContact iMContact : list) {
                    if (iMContact instanceof IMUser) {
                        uid = ((IMUser) iMContact).getUid();
                    } else {
                        uid = "";
                    }
                    C14BS.LIZIZ.getMobService().LIZJ(Long.valueOf(j), string, string2, Long.valueOf(j2), Long.valueOf(j3), uid, IMProxy.get().getContactService().LJJIL(iMContact), "", "");
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> contractList, IMError iMError) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        InterfaceC1087550eIY interfaceC1087550eIY = this.components.LIZIZ.LJIIJJI;
        if (interfaceC1087550eIY != null) {
            interfaceC1087550eIY.LIZIZ(sharePackage, contractList);
        }
    }

    @Override // X.InterfaceC549260LZh
    public void onActionClicked(InterfaceC549240LZf action, boolean z, View view) {
        String strKey;
        Intrinsics.checkNotNullParameter(action, "action");
        C1083830eCY c1083830eCY = this.components;
        c1083830eCY.LIZJ.r = true;
        if (action instanceof DanmakuSwitchAction) {
            ((C1084280eDH) action).execute(this.context, c1083830eCY.LIZIZ.LJIIL);
            if (z) {
                this.dialogCallback.doDismiss();
                return;
            }
            return;
        }
        if (action instanceof MultiStateDownloadAction) {
            if (z) {
                return;
            }
            SharePackage sharePackage = c1083830eCY.LIZIZ.LJIIL;
            Bundle extras = sharePackage.getExtras();
            MultiStateDownloadAction multiStateDownloadAction = (MultiStateDownloadAction) action;
            InterfaceC1094210eTI interfaceC1094210eTI = multiStateDownloadAction.e;
            if (interfaceC1094210eTI == null || (strKey = interfaceC1094210eTI.key()) == null) {
                strKey = "";
            }
            extras.putString("specific_platform", strKey);
            sharePackage.getExtras().putString("panel_type", getPanelType());
            InterfaceC1084240eDD interfaceC1084240eDD = this.components.LIZIZ.LJIIJ;
            if (interfaceC1084240eDD == null) {
                return;
            }
            interfaceC1084240eDD.onChannelShare(multiStateDownloadAction.key(), true, sharePackage, this.context);
            return;
        }
        if (action instanceof C1084290eDI) {
            if (view == null) {
                return;
            }
            ((C1084280eDH) action).a.b.LIZIZ(view);
        } else {
            if (!(action instanceof SheetAction)) {
                return;
            }
            SheetAction sheetAction = (SheetAction) action;
            if (!c1083830eCY.LIZIZ.LJIIL.interceptSheetAction(sheetAction, this.context)) {
                sheetAction.execute(this.context, this.components.LIZIZ.LJIIL);
            }
            InterfaceC1084240eDD interfaceC1084240eDD2 = this.components.LIZIZ.LJIIJ;
            if (interfaceC1084240eDD2 != null) {
                interfaceC1084240eDD2.onChannelShare(sheetAction.key(), true, this.components.LIZIZ.LJIIL, this.context);
            }
            if (!sheetAction.enable() && !sheetAction.dismissForDisableAction()) {
                return;
            }
            this.dialogCallback.doDismiss();
        }
    }

    public SocialActionsPanelController(Context context, C1083830eCY components, InterfaceC1083810eCW dialogCallback) {
        boolean z;
        boolean z2;
        int iLJI;
        List<String> listMutableListOf;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        AwemeRawAd awemeRawAdLIZIZ;
        ComponentActivity componentActivity;
        C1656390t62 c1656390t62LJJJJIZL;
        NextLiveData<Pair<Boolean, Float>> nextLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(dialogCallback, "dialogCallback");
        this.context = context;
        this.components = components;
        this.dialogCallback = dialogCallback;
        C1084000eCp c1084000eCp = components.LIZJ.e;
        Intrinsics.checkNotNull(c1084000eCp);
        this.mCommandShareParams = c1084000eCp;
        ActionsManager actionsManager = components.LIZJ.d;
        Intrinsics.checkNotNull(actionsManager);
        this.mActionsManager = actionsManager;
        this.panelItems = components.LIZJ.f;
        AObjectS162S0100000_24 aObjectS162S0100000_24 = new AObjectS162S0100000_24(this, 133);
        this.speedPlayObserver = aObjectS162S0100000_24;
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (c1656390t62LJJJJIZL = actionsManager.LJJJJIZL()) != null && (nextLiveData = c1656390t62LJJJJIZL.b) != null) {
            nextLiveData.observe(componentActivity, aObjectS162S0100000_24);
        }
        components.LIZLLL.LIZLLL(this);
        SocialActionsPanelVM socialActionsPanelVM = components.LIZJ;
        socialActionsPanelVM.getClass();
        getActionListener();
        socialActionsPanelVM.l = this;
        getChannelListener();
        socialActionsPanelVM.f12335m = this;
        getContactSelectListener();
        socialActionsPanelVM.n = this;
        socialActionsPanelVM.o = this;
        if (!Intrinsics.areEqual(components.LIZIZ.LIZIZ, "inside_flashback") && (aweme2 = components.LIZIZ.LIZ) != null && aweme2.isAd() && (aweme3 = components.LIZIZ.LIZ) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && ((awemeRawAdLIZIZ.getAdFeedbackPanelStyle() == 1 || awemeRawAdLIZIZ.getAdFeedbackPanelStyle() == 5) && AwemeRawAdExtensions.getHasAdFeedbackTags(awemeRawAdLIZIZ))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            components.LIZJ.Yk1(new InterfaceC1083380eBp() { // from class: X.0eC5
            }, -1);
        }
        if (!C21621719cq.LJIILL(components.LIZIZ.LIZ)) {
            components.LIZJ.Yk1(new InterfaceC1083380eBp() { // from class: X.0eC6
            }, -1);
        }
        if (Intrinsics.areEqual(components.LIZIZ.LIZIZ, "inside_flashback")) {
            ActionsManager actionsManager2 = this.mActionsManager;
            if (Intrinsics.areEqual(actionsManager2.c, "inside_flashback") && C21621719cq.LJIJI(actionsManager2.b) && actionsManager2.f != null) {
                UrlModel urlModelLJ = C10W6.LJ(C10W6.LIZJ());
                String string = actionsManager2.f.getString(R.string.__res_0x7f11811d);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                components.LIZJ.Yk1(new C1083430eBu(new C1083260eBd(urlModelLJ, string, 0, 12, 0), new C1387040m5b(actionsManager2)), -1);
            }
        }
        Pair<String, String> pairLJFF = C1390260mAn.LJFF(context, components.LIZIZ.LIZ);
        if (pairLJFF != null) {
            components.LIZJ.Yk1(new C1083450eBw(pairLJFF), -1);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        Aweme aweme4 = components.LIZIZ.LIZ;
        if (aweme4 != null && aweme4.isLive()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Aweme aweme5 = components.LIZIZ.LIZ;
        if (aweme5 != null) {
            iLJI = C1390260mAn.LJI(aweme5);
        } else {
            iLJI = 0;
        }
        if ((Intrinsics.areEqual(components.LIZIZ.LIZIZ, "inside_flashback") || (!z2 ? C1087900eJ7.LIZIZ(this.mActionsManager.b) : this.mActionsManager.LJJJJZI()) || (((aweme = this.mActionsManager.b) != null && aweme.isHotSpotRankCard()) || C1390260mAn.LJII(iLJI, 16))) && components.LIZIZ.LJI) {
            IImContactService.ILoadCallback iLoadCallback = new IImContactService.ILoadCallback() { // from class: X.0eCV
                @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                public final void onLoadError(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    booleanRef.element = false;
                    SocialActionsPanelController socialActionsPanelController = this.LIZ;
                    socialActionsPanelController.dialogCallback.setDialogHeight(socialActionsPanelController.getContactAreaHeight());
                }

                @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                public final void onLoadSuccess(List<IMContact> list) {
                    boolean z3;
                    Intrinsics.checkNotNullParameter(list, "list");
                    if (!Intrinsics.areEqual(this.LIZ.components.LIZIZ.LIZIZ, "inside_flashback")) {
                        SocialActionsPanelController socialActionsPanelController = this.LIZ;
                        socialActionsPanelController.insertShareToDailyCell(socialActionsPanelController.needShareToDailyCell());
                    }
                    SocialActionsPanelController socialActionsPanelController2 = this.LIZ;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (IMContact iMContact : list) {
                        IMShareAction iMShareAction = new IMShareAction(socialActionsPanelController2.mActionsManager, iMContact, true, null, null, 24);
                        if (C0MZA.LIZ() && Intrinsics.areEqual(socialActionsPanelController2.components.LIZIZ.LIZIZ, "inside_flashback")) {
                            iMShareAction.p = true;
                            iMShareAction.o = false;
                        }
                        arrayList.add(new C1083310eBi(iMContact, iMShareAction));
                    }
                    List items = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    SocialActionsPanelVM socialActionsPanelVM2 = this.LIZ.components.LIZJ;
                    socialActionsPanelVM2.getClass();
                    Intrinsics.checkNotNullParameter(items, "items");
                    ((ArrayList) socialActionsPanelVM2.f).addAll(items);
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (booleanRef2.element && list.size() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    booleanRef2.element = z3;
                    if (booleanRef.element) {
                        this.LIZ.components.LIZJ.Yk1(new C1083530eC4(this.LIZ.mActionsManager, "more"), -1);
                    }
                    this.LIZ.components.LIZLLL.LIZ();
                    this.LIZ.dialogCallback.fetchUserActiveStatus(list);
                    SocialActionsPanelController socialActionsPanelController3 = this.LIZ;
                    socialActionsPanelController3.dialogCallback.setDialogHeight(socialActionsPanelController3.getContactAreaHeight());
                }
            };
            IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
            ActionsManager actionsManager3 = this.mActionsManager;
            Long lLLFII = experimentService.LLFII(actionsManager3.b, actionsManager3.c);
            if (lLLFII != null) {
                listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(String.valueOf(lLLFII.longValue()));
            } else {
                listMutableListOf = null;
            }
            IExternalContactService contactService = IMProxy.get().getContactService();
            C1082710eAk c1082710eAk = new C1082710eAk();
            c1082710eAk.LJII = listMutableListOf;
            contactService.LJJJZ(c1082710eAk, iLoadCallback);
        } else {
            components.LIZLLL.LIZ();
            dialogCallback.setDialogHeight(getContactAreaHeight());
        }
        InterfaceC1083840eCZ interfaceC1083840eCZ = components.LJ;
        if (interfaceC1083840eCZ != null) {
            interfaceC1083840eCZ.setShareCallback(new SocialActionsPanelController$setupImEditPanel$1$1(this));
        }
    }
}

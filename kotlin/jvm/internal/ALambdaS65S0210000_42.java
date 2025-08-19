package kotlin.jvm.internal;

import X.AnonymousClass0553;
import X.C1072300dtx;
import X.C10W6;
import X.C1994307ko;
import X.C20685515qE;
import X.C20778616Cn;
import X.C20779816Cz;
import X.C20799516Ko;
import X.C562730LvQ;
import X.InterfaceC1245004nF;
import X.InterfaceC20723815wP;
import X.InterfaceC20742615zR;
import X.InterfaceC411010FxI;
import Y.AConsumerS129S0100000_42;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteShareDialog;
import com.ss.android.ugc.aweme.invite.model.FamiliarInviteShareConfig;
import com.ss.android.ugc.aweme.poi.detail.bottom.PoiTradeGoodsDouFeedPanel;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedPoiStruct;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateAwemeResponse;
import com.ss.android.ugc.aweme.poi.rate.viewmodel.PoiSpuRateListState;
import com.ss.android.ugc.aweme.poi.rate.viewmodel.PoiSpuRateListViewModel;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes38.dex */
public class ALambdaS65S0210000_42 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS65S0210000_42 aLambdaS65S0210000_42, Object obj) {
        PoiSpuRateListState setState = (PoiSpuRateListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        ArrayList arrayList = new ArrayList();
        PoiSpuRateListViewModel poiSpuRateListViewModel = (PoiSpuRateListViewModel) aLambdaS65S0210000_42.l1;
        PoiRateAwemeResponse poiRateAwemeResponse = (PoiRateAwemeResponse) aLambdaS65S0210000_42.l0;
        Intrinsics.checkNotNull(poiRateAwemeResponse);
        boolean z = true;
        List<C20778616Cn> listYk1 = poiSpuRateListViewModel.Yk1(poiRateAwemeResponse, !aLambdaS65S0210000_42.z2);
        if (aLambdaS65S0210000_42.z2) {
            arrayList.addAll(setState.getListState().getList());
            arrayList.addAll(listYk1);
        } else {
            arrayList.addAll(listYk1);
        }
        ListState<C20778616Cn, C20799516Ko> listState = setState.getListState();
        if (((PoiRateAwemeResponse) aLambdaS65S0210000_42.l0).getHasMore() != 1) {
            z = false;
        }
        return setState.copy(setState.poiId, setState.spuId, setState.rateAwemeType, setState.poiRateAwemeResponse, listState.copy(new C20799516Ko(z, ((PoiRateAwemeResponse) aLambdaS65S0210000_42.l0).getCursor(), ((PoiRateAwemeResponse) aLambdaS65S0210000_42.l0).LJJLIIIJLJLI()), arrayList, listState.refresh, listState.loadMore, listState.isEmpty));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS65S0210000_42 aLambdaS65S0210000_42, Object obj) {
        long j;
        int i;
        PoiSpuRateListState it = (PoiSpuRateListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS65S0210000_42.z2) {
            j = ((C20799516Ko) it.getListState().getPayload()).LIZ;
            i = ((C20799516Ko) it.getListState().getPayload()).LIZIZ;
        } else {
            j = 0;
            i = 1;
        }
        ((PoiSpuRateListViewModel) aLambdaS65S0210000_42.l1).c.LJJ(i, it.getRateAwemeType(), it.getPoiId(), j, it.getSpuId()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS39S0210000_9((InterfaceC411010FxI) aLambdaS65S0210000_42.l0, (PoiSpuRateListViewModel) aLambdaS65S0210000_42.l1, aLambdaS65S0210000_42.z2, 1), 84), new AConsumerS129S0100000_42((Function1) new ALambdaS893S0100000_9((InterfaceC411010FxI) aLambdaS65S0210000_42.l0, 274), 84));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS65S0210000_42 aLambdaS65S0210000_42, Object obj) {
        String nickname;
        Command command = (Command) obj;
        String str = "";
        if (aLambdaS65S0210000_42.z2) {
            nickname = ((FamiliarInviteShareConfig) aLambdaS65S0210000_42.l1).LIZIZ().getString("author_name", "");
        } else {
            nickname = C10W6.LIZJ().getNickname();
            if (nickname == null) {
                nickname = "";
            }
        }
        Context context = (Context) aLambdaS65S0210000_42.l0;
        FamiliarInviteShareConfig familiarInviteShareConfig = (FamiliarInviteShareConfig) aLambdaS65S0210000_42.l1;
        String tokenTemplate = command.getTokenTemplate();
        if (tokenTemplate != null) {
            str = tokenTemplate;
        }
        Intrinsics.checkNotNull(nickname);
        familiarInviteShareConfig.LJ = StringsKt__StringsJVMKt.replace$default(str, "{0}", nickname, false, 4, (Object) null);
        ArrayList arrayList = (ArrayList) familiarInviteShareConfig.LJII;
        arrayList.add(new InterfaceC1245004nF() { // from class: X.0kFg
            @Override // X.InterfaceC1245004nF
            public final String getPlatform() {
                return "weixin";
            }

            @Override // X.InterfaceC1245004nF
            public final void LIZ(Context context2) {
                ShareHelper.goShareChannelMainPage(ShareManager.inst().getShareItem("weixin"), context2);
            }

            @Override // X.InterfaceC1245004nF
            public final View getView(Context context2) throws Resources.NotFoundException {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
                Drawable drawable;
                Resources resources;
                TextView textView = new TextView(context2);
                textView.setText("粘贴给微信好友");
                textView.setTextSize(15.0f);
                if (context2 != null && (resources = context2.getResources()) != null) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.white);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = -1;
                }
                textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                textView.setGravity(17);
                if (context2 != null) {
                    drawable = context2.getDrawable(R.drawable.__res_0x7f081e37);
                } else {
                    drawable = null;
                }
                textView.setBackground(drawable);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.MarginLayoutParams(-1, (int) UIUtils.dip2Px(context2, 44.0f)));
                return textView;
            }
        });
        arrayList.add(new InterfaceC1245004nF() { // from class: X.0kFf
            @Override // X.InterfaceC1245004nF
            public final String getPlatform() {
                return "qq";
            }

            @Override // X.InterfaceC1245004nF
            public final void LIZ(Context context2) {
                ShareHelper.goShareChannelMainPage(ShareManager.inst().getShareItem("qq"), context2);
            }

            @Override // X.InterfaceC1245004nF
            public final View getView(Context context2) throws Resources.NotFoundException {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
                Drawable drawable;
                Resources resources;
                TextView textView = new TextView(context2);
                textView.setText("粘贴给QQ好友");
                textView.setTextSize(15.0f);
                if (context2 != null && (resources = context2.getResources()) != null) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.white);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = -1;
                }
                textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                textView.setGravity(17);
                if (context2 != null) {
                    drawable = context2.getDrawable(R.drawable.__res_0x7f081e36);
                } else {
                    drawable = null;
                }
                textView.setBackground(drawable);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.MarginLayoutParams(-1, (int) UIUtils.dip2Px(context2, 44.0f)));
                return textView;
            }
        });
        String str2 = familiarInviteShareConfig.LJ;
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        try {
            TMClipboardSuiteAbWrapper.setPrimaryClip((ClipboardManager) systemService, TokenCert.Companion.with("bpea-clipboard_familiar_share"), ClipData.newPlainText(str2, str2));
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inv.uti.fam34", "cop", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new FamiliarInviteShareDialog(context, familiarInviteShareConfig));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS65S0210000_42 aLambdaS65S0210000_42, Object obj) {
        boolean z;
        int iIntValue = ((Number) obj).intValue();
        if (aLambdaS65S0210000_42.z2) {
            CopyOnWriteArrayList<PoiRankFeedPoiStruct> copyOnWriteArrayList = ((C20779816Cz) aLambdaS65S0210000_42.l0).j;
            z = false;
            if (iIntValue < copyOnWriteArrayList.size()) {
                PoiRankFeedPoiStruct poiRankFeedPoiStruct = copyOnWriteArrayList.get(iIntValue);
                List<Aweme> awemeList = ((C20779816Cz) aLambdaS65S0210000_42.l0).i;
                Intrinsics.checkNotNullParameter(poiRankFeedPoiStruct, "poiRankFeedPoiStruct");
                Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                Iterator it = new ArrayList(awemeList).iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    int i2 = i + 1;
                    if (Intrinsics.areEqual(((Aweme) it.next()).getAid(), poiRankFeedPoiStruct.getSelectedItemId())) {
                        if (i >= 0) {
                            InterfaceC20742615zR interfaceC20742615zR = ((PoiTradeGoodsDouFeedPanel) aLambdaS65S0210000_42.l1).LIZ;
                            if (interfaceC20742615zR != null) {
                                interfaceC20742615zR.LJIIIZ(i);
                            }
                        }
                    } else {
                        i = i2;
                    }
                }
            }
            Context context = ((PoiTradeGoodsDouFeedPanel) aLambdaS65S0210000_42.l1).LIZLLL;
            if (context != null) {
                DmtToast.makeNeutralToast(context, R.string.__res_0x7f116349).show();
            }
            return Boolean.valueOf(z);
        }
        InterfaceC20742615zR interfaceC20742615zR2 = ((PoiTradeGoodsDouFeedPanel) aLambdaS65S0210000_42.l1).LIZ;
        if (interfaceC20742615zR2 != null) {
            interfaceC20742615zR2.LJIIIZ(iIntValue);
        }
        z = true;
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS65S0210000_42 aLambdaS65S0210000_42, Object obj) throws JSONException, Resources.NotFoundException {
        String str;
        String fromGroupId;
        AnonymousClass0553 it = (AnonymousClass0553) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC20723815wP interfaceC20723815wP = ((DownloadAction) aLambdaS65S0210000_42.l1).f12333m;
        if (interfaceC20723815wP != null) {
            interfaceC20723815wP.hideSheet();
        }
        String str2 = it.LIZ;
        if (Intrinsics.areEqual(str2, ((DownloadAction) aLambdaS65S0210000_42.l1).a.getResources().getString(R.string.__res_0x7f117752))) {
            DownloadAction downloadAction = (DownloadAction) aLambdaS65S0210000_42.l1;
            Aweme aweme = downloadAction.b;
            String str3 = downloadAction.c;
            String str4 = downloadAction.f;
            Activity activity = downloadAction.a;
            if (activity == null) {
                fromGroupId = null;
            } else {
                C1994307ko.b.getClass();
                fromGroupId = C562730LvQ.LIZ(activity).getFromGroupId();
            }
            C1072300dtx.LIZIZ(0, aweme, str3, str4, fromGroupId, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("content_type", "multi_photo")));
            DownloadAction downloadAction2 = (DownloadAction) aLambdaS65S0210000_42.l1;
            downloadAction2.LJIILL(downloadAction2.b, downloadAction2.a, (SharePackage) aLambdaS65S0210000_42.l0, aLambdaS65S0210000_42.z2);
            str = "current_photo";
        } else if (Intrinsics.areEqual(str2, ((DownloadAction) aLambdaS65S0210000_42.l1).a.getResources().getString(R.string.__res_0x7f117753))) {
            ((DownloadAction) aLambdaS65S0210000_42.l1).LJIILLIIL(aLambdaS65S0210000_42.z2);
            str = "save_as_video";
        } else {
            str = "";
        }
        DownloadAction downloadAction3 = (DownloadAction) aLambdaS65S0210000_42.l1;
        C20685515qE.LIZ(downloadAction3.b.getAwemeType(), downloadAction3.c, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0210000_42(DownloadAction downloadAction, SharePackage sharePackage, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = downloadAction;
        this.l0 = sharePackage;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0210000_42(PoiSpuRateListViewModel poiSpuRateListViewModel, PoiRateAwemeResponse poiRateAwemeResponse, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiSpuRateListViewModel;
        this.l0 = poiRateAwemeResponse;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0210000_42(boolean z, Object obj, PoiTradeGoodsDouFeedPanel poiTradeGoodsDouFeedPanel, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l0 = obj;
        this.l1 = poiTradeGoodsDouFeedPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0210000_42(boolean z, PoiSpuRateListViewModel poiSpuRateListViewModel, InterfaceC411010FxI interfaceC411010FxI, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = poiSpuRateListViewModel;
        this.l0 = interfaceC411010FxI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0210000_42(boolean z, FamiliarInviteShareConfig familiarInviteShareConfig, Context context, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = familiarInviteShareConfig;
        this.l0 = context;
    }
}

package kotlin.jvm.internal;

import X.AbstractC1040100d41;
import X.AbstractC1040350d4Q;
import X.AbstractC1069060doj;
import X.AbstractC20650215kX;
import X.C1038390d1G;
import X.C1043010d8i;
import X.C1043750d9u;
import X.C1045080dC3;
import X.C1046170dDo;
import X.C1047930dGe;
import X.C1059240dYt;
import X.C1064220dgv;
import X.C1064410dhE;
import X.C1068710doA;
import X.C1069070dok;
import X.C1078030e3C;
import X.C1078120e3L;
import X.C1086610eH2;
import X.C1088910eKk;
import X.C1088960eKp;
import X.C1090390eN8;
import X.C1099404Bp;
import X.C1669160tQd;
import X.C1835810xlQ;
import X.C508380Jpx;
import X.InterfaceC1039280d2h;
import X.InterfaceC1041550d6M;
import X.InterfaceC1041790d6k;
import X.InterfaceC1078140e3N;
import X.InterfaceC1083840eCZ;
import X.InterfaceC1094340eTV;
import X.InterfaceC1094480eTj;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.utils.ToastUtils;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.cmtmanager.CmtManagerDoubleCheckDialog;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive.BuryAction;
import com.ss.android.ugc.aweme.comment.model.CameraCommentContentType;
import com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.core.CommonListUserChatViewModel;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.share.group.GroupShareQrCodeParamsNew;
import com.ss.android.ugc.aweme.pinch.ui.PinchPIPView;
import com.ss.android.ugc.aweme.poi.ui.feed.PoiFlippedRestaurantBottomWidget;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment;
import com.ss.android.ugc.aweme.search.vision.video.VideoImageSearchBottomBtnPresenter;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.qrcode.QrAdapterChannelModel;
import com.ss.android.ugc.aweme.share.socialpanel.SocialActionsPanelController;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.File;
import java.io.Serializable;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class ALambdaS600S0200000_24 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS600S0200000_24(C1078030e3C c1078030e3C, Comment comment, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1078030e3C;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS600S0200000_24(C1088960eKp c1088960eKp, QrAdapterChannelModel qrAdapterChannelModel, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1088960eKp;
        this.l0 = qrAdapterChannelModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS600S0200000_24(CmtManagerDoubleCheckDialog cmtManagerDoubleCheckDialog, View view, int i) {
        super(2);
        this.$t = i;
        this.l1 = cmtManagerDoubleCheckDialog;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS600S0200000_24(BuryAction buryAction, Comment comment, int i) {
        super(2);
        this.$t = i;
        this.l1 = buryAction;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS600S0200000_24(CommentSharePanelHorSharePanelViewHolder commentSharePanelHorSharePanelViewHolder, C1069070dok c1069070dok, int i) {
        super(2);
        this.$t = i;
        this.l1 = commentSharePanelHorSharePanelViewHolder;
        this.l0 = c1069070dok;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS600S0200000_24(VideoImageSearchBottomBtnPresenter videoImageSearchBottomBtnPresenter, VideoItemParams videoItemParams, int i) {
        super(2);
        this.$t = i;
        this.l1 = videoImageSearchBottomBtnPresenter;
        this.l0 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS600S0200000_24(SocialActionsPanelController socialActionsPanelController, SocialActionsPanelController socialActionsPanelController2, List<IMContact> list) {
        super(2);
        this.$t = list;
        this.l1 = socialActionsPanelController;
        this.l0 = socialActionsPanelController2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS600S0200000_24(Aweme aweme, C1099404Bp c1099404Bp, int i) {
        super(2);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = c1099404Bp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS600S0200000_24(ShareQrcodeConfig shareQrcodeConfig, SharePackage sharePackage, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareQrcodeConfig;
        this.l1 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS600S0200000_24(Context context, Context context2, Function1<? super String, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l0 = context;
        this.l1 = context2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS600S0200000_24 aLambdaS600S0200000_24, Object obj, Object obj2) {
        C1046170dDo c1046170dDo;
        MutableLiveData<Integer> mutableLiveData;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        CmtModel model = ((CmtManagerDoubleCheckDialog) aLambdaS600S0200000_24.l1).getModel();
        if (model != null && (c1046170dDo = model.a) != null && (mutableLiveData = c1046170dDo.LJ) != null) {
            mutableLiveData.setValue(Integer.valueOf(((View) aLambdaS600S0200000_24.l0).getId()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS600S0200000_24 aLambdaS600S0200000_24, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C1078120e3L.LIZIZ("confirm");
        final C1078030e3C c1078030e3C = (C1078030e3C) aLambdaS600S0200000_24.l1;
        final Comment comment = (Comment) aLambdaS600S0200000_24.l0;
        c1078030e3C.LLLLZIL(comment, true, c1078030e3C.z, new InterfaceC1078140e3N() { // from class: X.0e3H
            @Override // X.InterfaceC1078140e3N
            public final void LIZ(Throwable th) {
                C819590Vyk.LJFF(c1078030e3C.B, th, R.string.__res_0x7f110af3);
            }

            @Override // X.InterfaceC1078140e3N
            public final void success(boolean z) {
                String awemeId;
                C1078030e3C c1078030e3C2 = c1078030e3C;
                if (c1078030e3C2.mItems == null || !z) {
                    FragmentActivity fragmentActivity = c1078030e3C2.B;
                    DuxToast.showText(fragmentActivity, fragmentActivity.getResources().getString(R.string.__res_0x7f110af3));
                }
                c1078030e3C.LLLLZLL(comment, true);
                Object[] objArr = new Object[2];
                Comment comment2 = comment;
                if (comment2 != null) {
                    awemeId = comment2.getAwemeId();
                } else {
                    awemeId = null;
                }
                objArr[0] = awemeId;
                objArr[1] = Boolean.TRUE;
                EventBusWrapper.post(new C1051100dLl(10, objArr));
            }
        });
        dialog.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS600S0200000_24 aLambdaS600S0200000_24, Object obj, Object obj2) {
        IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        final PoiFlippedRestaurantBottomWidget poiFlippedRestaurantBottomWidget = (PoiFlippedRestaurantBottomWidget) aLambdaS600S0200000_24.l1;
        final RecordConfig.Builder builder = (RecordConfig.Builder) aLambdaS600S0200000_24.l0;
        loadServiceByUser.asyncService("PoiFlippedRestaurant", new IExternalService.ServiceLoadCallback() { // from class: X.0dpy
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IRecordService iRecordServiceRecordService = service.uiService().recordService();
                Context context = poiFlippedRestaurantBottomWidget.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iRecordServiceRecordService.startRecord(context, builder.build());
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS600S0200000_24 aLambdaS600S0200000_24, Object obj, Object obj2) {
        C1043750d9u commentListVM = (C1043750d9u) obj;
        Fragment fragment = (Fragment) obj2;
        Intrinsics.checkNotNullParameter(commentListVM, "commentListVM");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        commentListVM.y.observe(fragment, new C508380Jpx(new ALambdaS497S0200000_24((C1043010d8i) aLambdaS600S0200000_24.l1, (InterfaceC1041790d6k) aLambdaS600S0200000_24.l0, 24)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS600S0200000_24 aLambdaS600S0200000_24, Object obj, Object obj2) {
        CheckMsgInfo checkMsgInfoLIZ;
        IMConversation iMConversation = (IMConversation) obj;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj2;
        boolean z = false;
        if (c1835810xlQ != null && c1835810xlQ.LIZLLL == 0) {
            z = true;
        }
        String conversationId = null;
        if (!z) {
            Context context = (Context) aLambdaS600S0200000_24.l0;
            if (c1835810xlQ != null && (checkMsgInfoLIZ = c1835810xlQ.LIZ()) != null) {
                conversationId = checkMsgInfoLIZ.getStatusMsg();
            }
            ToastUtils.showToast(context, conversationId);
        } else {
            Function1 function1 = (Function1) aLambdaS600S0200000_24.l1;
            if (iMConversation != null) {
                conversationId = iMConversation.getConversationId();
            }
            function1.invoke(conversationId);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS600S0200000_24(Fragment fragment, Fragment fragment2, Function1<? super CameraCommentInputStruct, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l0 = fragment;
        this.l1 = fragment2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS600S0200000_24 aLambdaS600S0200000_24, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        if (C1669160tQd.LIZ((Activity) aLambdaS600S0200000_24.l0)) {
            ((PinchPIPView) aLambdaS600S0200000_24.l1).b = true;
        } else {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = ((PinchPIPView) aLambdaS600S0200000_24.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, "跳转失败", null, null, 0, false, null, false, 252, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS600S0200000_24 aLambdaS600S0200000_24, Object obj, Object obj2) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        IFeedBottomBtnAbility iFeedBottomBtnAbility = ((VideoImageSearchBottomBtnPresenter) aLambdaS600S0200000_24.l1).q;
        BtnUnitType btnUnitType = BtnUnitType.CUSTOM;
        JSONObject jSONObject = new JSONObject();
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS600S0200000_24.l0;
        jSONObject.put("search_id", videoItemParams.LJJ().getSearchId());
        jSONObject.put("search_result_id", videoItemParams.LJJ().getSearchResultId());
        iFeedBottomBtnAbility.LIZJ(false, btnUnitType, MapsKt__MapsKt.hashMapOf(TuplesKt.to("btn_position", String.valueOf(iIntValue)), TuplesKt.to("action_type", "click"), TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS600S0200000_24 aLambdaS600S0200000_24, Object obj, Object obj2) {
        AbstractC1069060doj abstractC1069060doj;
        C1090390eN8 c1090390eN8LIZJ;
        Bitmap bitmap = (Bitmap) obj2;
        if (((Number) obj).intValue() == 0 && (abstractC1069060doj = ((C1088960eKp) aLambdaS600S0200000_24.l1).a0().l) != null && (c1090390eN8LIZJ = C1088910eKk.LIZJ(abstractC1069060doj)) != null) {
            c1090390eN8LIZJ.LIZIZ(((C1086610eH2) ((QrAdapterChannelModel) aLambdaS600S0200000_24.l0).LJIIJ()).a);
        }
        DecorateQrChannel decorateQrChannel = ((QrAdapterChannelModel) aLambdaS600S0200000_24.l0).j;
        Context context = ((C1088960eKp) aLambdaS600S0200000_24.l1).getQContext().context();
        ALambdaS497S0200000_24 aLambdaS497S0200000_24 = new ALambdaS497S0200000_24((C1088960eKp) aLambdaS600S0200000_24.l1, (QrAdapterChannelModel) aLambdaS600S0200000_24.l0, 153);
        decorateQrChannel.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        decorateQrChannel.LJ(null, bitmap, context, null, aLambdaS497S0200000_24);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS600S0200000_24 aLambdaS600S0200000_24, Object obj, Object obj2) {
        DmtEditText editArea;
        ((Boolean) obj).booleanValue();
        Intrinsics.checkNotNullParameter((List) obj2, "<unused var>");
        InterfaceC1083840eCZ interfaceC1083840eCZ = ((SocialActionsPanelController) aLambdaS600S0200000_24.l1).components.LJ;
        if (interfaceC1083840eCZ != null) {
            editArea = interfaceC1083840eCZ.getEditArea();
        } else {
            editArea = null;
        }
        KeyboardUtils.dismissKeyboard(editArea);
        SocialActionsPanelController socialActionsPanelController = (SocialActionsPanelController) aLambdaS600S0200000_24.l1;
        socialActionsPanelController.onShareSuccessWithUser(socialActionsPanelController.components.LIZIZ.LJIIL, (List) aLambdaS600S0200000_24.l0);
        SocialActionsPanelController socialActionsPanelController2 = (SocialActionsPanelController) aLambdaS600S0200000_24.l1;
        socialActionsPanelController2.doReport(socialActionsPanelController2.components.LIZIZ.LJIIL, (List) aLambdaS600S0200000_24.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS600S0200000_24 aLambdaS600S0200000_24, Object obj, Object obj2) {
        Fragment fragment;
        Context contextLJIIIZ;
        InterfaceC1041550d6M interfaceC1041550d6M;
        AbstractC1040100d41 abstractC1040100d41;
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        InterfaceC1039280d2h interfaceC1039280d2h;
        Object holder = (RecyclerView.ViewHolder) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(holder, "holder");
        BuryAction buryAction = (BuryAction) aLambdaS600S0200000_24.l1;
        AbstractC1040350d4Q<?> abstractC1040350d4Q = buryAction.LIZ;
        if (abstractC1040350d4Q != null && (vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(abstractC1040350d4Q)) != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) != null) {
            fragment = interfaceC1039280d2h.getFragment();
        } else {
            fragment = null;
        }
        AbstractC1040350d4Q<?> abstractC1040350d4Q2 = buryAction.LIZ;
        if (abstractC1040350d4Q2 != null) {
            contextLJIIIZ = abstractC1040350d4Q2.LJIIIZ();
        } else {
            contextLJIIIZ = null;
        }
        if (!(contextLJIIIZ instanceof FragmentActivity)) {
            contextLJIIIZ = null;
        }
        VideoCommentPageParam videoCommentPageParam = buryAction.LIZLLL;
        if (videoCommentPageParam != null && !videoCommentPageParam.isLandscape() && !C1059240dYt.LIZ() && !C1068710doA.LIZIZ() && !C1045080dC3.LIZ(contextLJIIIZ) && !(fragment instanceof ReplyTreeListFragment) && (holder instanceof AbstractC1040100d41) && (abstractC1040100d41 = (AbstractC1040100d41) holder) != null) {
            abstractC1040100d41.i2();
        }
        if (!((Comment) aLambdaS600S0200000_24.l0).getUserBuried() && (holder instanceof InterfaceC1041550d6M) && (interfaceC1041550d6M = (InterfaceC1041550d6M) holder) != null) {
            interfaceC1041550d6M.D0(((BuryAction) aLambdaS600S0200000_24.l1).LJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS600S0200000_24 aLambdaS600S0200000_24, Object obj, Object obj2) {
        Aweme awemeLIZIZ;
        SharePackage sharePackageLIZIZ;
        Bundle extras;
        SharePackage sharePackageLIZIZ2;
        MutableLiveData<IMContact> mutableLiveData;
        IMContact contact = (IMContact) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(contact, "contact");
        CommonListUserChatViewModel commonListUserChatViewModel = ((CommentSharePanelHorSharePanelViewHolder) aLambdaS600S0200000_24.l1).LIZJ;
        if (commonListUserChatViewModel != null && (mutableLiveData = commonListUserChatViewModel.c) != null) {
            mutableLiveData.postValue(contact);
        }
        IExternalContactService contactService = IMProxy.get().getContactService();
        AbstractC1069060doj abstractC1069060doj = ((C1069070dok) aLambdaS600S0200000_24.l0).l;
        String string = null;
        if (abstractC1069060doj != null && (sharePackageLIZIZ2 = abstractC1069060doj.LIZIZ()) != null) {
            awemeLIZIZ = C1064410dhE.LIZIZ(sharePackageLIZIZ2);
        } else {
            awemeLIZIZ = null;
        }
        AbstractC1069060doj abstractC1069060doj2 = ((C1069070dok) aLambdaS600S0200000_24.l0).l;
        if (abstractC1069060doj2 != null && (sharePackageLIZIZ = abstractC1069060doj2.LIZIZ()) != null && (extras = sharePackageLIZIZ.getExtras()) != null) {
            string = extras.getString("enter_from");
        }
        contactService.LJFF(iIntValue, contact, awemeLIZIZ, false, string, "click_share_comment", "confirm_delete");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS600S0200000_24 aLambdaS600S0200000_24, Object obj, Object obj2) {
        InterfaceC1094480eTj interfaceC1094480eTj;
        ((Number) obj).intValue();
        ((Number) obj2).longValue();
        GroupShareQrCodeParamsNew groupShareQrCodeParamsNew = GroupShareQrCodeParamsNew.INSTANCE;
        ShareQrcodeConfig shareQrcodeConfig = (ShareQrcodeConfig) aLambdaS600S0200000_24.l0;
        ViewGroup viewGroupLIZ = shareQrcodeConfig.getDymModel().LIZ();
        TextView textView = null;
        if (viewGroupLIZ != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id._1_p_res_0x7f0ab784);
        }
        groupShareQrCodeParamsNew.getClass();
        GroupShareQrCodeParamsNew.LJJIIZ(shareQrcodeConfig, textView);
        ((ShareQrcodeConfig) aLambdaS600S0200000_24.l0).getDymModel().LJ.putBoolean(GroupShareQrCodeParamsNew.KEY_IS_REGENERATING, true);
        InterfaceC1094340eTV dialog = ((ShareQrcodeConfig) aLambdaS600S0200000_24.l0).getDymModel().getDialog();
        if ((dialog instanceof InterfaceC1094480eTj) && (interfaceC1094480eTj = (InterfaceC1094480eTj) dialog) != null) {
            interfaceC1094480eTj.updateImageFilePath("");
        }
        final ShareQrcodeConfig shareQrcodeConfig2 = (ShareQrcodeConfig) aLambdaS600S0200000_24.l0;
        final SharePackage sharePackage = (SharePackage) aLambdaS600S0200000_24.l1;
        ShareQrCodeManager.LIZIZ(shareQrcodeConfig2, new AbstractC20650215kX() { // from class: X.0eTi
            @Override // X.AbstractC20650215kX
            public final void LIZ(int i, boolean z) {
                GroupShareQrCodeParamsNew.INSTANCE.LJIJJLI(shareQrcodeConfig2, i, z, sharePackage);
            }

            @Override // X.AbstractC20650215kX
            public final void LIZIZ(int i, boolean z) {
                GroupShareQrCodeParamsNew.INSTANCE.LJIL(shareQrcodeConfig2, i, z, sharePackage);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS600S0200000_24 aLambdaS600S0200000_24, Object obj, Object obj2) throws BPEAException {
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS600S0200000_24.l0;
        try {
            String strLIZIZ = C1064220dgv.LIZIZ(fragmentActivity, (Comment) aLambdaS600S0200000_24.l1);
            try {
                ClipboardManager clipboardManager = (ClipboardManager) fragmentActivity.getSystemService("clipboard");
                if (clipboardManager != null) {
                    TMClipboardSuiteAbWrapper.setPrimaryClip(clipboardManager, TokenCert.Companion.with("bpea-clipboard_for_comment_copy"), ClipData.newPlainText("copy_label", strLIZIZ));
                    DuxToast.showToast(fragmentActivity, R.string.__res_0x7f112da9, 0);
                }
                Bundle bundleLIZ = C1064220dgv.LIZ();
                bundleLIZ.putBoolean("support_read_clipboard", false);
                bundleLIZ.putString("backflow_check_clipmassage", strLIZIZ);
                bundleLIZ.putString("enter_from", UGCMonitor.EVENT_COMMENT);
                ShareProxyService.shareService().runBackFlow(bundleLIZ, null);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.wat6.com4.sto16", "copact", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                throw e;
            }
        } catch (SecurityException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.int1.wat6.com4.sto16", "copact", "java/lang/SecurityException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS600S0200000_24(Activity activity, PinchPIPView pinchPIPView, int i) {
        super(2);
        this.$t = i;
        this.l0 = activity;
        this.l1 = pinchPIPView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS600S0200000_24 aLambdaS600S0200000_24, Object obj, Object obj2) {
        String groupId;
        Integer numValueOf;
        Integer numValueOf2;
        String strAl1;
        Integer numValueOf3;
        String strEl1;
        String str;
        C1046170dDo c1046170dDo;
        MutableLiveData<Integer> mutableLiveData;
        VideoCommentPageParam videoCommentPageParam;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        CmtModel model = ((CmtManagerDoubleCheckDialog) aLambdaS600S0200000_24.l1).getModel();
        User curUser = AccountProxyService.userService().getCurUser();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str2 = null;
        if (model != null && (videoCommentPageParam = model.h) != null) {
            groupId = videoCommentPageParam.getGroupId();
        } else {
            groupId = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", groupId);
        if (curUser != null) {
            numValueOf = Integer.valueOf(curUser.getFollowerCount());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("fans_num", numValueOf);
        if (model != null) {
            numValueOf2 = Integer.valueOf(model.n.size());
        } else {
            numValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("multi_comment_cnt", numValueOf2);
        if (model != null) {
            strAl1 = model.al1();
        } else {
            strAl1 = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("multi_comment_id", strAl1);
        if (model != null) {
            numValueOf3 = Integer.valueOf(model.dl1());
        } else {
            numValueOf3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("multi_block_user_cnt", numValueOf3);
        if (model != null) {
            strEl1 = model.el1();
        } else {
            strEl1 = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("multi_block_user_id", strEl1);
        eventMapBuilderNewBuilder.appendParamIfNotNull("filter_choice", C1047930dGe.LIZ(model));
        if (model != null) {
            str = model.f8937m;
        } else {
            str = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str)) {
            if (model != null) {
                str2 = model.f8937m;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("search_query", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_cmt_block_confirm", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CmtManagerStatistics", "com.ss.android.ugc.aweme.comment.statistics.CmtManagerStatistics", "sendCmtManagerMultiBlockConfirm", "(Lcom/ss/android/ugc/aweme/cmtmanager/qmodel/CmtModel;)V", ProfileManager.VERSION);
        CmtModel model2 = ((CmtManagerDoubleCheckDialog) aLambdaS600S0200000_24.l1).getModel();
        if (model2 != null && (c1046170dDo = model2.a) != null && (mutableLiveData = c1046170dDo.LJFF) != null) {
            mutableLiveData.setValue(Integer.valueOf(((View) aLambdaS600S0200000_24.l0).getId()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS600S0200000_24(FragmentActivity fragmentActivity, Comment comment, int i) {
        super(2);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = comment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS600S0200000_24 aLambdaS600S0200000_24, Object param1, Object param2) {
        Activity activity;
        Intent intent;
        String str;
        String awemeId;
        Integer numValueOf;
        Integer numValueOf2;
        CameraCommentContentType cameraCommentContentType;
        Intrinsics.checkNotNullParameter(param1, "param1");
        Intrinsics.checkNotNullParameter(param2, "param2");
        Uri uriFromFile = null;
        if ((param1 instanceof Activity) && (activity = (Activity) param1) != null && (param2 instanceof Intent) && (intent = (Intent) param2) != null) {
            Serializable serializableExtra = intent.getSerializableExtra("args");
            IExternalService.Companion companion = IExternalService.Companion;
            String videoCoverPath = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService().getVideoCoverPath(serializableExtra);
            CommentVideoModel commentVideoModel = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService().getCommentVideoModel(serializableExtra);
            boolean zIsCanvasPhoto = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService().isCanvasPhoto(serializableExtra);
            if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService().isCanvasPhoto(serializableExtra)) {
                str = UGCMonitor.TYPE_PHOTO;
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
            String strStickerIds = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService().stickerIds(serializableExtra);
            String strMusicId = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService().musicId(serializableExtra);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("shoot_way", "video_reply");
            eventMapBuilderNewBuilder.appendParam("creation_id", intent.getStringExtra("creation_id"));
            eventMapBuilderNewBuilder.appendParam("shoot_way", intent.getStringExtra("shoot_way"));
            eventMapBuilderNewBuilder.appendParam("music_id", intent.getStringExtra("music_id"));
            eventMapBuilderNewBuilder.appendParam("content_type", str);
            eventMapBuilderNewBuilder.appendParam("prop_list", strStickerIds);
            eventMapBuilderNewBuilder.appendParam("music_id", strMusicId);
            if (commentVideoModel != null) {
                awemeId = commentVideoModel.getAwemeId();
            } else {
                awemeId = null;
            }
            eventMapBuilderNewBuilder.appendParam("from_group_id", awemeId);
            if (commentVideoModel != null) {
                numValueOf = Integer.valueOf(commentVideoModel.getCommentSelf());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("is_author", numValueOf);
            if (commentVideoModel != null) {
                numValueOf2 = Integer.valueOf(commentVideoModel.getCommentRelationTag());
            } else {
                numValueOf2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerExtKt", "com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerExtKt", "mobEditFinish", "(Lcom/ss/android/ugc/aweme/comment/model/CommentVideoModel;Ljava/lang/Object;Landroid/content/Intent;)V", ProfileManager.VERSION);
            if (((Fragment) aLambdaS600S0200000_24.l0) != null) {
                activity.setResult(8194);
                activity.finish();
                activity.overridePendingTransition(0, R.anim.bottom_out);
                CameraCommentInputStruct cameraCommentInputStruct = new CameraCommentInputStruct(0);
                if (videoCoverPath != null) {
                    uriFromFile = Uri.fromFile(new File(videoCoverPath));
                }
                cameraCommentInputStruct.LJ(uriFromFile);
                cameraCommentInputStruct.LJFF(intent);
                if (zIsCanvasPhoto) {
                    cameraCommentContentType = CameraCommentContentType.TYPE_SINGLE_IMAGE;
                } else {
                    cameraCommentContentType = CameraCommentContentType.TYPE_SINGLE_VIDEO;
                }
                cameraCommentInputStruct.LJII(cameraCommentContentType);
                cameraCommentInputStruct.LJI(commentVideoModel);
                ((Function1) aLambdaS600S0200000_24.l1).invoke(cameraCommentInputStruct);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS600S0200000_24(C1043010d8i c1043010d8i, InterfaceC1041790d6k interfaceC1041790d6k, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1043010d8i;
        this.l0 = interfaceC1041790d6k;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS600S0200000_24 r36, java.lang.Object r37, java.lang.Object r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS600S0200000_24.invoke$5(kotlin.jvm.internal.ALambdaS600S0200000_24, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS600S0200000_24(PoiFlippedRestaurantBottomWidget poiFlippedRestaurantBottomWidget, RecordConfig.Builder builder, int i) {
        super(2);
        this.$t = i;
        this.l1 = poiFlippedRestaurantBottomWidget;
        this.l0 = builder;
    }
}

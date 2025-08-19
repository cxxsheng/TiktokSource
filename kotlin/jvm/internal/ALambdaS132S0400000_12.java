package kotlin.jvm.internal;

import X.AbstractC1860600yPP;
import X.AbstractC1861480yQp;
import X.C0JYF;
import X.C0KSG;
import X.C0LGG;
import X.C1725930uuC;
import X.C1831510xeU;
import X.C1859830yOA;
import X.C1865580yXR;
import X.C19761912Dm;
import X.C2239091Cdc;
import X.C503370Jhs;
import X.C503690JiO;
import X.C524010Ka4;
import X.C527610Kfs;
import X.C528800Khn;
import X.C538160Kwt;
import X.C538250Kx2;
import X.C538320Kx9;
import X.C947440aeZ;
import X.InterfaceC21456618rJ;
import X.InterfaceC2239111Cde;
import X.InterfaceC516350K6s;
import X.InterfaceC524000Ka3;
import X.InterfaceC527650Kfw;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bd.im.model.IReaderViewProxy;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.xbridge.utils.features.XTakeVideoFeature;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.utils.recycle.IMDiskRestorePageResp;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.view.ImBottomSheetDeleteDialog;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchApi;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.conversation.WorkBenchConversationFragment;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.service.file.BdpDocumentServiceImpl;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import com.ss.android.ugc.aweme.openplatform.share.share.SharePipeline;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentImgKevaHelper;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService;
import com.ss.android.ugc.aweme.services.external.poi.content.XBridgeBeanPoiGetPresetData;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS113S0400000_36;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS132S0400000_12 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS132S0400000_12(C503370Jhs c503370Jhs, C503370Jhs c503370Jhs2, IMDiskRestorePageResp iMDiskRestorePageResp, Function0<Boolean> function0, Function2<? super List<C503690JiO>, ? super Boolean, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l3 = c503370Jhs;
        this.l1 = c503370Jhs2;
        this.l0 = iMDiskRestorePageResp;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0400000_12(Activity activity, C538250Kx2 c538250Kx2, TimonMedia.ExtraInfo extraInfo, C538320Kx9 c538320Kx9, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l3 = c538250Kx2;
        this.l1 = extraInfo;
        this.l2 = c538320Kx9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0400000_12(Activity activity, XTakeVideoFeature xTakeVideoFeature, Function0 function0, Activity activity2, int i) {
        super(0);
        this.$t = i;
        this.l2 = activity;
        this.l3 = xTakeVideoFeature;
        this.l1 = function0;
        this.l0 = activity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0400000_12(WorkBenchConversationFragment workBenchConversationFragment, C1865580yXR c1865580yXR, Integer num, C1865580yXR c1865580yXR2, int i) {
        super(0);
        this.$t = i;
        this.l3 = workBenchConversationFragment;
        this.l1 = c1865580yXR;
        this.l2 = num;
        this.l0 = c1865580yXR2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0400000_12(SessionInteract sessionInteract, SessionListLogic sessionListLogic, TraceLog traceLog, AbstractC1860600yPP abstractC1860600yPP, int i) {
        super(0);
        this.$t = i;
        this.l1 = sessionInteract;
        this.l3 = sessionListLogic;
        this.l2 = traceLog;
        this.l0 = abstractC1860600yPP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS132S0400000_12(EcAssetDownloadComponent ecAssetDownloadComponent, EcAssetDownloadComponent ecAssetDownloadComponent2, List<C528800Khn> list, C527610Kfs c527610Kfs, InterfaceC527650Kfw interfaceC527650Kfw) {
        super(0);
        this.$t = interfaceC527650Kfw;
        this.l3 = ecAssetDownloadComponent;
        this.l1 = ecAssetDownloadComponent2;
        this.l0 = list;
        this.l2 = c527610Kfs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS132S0400000_12(Function0 function0, Function0<Boolean> function02, Ref.ObjectRef<Object> objectRef, Ref.BooleanRef booleanRef, Ref.ObjectRef<Function0<Unit>> objectRef2) {
        super(0);
        this.$t = objectRef2;
        this.l1 = function0;
        this.l3 = function02;
        this.l2 = objectRef;
        this.l0 = booleanRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        ((EcAssetDownloadComponent) aLambdaS132S0400000_12.l3).i = true;
        ((EcAssetDownloadComponent) aLambdaS132S0400000_12.l3).t0((List) aLambdaS132S0400000_12.l1, (C527610Kfs) aLambdaS132S0400000_12.l0, (InterfaceC527650Kfw) aLambdaS132S0400000_12.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        C538160Kwt.LIZ((Activity) aLambdaS132S0400000_12.l0, (C538250Kx2) aLambdaS132S0400000_12.l3, (TimonMedia.ExtraInfo) aLambdaS132S0400000_12.l1, (C538320Kx9) aLambdaS132S0400000_12.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        C538160Kwt.LIZ((Activity) aLambdaS132S0400000_12.l0, (C538250Kx2) aLambdaS132S0400000_12.l3, (TimonMedia.ExtraInfo) aLambdaS132S0400000_12.l1, (C538320Kx9) aLambdaS132S0400000_12.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        ((Function2) aLambdaS132S0400000_12.l0).invoke(((InterfaceC2239111Cde) aLambdaS132S0400000_12.l3).LIZ((JSONObject) aLambdaS132S0400000_12.l2), Boolean.FALSE);
        ((C2239091Cdc) aLambdaS132S0400000_12.l1).LIZ("timeout", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(final ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        C0KSG.LIZ.getClass();
        if (C0KSG.LIZ((Activity) aLambdaS132S0400000_12.l2, "android.permission.CAMERA")) {
            ((Function0) aLambdaS132S0400000_12.l1).invoke();
        } else {
            C0KSG.LIZJ((Activity) aLambdaS132S0400000_12.l0, new C0JYF() { // from class: X.0KbT
                @Override // X.C0JYF
                public final void onAllGranted() {
                    ((Function0) this.LIZ.l1).invoke();
                }

                @Override // X.C0JYF
                public final void LIZ(String[] strArr) {
                    ((XTakeVideoFeature) this.LIZ.l3).LIZIZ.onFailed(0, "Permission CAMERA rejected");
                }
            }, "android.permission.CAMERA");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        final IReaderViewProxy iReaderViewProxyCreateReaderView = ((BdpDocumentServiceImpl) aLambdaS132S0400000_12.l3).a.createReaderView((Context) aLambdaS132S0400000_12.l0);
        if (iReaderViewProxyCreateReaderView != null) {
            ((Function1) aLambdaS132S0400000_12.l2).invoke(new BdpDocumentService.IReaderViewWrapper() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.file.BdpDocumentServiceImpl$createReaderView$1$a
                @Override // com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService.IReaderViewWrapper
                public final View getReaderView() {
                    return iReaderViewProxyCreateReaderView.getRealView();
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService.IReaderViewWrapper
                public final void release() {
                    iReaderViewProxyCreateReaderView.release();
                }

                public static final class a implements IReaderViewProxy.Listener {
                    public final /* synthetic */ BdpDocumentService.ReaderListener LIZ;

                    public a(BdpDocumentService.ReaderListener readerListener) {
                        this.LIZ = readerListener;
                    }

                    @Override // com.bd.im.model.IReaderViewProxy.Listener
                    public final void onError(int i, Bundle bundle) {
                        this.LIZ.onError(i, bundle);
                    }

                    @Override // com.bd.im.model.IReaderViewProxy.Listener
                    public final void onInfo(int i, Bundle bundle) {
                        this.LIZ.onInfo(i, bundle);
                    }

                    @Override // com.bd.im.model.IReaderViewProxy.Listener
                    public final void onReport(String str, JSONObject jSONObject) {
                        this.LIZ.onReport(str, jSONObject);
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService.IReaderViewWrapper
                public final void openBook(String filePath) {
                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                    IReaderViewProxy.DefaultImpls.openBook$default(iReaderViewProxyCreateReaderView, filePath, null, null, 6, null);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService.IReaderViewWrapper
                public final void setHeaderView(View headerView) {
                    Intrinsics.checkNotNullParameter(headerView, "headerView");
                    iReaderViewProxyCreateReaderView.setHeaderTabView((RecyclerView) headerView);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService.IReaderViewWrapper
                public final void setListener(BdpDocumentService.ReaderListener readerListener) {
                    Intrinsics.checkNotNullParameter(readerListener, "readerListener");
                    iReaderViewProxyCreateReaderView.setListener(new a(readerListener));
                }
            });
        } else {
            BdpLogger.i("BdpDocumentServiceImpl", "createReaderView fail");
            ((Function1) aLambdaS132S0400000_12.l1).invoke("createReaderView fail");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        OpenShareResult openShareResult = (OpenShareResult) aLambdaS132S0400000_12.l2;
        openShareResult.LJFF = Boolean.FALSE;
        ((SharePipeline) aLambdaS132S0400000_12.l3).LJII((Activity) aLambdaS132S0400000_12.l0, openShareResult);
        Activity activity = (Activity) aLambdaS132S0400000_12.l0;
        String strLIZLLL = ((C0LGG) aLambdaS132S0400000_12.l1).LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        SmartRouter.buildRoute(activity, strLIZLLL).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS132S0400000_12.l3;
        int i = intRef.element + 1;
        intRef.element = i;
        if (i == ((List) aLambdaS132S0400000_12.l0).size()) {
            Function1 function1 = (Function1) aLambdaS132S0400000_12.l2;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(((List) aLambdaS132S0400000_12.l0).size()));
            }
            AVPublishInfo aVPublishInfo = (AVPublishInfo) aLambdaS132S0400000_12.l1;
            if (aVPublishInfo != null) {
                PoiCommentImgKevaHelper.LIZ(aVPublishInfo);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS132S0400000_12.l3;
        int i = intRef.element + 1;
        intRef.element = i;
        if (i == ((List) aLambdaS132S0400000_12.l0).size()) {
            ((Function1) aLambdaS132S0400000_12.l2).invoke(Integer.valueOf(((List) aLambdaS132S0400000_12.l0).size()));
            AVPublishInfo aVPublishInfo = (AVPublishInfo) aLambdaS132S0400000_12.l1;
            if (aVPublishInfo != null) {
                PoiCommentImgKevaHelper.LIZ(aVPublishInfo);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        ((SessionListLogic) aLambdaS132S0400000_12.l3).trySetEnableUpdateFoldBoundary();
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "SessionListLogic_onUpdateExternalInteract", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(((TraceLog) aLambdaS132S0400000_12.l2).LIZ)), TuplesKt.to("target", ((AbstractC1861480yQp) aLambdaS132S0400000_12.l0).LJIIJ().getTitle()), TuplesKt.to("size", Integer.valueOf(((List) aLambdaS132S0400000_12.l1).size()))));
        MessageListPerfMonitor.LIZ.LJIIJJI("updateExternal");
        SessionListLogic.onRefreshUI$default((SessionListLogic) aLambdaS132S0400000_12.l3, (List) aLambdaS132S0400000_12.l1, null, false, false, null, (TraceLog) aLambdaS132S0400000_12.l2, "onUpExtern", 22, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        FragmentActivity activity = ((WorkBenchConversationFragment) aLambdaS132S0400000_12.l3).getActivity();
        if (activity != null) {
            final WorkBenchConversationFragment workBenchConversationFragment = (WorkBenchConversationFragment) aLambdaS132S0400000_12.l3;
            final C1865580yXR c1865580yXR = (C1865580yXR) aLambdaS132S0400000_12.l1;
            final Integer num = (Integer) aLambdaS132S0400000_12.l2;
            final C1865580yXR c1865580yXR2 = (C1865580yXR) aLambdaS132S0400000_12.l0;
            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.workbench.detail.conversation.WorkBenchConversationFragment$initViews$1$clickDelConv$1$1$1$clickListener$1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    if (i == -1) {
                        final WorkBenchConversationViewModel workBenchConversationViewModelIV = workBenchConversationFragment.IV();
                        final C1865580yXR conversation = c1865580yXR;
                        final ALambdaS113S0400000_36 aLambdaS113S0400000_36 = new ALambdaS113S0400000_36(conversation, workBenchConversationFragment, num, c1865580yXR2, 5);
                        workBenchConversationViewModelIV.getClass();
                        Intrinsics.checkNotNullParameter(conversation, "conversation");
                        if (!TextUtils.isEmpty(conversation.a)) {
                            WorkBenchApi.LIZ.getClass();
                            WorkBenchApi workBenchApiLIZ = WorkBenchApi.Companion.LIZ();
                            int i2 = conversation.i;
                            String str = conversation.a;
                            if (str == null) {
                                str = "";
                            }
                            C1831510xeU.LIZJ(workBenchApiLIZ.deleteWorkBenchConv(2, i2, str), new ApiObserver<BaseResponse>(workBenchConversationViewModelIV.e) { // from class: X.0yVq
                                @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                                public final void LIZJ(BaseResponse baseResponse) {
                                    BaseResponse baseResponse2 = baseResponse;
                                    if (baseResponse2 != null && baseResponse2.error_code == 0 && baseResponse2.status_code == 0) {
                                        List<C1865580yXR> value = workBenchConversationViewModelIV.Yk1().getValue();
                                        if (value != null) {
                                            value.remove(conversation);
                                        }
                                        aLambdaS113S0400000_36.invoke(Boolean.TRUE);
                                        return;
                                    }
                                    aLambdaS113S0400000_36.invoke(Boolean.FALSE);
                                }
                            }, null);
                        }
                    }
                    if (dialogInterface != null) {
                        dialogInterface.dismiss();
                    }
                }
            };
            ImBottomSheetDeleteDialog imBottomSheetDeleteDialog = new ImBottomSheetDeleteDialog(activity);
            String string = imBottomSheetDeleteDialog.getContext().getString(R.string.__res_0x7f113d65);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            imBottomSheetDeleteDialog.setTitleText(string);
            String string2 = imBottomSheetDeleteDialog.getContext().getString(R.string.__res_0x7f113d63);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            imBottomSheetDeleteDialog.setConfirmText(string2);
            imBottomSheetDeleteDialog.setClickListener(onClickListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(imBottomSheetDeleteDialog);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, X.1GHp] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        if (((Boolean) ((Function0) aLambdaS132S0400000_12.l1).invoke()).booleanValue()) {
            T t2 = ((Ref.ObjectRef) aLambdaS132S0400000_12.l3).element;
            if (t2 != 0) {
                C947440aeZ.LIZ(t2);
                ((Ref.ObjectRef) aLambdaS132S0400000_12.l3).element = null;
            }
            Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS132S0400000_12.l2;
            if (!booleanRef.element) {
                Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS132S0400000_12.l3;
                objectRef.element = C947440aeZ.LIZIZ(LivePhotoEditExperiments.DEFAULT, new ALambdaS286S0300000_12(booleanRef, (Ref.BooleanRef) aLambdaS132S0400000_12.l0, (Ref.ObjectRef<Function0<Unit>>) objectRef, (Ref.ObjectRef<Object>) 3));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "LabelTabSessionListLogic_onQuerySessionData", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(((TraceLog) aLambdaS132S0400000_12.l2).LIZ)), TuplesKt.to("dataListSize", Integer.valueOf(((Map) aLambdaS132S0400000_12.l0).size())), TuplesKt.to("sessionInteractsSize", Integer.valueOf(((LabelTabSessionListLogic) aLambdaS132S0400000_12.l3).getSessionInteracts().size())), TuplesKt.to("readOnlyListSize", Integer.valueOf(((List) aLambdaS132S0400000_12.l1).size()))));
        LabelTabSessionListLogic.onRefreshUI$default((LabelTabSessionListLogic) aLambdaS132S0400000_12.l3, (List) aLambdaS132S0400000_12.l1, false, false, (TraceLog) aLambdaS132S0400000_12.l2, 6, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS132S0400000_12 aLambdaS132S0400000_12) throws NumberFormatException {
        Activity ownerActivity;
        String adFrom;
        String rit;
        String creatorID;
        ((C524010Ka4) aLambdaS132S0400000_12.l3).h = System.currentTimeMillis();
        C524010Ka4 c524010Ka4 = (C524010Ka4) aLambdaS132S0400000_12.l3;
        c524010Ka4.f = (IBDXBridgeContext) aLambdaS132S0400000_12.l0;
        c524010Ka4.e = (InterfaceC524000Ka3) aLambdaS132S0400000_12.l2;
        c524010Ka4.g = (CompletionBlock) aLambdaS132S0400000_12.l1;
        Gson gson = new Gson();
        ((C524010Ka4) aLambdaS132S0400000_12.l3).d = (C19761912Dm) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, ((InterfaceC524000Ka3) aLambdaS132S0400000_12.l2).getPopupReward()), C19761912Dm.class);
        final C524010Ka4 c524010Ka42 = (C524010Ka4) aLambdaS132S0400000_12.l3;
        IBDXBridgeContext iBDXBridgeContext = c524010Ka42.f;
        Activity ownerActivity2 = null;
        if (iBDXBridgeContext != null) {
            ownerActivity = iBDXBridgeContext.getOwnerActivity();
        } else {
            ownerActivity = null;
        }
        int i = 0;
        if (ownerActivity == null) {
            c524010Ka42.LIZIZ(0, "no context");
        } else {
            IRewardedAdSdkService iRewardedAdSdkServiceLIZ = RewardedAdSdkService.LIZ();
            IBDXBridgeContext iBDXBridgeContext2 = c524010Ka42.f;
            if (iBDXBridgeContext2 != null) {
                ownerActivity2 = iBDXBridgeContext2.getOwnerActivity();
            }
            Intrinsics.checkNotNull(ownerActivity2);
            InterfaceC524000Ka3 interfaceC524000Ka3 = c524010Ka42.e;
            String str = "";
            if (interfaceC524000Ka3 == null || (adFrom = interfaceC524000Ka3.getAdFrom()) == null) {
                adFrom = "";
            }
            InterfaceC524000Ka3 interfaceC524000Ka32 = c524010Ka42.e;
            if (interfaceC524000Ka32 != null && (creatorID = interfaceC524000Ka32.getCreatorID()) != null) {
                str = creatorID;
            }
            InterfaceC524000Ka3 interfaceC524000Ka33 = c524010Ka42.e;
            if (interfaceC524000Ka33 != null && (rit = interfaceC524000Ka33.getRit()) != null) {
                i = Integer.parseInt(rit);
            }
            iRewardedAdSdkServiceLIZ.loadRewardVideoAdV2(ownerActivity2, adFrom, str, i, c524010Ka42.d, new InterfaceC21456618rJ() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.jsb.EcMallOpenAdRewardMethod$loadRewardVideoAd$1
                @Override // X.InterfaceC21456618rJ
                public final void onSuccess() {
                    C524010Ka4 c524010Ka43 = c524010Ka42;
                    ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(c524010Ka43, 64);
                    c524010Ka43.getClass();
                    try {
                        aLambdaS843S0100000_12.invoke();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.js.ecm33", "rucat1", "java/lang/Exception", ProfileManager.VERSION);
                        c524010Ka43.LIZIZ(0, "Client Exception");
                    }
                }

                @Override // X.InterfaceC21456618rJ
                public final void onError(int i2, String str2, JSONObject jSONObject) {
                    C524010Ka4 c524010Ka43 = c524010Ka42;
                    if (str2 == null) {
                        str2 = "IRewardedVideoAdLoadListener onError";
                    }
                    c524010Ka43.LIZIZ(i2, str2);
                }
            }, null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        C503370Jhs c503370Jhs = (C503370Jhs) aLambdaS132S0400000_12.l3;
        List<Conversation> list = ((IMDiskRestorePageResp) aLambdaS132S0400000_12.l1).LIZ;
        boolean zBooleanValue = ((Boolean) ((Function0) aLambdaS132S0400000_12.l0).invoke()).booleanValue();
        c503370Jhs.getClass();
        for (Conversation conversation : list) {
            if (conversation.getConversationType() != IMEnum.ConversationType.THREAD_CHAT) {
                String conversationId = conversation.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                C503690JiO c503690JiO = new C503690JiO(conversationId);
                c503690JiO.LJI = conversation.getInboxType();
                c503690JiO.LJII = conversation.getConversationShortId();
                c503690JiO.LJIIIZ = conversation.getConversationType();
                c503690JiO.LJIIIIZZ = conversation.getMinIndexV2();
                c503690JiO.LJIIJJI = conversation.remainDays;
                c503690JiO.LJIIJ = conversation.msgDeletedCount;
                C1725930uuC.LIZ(c503690JiO, conversation);
                if (zBooleanValue) {
                    c503690JiO.LJFF = true;
                }
                ((ArrayList) c503370Jhs.LIZ).add(c503690JiO);
            }
        }
        C503370Jhs c503370Jhs2 = (C503370Jhs) aLambdaS132S0400000_12.l3;
        IMDiskRestorePageResp iMDiskRestorePageResp = (IMDiskRestorePageResp) aLambdaS132S0400000_12.l1;
        c503370Jhs2.LIZIZ = iMDiskRestorePageResp.LIZIZ;
        boolean z = iMDiskRestorePageResp.LIZJ;
        c503370Jhs2.LIZJ = z;
        ((Function2) aLambdaS132S0400000_12.l2).invoke(c503370Jhs2.LIZ, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        SessionInteract sessionInteract = (SessionInteract) aLambdaS132S0400000_12.l1;
        sessionInteract.e = null;
        sessionInteract.d = null;
        ((SessionListLogic) aLambdaS132S0400000_12.l3).deletedData.put(sessionInteract.a, sessionInteract);
        List<SessionInteract> readOnlySortedSessionList = ((SessionListLogic) aLambdaS132S0400000_12.l3).getReadOnlySortedSessionList();
        SessionInteract sessionInteract2 = (SessionInteract) aLambdaS132S0400000_12.l1;
        Iterator<SessionInteract> it = readOnlySortedSessionList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(it.next().a, sessionInteract2.a)) {
                if (i != -1) {
                    ((SessionListLogic) aLambdaS132S0400000_12.l3).getReadOnlySortedSessionList().remove(i);
                    IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "SessionListLogic_deleteIMSession", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(((TraceLog) aLambdaS132S0400000_12.l2).LIZ)), TuplesKt.to("target", ((AbstractC1860600yPP) aLambdaS132S0400000_12.l0).LJIIIZ()), TuplesKt.to("now size", Integer.valueOf(((SessionListLogic) aLambdaS132S0400000_12.l3).getReadOnlySortedSessionList().size()))));
                    SessionListLogic sessionListLogic = (SessionListLogic) aLambdaS132S0400000_12.l3;
                    ((SessionListLogic) aLambdaS132S0400000_12.l3).setState(new ALambdaS485S0200000_12((List) sessionListLogic.interceptSessionInteract(sessionListLogic.getReadOnlySortedSessionList(), (TraceLog) aLambdaS132S0400000_12.l2), (List<? extends SessionInteract>) aLambdaS132S0400000_12.l2, (TraceLog) 134));
                }
            } else {
                i++;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS132S0400000_12 aLambdaS132S0400000_12) {
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "SessionListLogic_onQueryData beforeRefresh", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(((TraceLog) aLambdaS132S0400000_12.l2).LIZ)), TuplesKt.to("updateSize", Integer.valueOf(((Map) aLambdaS132S0400000_12.l0).size())), TuplesKt.to("allSize", Integer.valueOf(((SessionListLogic) aLambdaS132S0400000_12.l3).getSessionInteracts().size())), TuplesKt.to("refreshSize", Integer.valueOf(((List) aLambdaS132S0400000_12.l1).size()))));
        ((SessionListLogic) aLambdaS132S0400000_12.l3).hasLoadOver = C1859830yOA.f3836t;
        MessageListPerfMonitor.LIZ.LJIIJJI("ripsSessionQuery");
        SessionListLogic sessionListLogic = (SessionListLogic) aLambdaS132S0400000_12.l3;
        SessionListLogic.onRefreshUI$default(sessionListLogic, (List) aLambdaS132S0400000_12.l1, null, false, false, sessionListLogic.getIMLoadMoreStatus(), (TraceLog) aLambdaS132S0400000_12.l2, "query", 14, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS132S0400000_12(TraceLog traceLog, TraceLog traceLog2, Map<String, AbstractC1860600yPP> map, SessionListLogic sessionListLogic, List<? extends SessionInteract> list) {
        super(0);
        this.$t = list;
        this.l2 = traceLog;
        this.l0 = traceLog2;
        this.l3 = map;
        this.l1 = sessionListLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S0400000_12(OpenShareResult openShareResult, SharePipeline sharePipeline, Activity activity, C0LGG c0lgg, int i) {
        super(0);
        this.$t = i;
        this.l2 = openShareResult;
        this.l3 = sharePipeline;
        this.l0 = activity;
        this.l1 = c0lgg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS132S0400000_12(TraceLog traceLog, TraceLog traceLog2, Map<String, AbstractC1860600yPP> map, LabelTabSessionListLogic labelTabSessionListLogic, List<? extends SessionInteract> list) {
        super(0);
        this.$t = list;
        this.l2 = traceLog;
        this.l0 = traceLog2;
        this.l3 = map;
        this.l1 = labelTabSessionListLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS132S0400000_12(Ref.IntRef intRef, Ref.IntRef intRef2, List<XBridgeBeanPoiGetPresetData> list, Function1<? super Integer, Unit> function1, AVPublishInfo aVPublishInfo) {
        super(0);
        this.$t = aVPublishInfo;
        this.l3 = intRef;
        this.l0 = intRef2;
        this.l2 = list;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS132S0400000_12(C524010Ka4 c524010Ka4, C524010Ka4 c524010Ka42, IBDXBridgeContext iBDXBridgeContext, InterfaceC524000Ka3 interfaceC524000Ka3, CompletionBlock<InterfaceC516350K6s> completionBlock) {
        super(0);
        this.$t = completionBlock;
        this.l3 = c524010Ka4;
        this.l0 = c524010Ka42;
        this.l2 = iBDXBridgeContext;
        this.l1 = interfaceC524000Ka3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS132S0400000_12(BdpDocumentServiceImpl bdpDocumentServiceImpl, BdpDocumentServiceImpl bdpDocumentServiceImpl2, Context context, Function1<? super BdpDocumentService.IReaderViewWrapper, Unit> function1, Function1<? super String, Unit> function12) {
        super(0);
        this.$t = function12;
        this.l3 = bdpDocumentServiceImpl;
        this.l0 = bdpDocumentServiceImpl2;
        this.l2 = context;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS132S0400000_12(InterfaceC2239111Cde interfaceC2239111Cde, InterfaceC2239111Cde interfaceC2239111Cde2, JSONObject jSONObject, Function2<? super String, ? super Boolean, Unit> function2, C2239091Cdc c2239091Cdc) {
        super(0);
        this.$t = c2239091Cdc;
        this.l3 = interfaceC2239111Cde;
        this.l2 = interfaceC2239111Cde2;
        this.l0 = jSONObject;
        this.l1 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS132S0400000_12(SessionListLogic sessionListLogic, SessionListLogic sessionListLogic2, TraceLog traceLog, AbstractC1861480yQp abstractC1861480yQp, List<? extends SessionInteract> list) {
        super(0);
        this.$t = list;
        this.l3 = sessionListLogic;
        this.l2 = sessionListLogic2;
        this.l0 = traceLog;
        this.l1 = abstractC1861480yQp;
    }
}

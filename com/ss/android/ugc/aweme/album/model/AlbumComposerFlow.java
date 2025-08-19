package com.ss.android.ugc.aweme.album.model;

import X.C0QLI;
import X.C0QPE;
import X.C0QQP;
import X.C0QQQ;
import X.C0QQR;
import X.C0QQU;
import X.C2268221DjV;
import X.C2359731HIq;
import X.C673600QNn;
import X.C673640QNr;
import X.C763150Tpu;
import X.InterfaceC672920QKx;
import X.InterfaceC674290QQe;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.flow.AlbumEditModeFileFlowControlNextService;
import com.ss.android.ugc.aweme.album.flow.AlbumEditModeFlowControlUIAlbum;
import com.ss.android.ugc.aweme.album.flow.AlbumFileFlowControlNextService;
import com.ss.android.ugc.aweme.album.flow.AwemeFaceDetectFlowControlNextService;
import com.ss.android.ugc.aweme.album.flow.CmtPicFlowControlService;
import com.ss.android.ugc.aweme.album.flow.CommentFlowControlNextService;
import com.ss.android.ugc.aweme.album.flow.CommentSingleFileFlowControlNextService;
import com.ss.android.ugc.aweme.album.flow.ECCommentFlowControlNextService;
import com.ss.android.ugc.aweme.album.flow.EccsAlbumFlowControlNextService;
import com.ss.android.ugc.aweme.album.flow.IMFlowControlNextService;
import com.ss.android.ugc.aweme.album.flow.ImageSearchFileFlowControlNextService;
import com.ss.android.ugc.aweme.album.flow.POIAlbumFlowControlNextService;
import com.ss.android.ugc.aweme.album.flow.SingleFileFlowControlNextService;
import com.ss.android.ugc.aweme.album.flow.common.ImageSearchFlowControlUIAlbum;
import com.ss.android.ugc.aweme.album.model.AlbumComposerFlow;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentCameraParam;
import com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentModel;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.ugc.aweme.creation.BizData;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumComposerFlow implements Parcelable, Serializable {
    public static final Parcelable.Creator<AlbumComposerFlow> CREATOR = new Parcelable.Creator<AlbumComposerFlow>() { // from class: X.0QPw
        @Override // android.os.Parcelable.Creator
        public final AlbumComposerFlow[] newArray(int i) {
            return new AlbumComposerFlow[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AlbumComposerFlow createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new AlbumComposerFlow();
        }
    };
    public final List<IFlowControlService> flowControlServices = new ArrayList();
    public final List<IFlowControlUIAlbum> flowControlUIAlbum = new ArrayList();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public AlbumComposerFlow() {
        registerFlowControlUIAlbum(new C0QQR());
        registerFlowControlUIAlbum(new C673640QNr());
        registerFlowControlUIAlbum(new C0QQQ());
        registerFlowControlUIAlbum(new C673600QNn());
    }

    public final void registerFlowControlService(IFlowControlService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.flowControlServices, (Function1) new ALambdaS900S0100000_16(service, 129));
        this.flowControlServices.add(service);
    }

    public final void registerFlowControlUIAlbum(IFlowControlUIAlbum uiAlbum) {
        Intrinsics.checkNotNullParameter(uiAlbum, "uiAlbum");
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.flowControlUIAlbum, (Function1) new ALambdaS900S0100000_16(uiAlbum, 130));
        this.flowControlUIAlbum.add(uiAlbum);
    }

    public final void updateController(InterfaceC672920QKx interfaceC672920QKx) {
        for (IFlowControlUIAlbum iFlowControlUIAlbum : this.flowControlUIAlbum) {
            if (iFlowControlUIAlbum instanceof C0QPE) {
                ((C0QPE) iFlowControlUIAlbum).LIZ(interfaceC672920QKx);
            }
        }
    }

    public final IFlowControlUIAlbum getFlowControlUIAlbum(String str) {
        Object next;
        Iterator<T> it = this.flowControlUIAlbum.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                IFlowControlUIAlbum iFlowControlUIAlbum = (IFlowControlUIAlbum) next;
                if (str != null && Intrinsics.areEqual(iFlowControlUIAlbum.getUITag(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (IFlowControlUIAlbum) next;
    }

    public final boolean processFlow(FlowControl flowControl) {
        Object next;
        Intrinsics.checkNotNullParameter(flowControl, "flowControl");
        Iterator<T> it = this.flowControlServices.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((IFlowControlService) next).getActionTag(), flowControl.getActionTag())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IFlowControlService iFlowControlService = (IFlowControlService) next;
        if (iFlowControlService != null) {
            return iFlowControlService.processFlow(flowControl.getActionParams(), new IFlowResultCallback() { // from class: X.0QQY
                @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                public final String getCallbackTag() {
                    return "FlowControlServiceManager.processFlow";
                }

                @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                    Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                    Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                    Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                    C2268221DjV.LIZ().LJL().LJI(str, flowPage, actionTag, z, i, iFlowResult, mediaSource);
                }
            });
        }
        return false;
    }

    public final void processFlow(FlowControl flowControl, IFlowControlService.AsyncResultCallback callback) {
        Object next;
        Intrinsics.checkNotNullParameter(flowControl, "flowControl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Iterator<T> it = this.flowControlServices.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((IFlowControlService) next).getActionTag(), flowControl.getActionTag())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IFlowControlService iFlowControlService = (IFlowControlService) next;
        if (iFlowControlService != null) {
            IFlowResultCallback iFlowResultCallback = new IFlowResultCallback() { // from class: X.0QQZ
                @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                public final String getCallbackTag() {
                    return "FlowControlServiceManager.processFlow";
                }

                @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                    Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                    Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                    Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                    C2268221DjV.LIZ().LJL().LJI(str, flowPage, actionTag, z, i, iFlowResult, mediaSource);
                }
            };
            if (iFlowControlService.isAsync()) {
                iFlowControlService.processFlowAsync(Boolean.valueOf(iFlowControlService.processFlow(flowControl.getActionParams(), iFlowResultCallback)), callback);
                return;
            } else {
                callback.onResult(iFlowControlService.processFlow(flowControl.getActionParams(), iFlowResultCallback));
                return;
            }
        }
        callback.onResult(false);
    }

    public final void registerMixedFlowControlService(FragmentActivity activity, AvAlbumModel avAlbumModel, ShortVideoContext shortVideoContext, final InterfaceC672920QKx interfaceC672920QKx, ArrayList<MediaModel> arrayList, ChooseMediaViewModel chooseMediaViewModel) {
        Creation creation;
        FlowConfig flowConfig;
        Creation creation2;
        Creation creation3;
        Creation creation4;
        Creation creation5;
        Creation creation6;
        Creation creation7;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        Creation creation8 = null;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (flowConfig = creation.getFlowConfig()) != null && flowConfig.getFlowAlbum() != null && interfaceC672920QKx != null) {
            if (shortVideoContext != null) {
                creation2 = shortVideoContext.U6;
            } else {
                creation2 = null;
            }
            registerFlowControlService(new IMFlowControlNextService(activity, creation2, interfaceC672920QKx));
            if (shortVideoContext != null) {
                creation3 = shortVideoContext.U6;
            } else {
                creation3 = null;
            }
            registerFlowControlService(new POIAlbumFlowControlNextService(activity, creation3, interfaceC672920QKx));
            if (shortVideoContext != null) {
                creation4 = shortVideoContext.U6;
            } else {
                creation4 = null;
            }
            registerFlowControlService(new ECCommentFlowControlNextService(activity, creation4, interfaceC672920QKx));
            if (shortVideoContext != null) {
                creation5 = shortVideoContext.U6;
            } else {
                creation5 = null;
            }
            registerFlowControlService(new AlbumFileFlowControlNextService(activity, creation5, interfaceC672920QKx));
            if (shortVideoContext != null) {
                creation6 = shortVideoContext.U6;
            } else {
                creation6 = null;
            }
            registerFlowControlService(new AlbumEditModeFileFlowControlNextService(activity, avAlbumModel, creation6, interfaceC672920QKx));
            registerFlowControlService(new IFlowControlService(interfaceC672920QKx) { // from class: X.0QQV
                public final InterfaceC672920QKx a;

                @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                public final String getActionTag() {
                    return "AwemeClassroomFlowControlNextService";
                }

                @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                public final FlowPage getFlowPage() {
                    return FlowPage.ALBUM;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                public final boolean isAsync() {
                    return IFlowControlService.DefaultImpls.isAsync(this);
                }

                {
                    Intrinsics.checkNotNullParameter(interfaceC672920QKx, "controller");
                    this.a = interfaceC672920QKx;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
                    return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    InterfaceC673550QNi interfaceC673550QNiLJIILJJIL = this.a.LJIILJJIL();
                    if (interfaceC673550QNiLJIILJJIL != null) {
                        interfaceC673550QNiLJIILJJIL.LIZLLL(this.a.LJIIL());
                        return true;
                    }
                    return true;
                }
            });
            if (shortVideoContext != null) {
                creation7 = shortVideoContext.U6;
            } else {
                creation7 = null;
            }
            registerFlowControlService(new CommentFlowControlNextService(activity, creation7, interfaceC672920QKx, arrayList));
            if (shortVideoContext != null) {
                creation8 = shortVideoContext.U6;
            }
            registerFlowControlService(new EccsAlbumFlowControlNextService(activity, creation8, interfaceC672920QKx));
            InterfaceC674290QQe interfaceC674290QQeLIZLLL = C763150Tpu.LIZIZ.LIZLLL();
            if (interfaceC674290QQeLIZLLL != null) {
                Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                IFlowControlService[] iFlowControlServiceArrLIZ = interfaceC674290QQeLIZLLL.LIZ(applicationContext);
                if (iFlowControlServiceArrLIZ != null) {
                    for (IFlowControlService iFlowControlService : iFlowControlServiceArrLIZ) {
                        registerFlowControlService(iFlowControlService);
                    }
                }
            }
        }
    }

    public final void registerCommonFlowControlService(FragmentActivity activity, LifecycleOwner lifecycleOwner, AvAlbumModel avAlbumModel, final ShortVideoContext shortVideoContext, ArrayList<MediaModel> selectMediaModel, final ECCommentModel eCCommentModel, ChooseMediaViewModel chooseMediaViewModel, C0QLI flowRegistry, Function0<? extends InterfaceC672920QKx> videoImageMixedController, Function1<? super List<MyMediaModel>, Unit> onFinish) {
        Creation creation;
        FlowConfig flowConfig;
        Creation creation2;
        Creation creation3;
        Creation creation4;
        Creation creation5;
        final Creation creation6;
        IFlowControlUIAlbum[] iFlowControlUIAlbumArrLJ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        Intrinsics.checkNotNullParameter(selectMediaModel, "selectMediaModel");
        Intrinsics.checkNotNullParameter(flowRegistry, "flowRegistry");
        Intrinsics.checkNotNullParameter(videoImageMixedController, "videoImageMixedController");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (flowConfig = creation.getFlowConfig()) != null && flowConfig.getFlowAlbum() != null) {
            if (shortVideoContext != null) {
                creation2 = shortVideoContext.U6;
            } else {
                creation2 = null;
            }
            registerFlowControlService(new SingleFileFlowControlNextService(activity, creation2, selectMediaModel));
            if (shortVideoContext != null) {
                creation3 = shortVideoContext.U6;
            } else {
                creation3 = null;
            }
            registerFlowControlService(new CommentSingleFileFlowControlNextService(activity, creation3, selectMediaModel));
            registerFlowControlService(new CmtPicFlowControlService(lifecycleOwner, chooseMediaViewModel));
            if (shortVideoContext != null) {
                creation4 = shortVideoContext.U6;
            } else {
                creation4 = null;
            }
            registerFlowControlService(new ImageSearchFileFlowControlNextService(activity, creation4, selectMediaModel));
            registerFlowControlUIAlbum(new IFlowControlUIAlbum(shortVideoContext) { // from class: X.0QQT
                public final ShortVideoContext LIZ;
                public int LIZIZ;

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final FlowControlUIAlbumBottom getBottomView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final FlowControlUIAlbumPreviewBottom getPreviewBottomView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final View getTopView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final String getUITag() {
                    return "comment_ui_tag_single";
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean isAlbumHideFirstItemIfNoPermission() {
                    return IFlowControlUIAlbum.DefaultImpls.isAlbumHideFirstItemIfNoPermission(this);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean shouldShowAlbumFirstItemView() {
                    BizData bizData;
                    Object obj;
                    BizDataCompat bizDataCompat;
                    Map<PassDataType, ComposerPassData> composerPassData;
                    Creation creation7;
                    ShortVideoContext shortVideoContext2 = this.LIZ;
                    CommentCameraParam commentCameraParam = null;
                    if (shortVideoContext2 != null && (creation7 = shortVideoContext2.U6) != null) {
                        bizData = creation7.getBizData();
                    } else {
                        bizData = null;
                    }
                    if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData = bizDataCompat.getComposerPassData()) != null) {
                        obj = (ComposerPassData) composerPassData.get(PassDataType.COMMENT_CAMERA);
                    } else {
                        obj = null;
                    }
                    if (obj instanceof CommentCameraParam) {
                        commentCameraParam = (CommentCameraParam) obj;
                    }
                    boolean z = false;
                    if (commentCameraParam != null && !commentCameraParam.getEnableAlbumCamera()) {
                        z = true;
                    }
                    return true ^ z;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final void setLifecycleOwner(LifecycleOwner lifecycleOwner2) {
                    IFlowControlUIAlbum.DefaultImpls.setLifecycleOwner(this, lifecycleOwner2);
                }

                {
                    this.LIZ = shortVideoContext;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final View getAlbumFirstItemView(Context context) {
                    BizData bizData;
                    BizDataCompat bizDataCompat;
                    boolean z;
                    ComposerPassData composerPassData;
                    String cmtTipsName;
                    ComposerPassData composerPassData2;
                    String enterFrom;
                    ComposerPassData composerPassData3;
                    CommentCameraParam commentCameraParam;
                    Map<PassDataType, ComposerPassData> composerPassData4;
                    CommentCameraParam commentCameraParam2;
                    Map<PassDataType, ComposerPassData> composerPassData5;
                    CommentCameraParam commentCameraParam3;
                    Map<PassDataType, ComposerPassData> composerPassData6;
                    Creation creation7;
                    Intrinsics.checkNotNullParameter(context, "context");
                    ShortVideoContext shortVideoContext2 = this.LIZ;
                    Boolean boolIsLivePhotoEnable = null;
                    if (shortVideoContext2 != null && (creation7 = shortVideoContext2.U6) != null) {
                        bizData = creation7.getBizData();
                    } else {
                        bizData = null;
                    }
                    if (bizData instanceof BizDataCompat) {
                        bizDataCompat = (BizDataCompat) bizData;
                    } else {
                        bizDataCompat = null;
                    }
                    int i = this.LIZIZ;
                    if (i == 1) {
                        this.LIZIZ = 0;
                        z = true;
                    } else {
                        this.LIZIZ = i + 1;
                        z = false;
                    }
                    if (!(context instanceof Activity)) {
                        return null;
                    }
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    Activity activity2 = (Activity) context;
                    if (bizDataCompat != null && (composerPassData6 = bizDataCompat.getComposerPassData()) != null) {
                        composerPassData = composerPassData6.get(PassDataType.COMMENT_CAMERA);
                    } else {
                        composerPassData = null;
                    }
                    if ((composerPassData instanceof CommentCameraParam) && (commentCameraParam3 = (CommentCameraParam) composerPassData) != null) {
                        cmtTipsName = commentCameraParam3.getCmtTipsName();
                    } else {
                        cmtTipsName = null;
                    }
                    if (bizDataCompat != null && (composerPassData5 = bizDataCompat.getComposerPassData()) != null) {
                        composerPassData2 = composerPassData5.get(PassDataType.COMMENT_CAMERA);
                    } else {
                        composerPassData2 = null;
                    }
                    if ((composerPassData2 instanceof CommentCameraParam) && (commentCameraParam2 = (CommentCameraParam) composerPassData2) != null) {
                        enterFrom = commentCameraParam2.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    if (bizDataCompat != null && (composerPassData4 = bizDataCompat.getComposerPassData()) != null) {
                        composerPassData3 = composerPassData4.get(PassDataType.COMMENT_CAMERA);
                    } else {
                        composerPassData3 = null;
                    }
                    if ((composerPassData3 instanceof CommentCameraParam) && (commentCameraParam = (CommentCameraParam) composerPassData3) != null) {
                        boolIsLivePhotoEnable = commentCameraParam.isLivePhotoEnable();
                    }
                    return commentServiceLLLL.LLIIJLIL(activity2, cmtTipsName, enterFrom, boolIsLivePhotoEnable, z);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean showStoragePermissionGuideDialog(Context context, Function0<Unit> function0) {
                    return IFlowControlUIAlbum.DefaultImpls.showStoragePermissionGuideDialog(this, context, function0);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final void initData(int i, MutableLiveData<Integer> mediaSelectCntEvent) {
                    Intrinsics.checkNotNullParameter(mediaSelectCntEvent, "mediaSelectCntEvent");
                    this.LIZIZ = 0;
                }
            });
            registerFlowControlUIAlbum(new C0QQU(shortVideoContext));
            registerFlowControlUIAlbum(new IFlowControlUIAlbum() { // from class: X.0QNp
                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final View getAlbumFirstItemView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final FlowControlUIAlbumBottom getBottomView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final FlowControlUIAlbumPreviewBottom getPreviewBottomView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final View getTopView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final String getUITag() {
                    return "SingleSelectCleanModeFlowControlUIAlbum";
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final void initData(int i, MutableLiveData<Integer> mediaSelectCntEvent) {
                    Intrinsics.checkNotNullParameter(mediaSelectCntEvent, "mediaSelectCntEvent");
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean shouldShowAlbumFirstItemView() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean isAlbumHideFirstItemIfNoPermission() {
                    return IFlowControlUIAlbum.DefaultImpls.isAlbumHideFirstItemIfNoPermission(this);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final void setLifecycleOwner(LifecycleOwner lifecycleOwner2) {
                    IFlowControlUIAlbum.DefaultImpls.setLifecycleOwner(this, lifecycleOwner2);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean showStoragePermissionGuideDialog(Context context, Function0<Unit> function0) {
                    return IFlowControlUIAlbum.DefaultImpls.showStoragePermissionGuideDialog(this, context, function0);
                }
            });
            registerFlowControlUIAlbum(new IFlowControlUIAlbum() { // from class: X.0QQS
                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final FlowControlUIAlbumBottom getBottomView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final FlowControlUIAlbumPreviewBottom getPreviewBottomView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final View getTopView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final String getUITag() {
                    return "AvatarFileFlowControlUIAlbum";
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final void initData(int i, MutableLiveData<Integer> mediaSelectCntEvent) {
                    Intrinsics.checkNotNullParameter(mediaSelectCntEvent, "mediaSelectCntEvent");
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean isAlbumHideFirstItemIfNoPermission() {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean shouldShowAlbumFirstItemView() {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final void setLifecycleOwner(LifecycleOwner lifecycleOwner2) {
                    IFlowControlUIAlbum.DefaultImpls.setLifecycleOwner(this, lifecycleOwner2);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final View getAlbumFirstItemView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return C19512111Fk.LIZIZ.avatarService().createAlbumShootEntranceView(context);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean showStoragePermissionGuideDialog(Context context, Function0<Unit> onGoSetting) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(onGoSetting, "onGoSetting");
                    return C19512111Fk.LIZIZ.avatarService().showStoragePermissionGuideDialog(context, onGoSetting);
                }
            });
            registerFlowControlUIAlbum(new IFlowControlUIAlbum(eCCommentModel) { // from class: X.0QNm
                public final ECCommentModel LIZ;

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final View getAlbumFirstItemView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final String getUITag() {
                    return "ECCommentFlowControlUIAlbum";
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final void initData(int i, MutableLiveData<Integer> mediaSelectCntEvent) {
                    Intrinsics.checkNotNullParameter(mediaSelectCntEvent, "mediaSelectCntEvent");
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean shouldShowAlbumFirstItemView() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean isAlbumHideFirstItemIfNoPermission() {
                    return IFlowControlUIAlbum.DefaultImpls.isAlbumHideFirstItemIfNoPermission(this);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final void setLifecycleOwner(LifecycleOwner lifecycleOwner2) {
                    IFlowControlUIAlbum.DefaultImpls.setLifecycleOwner(this, lifecycleOwner2);
                }

                {
                    this.LIZ = eCCommentModel;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final FlowControlUIAlbumBottom getBottomView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new C043X(context, this.LIZ);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final FlowControlUIAlbumPreviewBottom getPreviewBottomView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    FlowControlUIAlbumPreviewBottom flowControlUIAlbumPreviewBottom = new FlowControlUIAlbumPreviewBottom(context) { // from class: X.040U
                        @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumPreviewBottom
                        public DmtTextView getSureTextView() {
                            DmtTextView dmtTextView = new DmtTextView(getContext());
                            dmtTextView.setVisibility(8);
                            return dmtTextView;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, null, 0);
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom, android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eco1.flo.ECCommentFlowControlUIPreviewBottomView", "com_ss_android_ugc_aweme_ecommerce_flow_ECCommentFlowControlUIPreviewBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    };
                    flowControlUIAlbumPreviewBottom.setVisibility(8);
                    return flowControlUIAlbumPreviewBottom;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final View getTopView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new FrameLayout(context, this.LIZ) { // from class: X.04sn
                        public final ECCommentModel a;
                        public final TextView b;

                        public final ECCommentModel getEcCommentModel() {
                            return this.a;
                        }

                        @Override // android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eco1.flo.ECCommentFlowControlUITopView", "com_ss_android_ugc_aweme_ecommerce_flow_ECCommentFlowControlUITopView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
                        {
                            /*
                                r10 = this;
                                java.lang.String r0 = "context"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                                r7 = 0
                                r5 = 0
                                r10.<init>(r11, r7, r5)
                                r10.a = r12
                                android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r11)
                                r0 = 2131561586(0x7f0d0c72, float:1.8748577E38)
                                android.view.View r4 = r1.inflate(r0, r7)
                                r0 = 2131391587(0x7f0a7463, float:1.8403778E38)
                                android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
                                android.widget.TextView r0 = (android.widget.TextView) r0
                                r10.b = r0
                                r0 = 2131391586(0x7f0a7462, float:1.8403776E38)
                                android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
                                com.facebook.drawee.view.SimpleDraweeView r3 = (com.facebook.drawee.view.SimpleDraweeView) r3
                                r0 = 2131367184(0x7f0a1510, float:1.8354283E38)
                                android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
                                if (r2 == 0) goto L3e
                                Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
                                r0 = 4669(0x123d, float:6.543E-42)
                                r1.<init>(r10, r0)
                                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
                            L3e:
                                r10.addView(r4)
                                r6 = 8
                                r10.setVisibility(r6)
                                if (r12 == 0) goto Lf9
                                java.util.List r8 = r12.getMotivates()
                                if (r8 == 0) goto Lf9
                                boolean r0 = r8.isEmpty()
                                if (r0 != 0) goto Lf9
                                java.lang.String r0 = r12.getHintInfo()     // Catch: java.lang.Throwable -> L7c
                                if (r0 == 0) goto L71
                                org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L7c
                                r1.<init>(r0)     // Catch: java.lang.Throwable -> L7c
                                java.lang.String r0 = "banner_icon"
                                java.lang.String r0 = r1.optString(r0)     // Catch: java.lang.Throwable -> L7c
                                if (r3 == 0) goto L76
                                r3.setVisibility(r5)     // Catch: java.lang.Throwable -> L7c
                                r3.setImageURI(r0)     // Catch: java.lang.Throwable -> L7c
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7c
                                if (r0 != 0) goto L76
                            L71:
                                if (r3 == 0) goto L76
                                r3.setVisibility(r6)     // Catch: java.lang.Throwable -> L7c
                            L76:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7c
                                kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L7c
                                goto L8f
                            L7c:
                                r4 = move-exception
                                java.lang.String r3 = "java/lang/Throwable"
                                java.lang.String r2 = "1"
                                java.lang.String r1 = "c.s.a.u.aw.eco1.flo.ECCommentFlowControlUITopView"
                                java.lang.String r0 = "initMotivateText"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                                java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                                kotlin.Result.m1866constructorimpl(r0)
                            L8f:
                                android.text.SpannableStringBuilder r4 = new android.text.SpannableStringBuilder
                                r4.<init>()
                                java.util.Iterator r9 = r8.iterator()
                            L98:
                                boolean r0 = r9.hasNext()
                                if (r0 == 0) goto Ldf
                                java.lang.Object r0 = r9.next()
                                com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentMotivateStruct r0 = (com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentMotivateStruct) r0
                                java.lang.String r8 = r0.getText()
                                com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentMotivateTextStyle r0 = r0.getStyle()
                                if (r0 == 0) goto Ldd
                                java.lang.String r1 = r0.getColor()
                            Lb2:
                                if (r8 == 0) goto L98
                                int r0 = r8.length()
                                if (r0 == 0) goto L98
                                if (r1 == 0) goto L98
                                int r0 = r1.length()
                                if (r0 == 0) goto L98
                                android.text.SpannableString r3 = new android.text.SpannableString
                                r3.<init>(r8)
                                android.text.style.ForegroundColorSpan r2 = new android.text.style.ForegroundColorSpan
                                int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r1)
                                r2.<init>(r0)
                                int r1 = r8.length()
                                r0 = 33
                                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(r3, r2, r5, r1, r0)
                                r4.append(r3)
                                goto L98
                            Ldd:
                                r1 = r7
                                goto Lb2
                            Ldf:
                                int r0 = r4.length()
                                if (r0 <= 0) goto Lf5
                                android.widget.TextView r0 = r10.b
                                if (r0 == 0) goto Lec
                                r0.setText(r4)
                            Lec:
                                r10.setVisibility(r5)
                                java.lang.String r0 = "comment_pic_violation_show"
                                com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJ(r0)
                                return
                            Lf5:
                                r10.setVisibility(r6)
                                return
                            Lf9:
                                r10.setVisibility(r6)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1279404sn.<init>(android.content.Context, com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentModel):void");
                        }
                    };
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean showStoragePermissionGuideDialog(Context context, Function0<Unit> function0) {
                    return IFlowControlUIAlbum.DefaultImpls.showStoragePermissionGuideDialog(this, context, function0);
                }
            });
            registerFlowControlUIAlbum(new IFlowControlUIAlbum() { // from class: X.0QNs
                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final View getTopView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final String getUITag() {
                    return "NewCommentFlowControlUIAlbum";
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final void initData(int i, MutableLiveData<Integer> mediaSelectCntEvent) {
                    Intrinsics.checkNotNullParameter(mediaSelectCntEvent, "mediaSelectCntEvent");
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean shouldShowAlbumFirstItemView() {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean isAlbumHideFirstItemIfNoPermission() {
                    return IFlowControlUIAlbum.DefaultImpls.isAlbumHideFirstItemIfNoPermission(this);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final void setLifecycleOwner(LifecycleOwner lifecycleOwner2) {
                    IFlowControlUIAlbum.DefaultImpls.setLifecycleOwner(this, lifecycleOwner2);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final FlowControlUIAlbumBottom getBottomView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new FlowControlUIAlbumBottom(context) { // from class: X.042D
                        public final DmtTextView a;
                        public final TextView b;

                        @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumBottom
                        public DmtTextView getSureTextView() {
                            return this.a;
                        }

                        @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumBottom
                        public View getHintTextView() {
                            return new View(getContext());
                        }

                        @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom, android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.flo.CommentFlowControlUIAlbumBottom", "com_ss_android_ugc_aweme_album_flow_CommentFlowControlUIAlbumBottom_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom
                        public final void updateSelectMediaSize(int i) {
                            if (i > 0) {
                                TextView textView = this.b;
                                if (textView != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("预览 (");
                                    sb.append(i);
                                    sb.append(')');
                                    textView.setText(StringBuilderCache.release(sb));
                                    return;
                                }
                                return;
                            }
                            TextView textView2 = this.b;
                            if (textView2 == null) {
                                return;
                            }
                            textView2.setText("预览");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context);
                            Intrinsics.checkNotNullParameter(context, "context");
                            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d26fb, (ViewGroup) null);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2zp_res_0x7f0abc18);
                            this.b = textView;
                            if (textView != null) {
                                textView.setText("预览");
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3nm_res_0x7f0ac081);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                            this.a = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            addView(viewInflate, layoutParams);
                        }
                    };
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final FlowControlUIAlbumPreviewBottom getPreviewBottomView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new FlowControlUIAlbumPreviewBottom(context) { // from class: X.03vT
                        public DmtTextView a;

                        @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumPreviewBottom
                        public DmtTextView getSureTextView() {
                            return this.a;
                        }

                        public final DmtTextView getTextView() {
                            return this.a;
                        }

                        public final void setTextView(DmtTextView dmtTextView) {
                            Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
                            this.a = dmtTextView;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context);
                            Intrinsics.checkNotNullParameter(context, "context");
                            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1f1a, (ViewGroup) null);
                            viewInflate.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.Transparent));
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ea__res_0x7f0a2099);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                            this.a = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
                        }

                        @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom, android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.flo.CommentFlowControlUIAlbumPreview", "com_ss_android_ugc_aweme_album_flow_CommentFlowControlUIAlbumPreview_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    };
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final View getAlbumFirstItemView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    TextView textView = new TextView(context);
                    textView.setText("测试入口");
                    textView.setGravity(17);
                    textView.setTextColor(-1);
                    textView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(textView, 1424));
                    return textView;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean showStoragePermissionGuideDialog(Context context, Function0<Unit> function0) {
                    return IFlowControlUIAlbum.DefaultImpls.showStoragePermissionGuideDialog(this, context, function0);
                }
            });
            registerFlowControlUIAlbum(new IFlowControlUIAlbum() { // from class: X.0QNo
                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final View getAlbumFirstItemView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final FlowControlUIAlbumPreviewBottom getPreviewBottomView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final View getTopView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final String getUITag() {
                    return "EccsFlowControlUIAlbum";
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final void initData(int i, MutableLiveData<Integer> mediaSelectCntEvent) {
                    Intrinsics.checkNotNullParameter(mediaSelectCntEvent, "mediaSelectCntEvent");
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean shouldShowAlbumFirstItemView() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean isAlbumHideFirstItemIfNoPermission() {
                    return IFlowControlUIAlbum.DefaultImpls.isAlbumHideFirstItemIfNoPermission(this);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final void setLifecycleOwner(LifecycleOwner lifecycleOwner2) {
                    IFlowControlUIAlbum.DefaultImpls.setLifecycleOwner(this, lifecycleOwner2);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final FlowControlUIAlbumBottom getBottomView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new FlowControlUIAlbumBottom(context) { // from class: X.042I
                        public final DmtTextView a;
                        public final DmtTextView b;
                        public final DuxCheckBox c;

                        @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom, com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumBottom
                        public DuxCheckBox getCheckBoxOrigin() {
                            return this.c;
                        }

                        @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumBottom
                        public View getHintTextView() {
                            return this.b;
                        }

                        @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumBottom
                        public DmtTextView getSureTextView() {
                            return this.a;
                        }

                        @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom, android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.flo.EccsFlowControlUIAlbumBottom", "com_ss_android_ugc_aweme_album_flow_EccsFlowControlUIAlbumBottom_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context);
                            Intrinsics.checkNotNullParameter(context, "context");
                            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1f5b, (ViewGroup) null);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hc__res_0x7f0a33c6);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                            this.a = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hc_);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                            this.b = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dh__res_0x7f0a1b20);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                            DuxCheckBox duxCheckBox = (DuxCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                            this.c = duxCheckBox;
                            duxCheckBox.setChecked(false);
                            addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
                        }
                    };
                }

                @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                public final boolean showStoragePermissionGuideDialog(Context context, Function0<Unit> function0) {
                    return IFlowControlUIAlbum.DefaultImpls.showStoragePermissionGuideDialog(this, context, function0);
                }
            });
            if (shortVideoContext != null) {
                creation5 = shortVideoContext.U6;
            } else {
                creation5 = null;
            }
            registerFlowControlService(new AwemeFaceDetectFlowControlNextService(selectMediaModel, creation5));
            registerFlowControlUIAlbum(new ImageSearchFlowControlUIAlbum(shortVideoContext));
            registerFlowControlUIAlbum(new C0QQP(activity, lifecycleOwner, shortVideoContext, chooseMediaViewModel, videoImageMixedController, onFinish));
            registerFlowControlUIAlbum(new AlbumEditModeFlowControlUIAlbum(activity, lifecycleOwner, avAlbumModel, shortVideoContext, selectMediaModel, chooseMediaViewModel));
            if (shortVideoContext != null) {
                creation6 = shortVideoContext.U6;
            } else {
                creation6 = null;
            }
            IFlowControlService iFlowControlService = new IFlowControlService(creation6) { // from class: X.0QQW
                public final Creation a;

                @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                public final String getActionTag() {
                    return "AlbumEmptyInitFlowControl";
                }

                @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                public final FlowPage getFlowPage() {
                    return FlowPage.ALBUM;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                public final boolean isAsync() {
                    return IFlowControlService.DefaultImpls.isAsync(this);
                }

                {
                    this.a = creation6;
                }

                @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
                    return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
                    String shootWay;
                    BizData bizData;
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    Creation creation7 = this.a;
                    if (creation7 != null && (bizData = creation7.getBizData()) != null) {
                        shootWay = bizData.getShootWay();
                    } else {
                        shootWay = null;
                    }
                    IFlowResultCallback.DefaultImpls.onResult$default(callback, shootWay, FlowPage.ALBUM, "AlbumEmptyInitFlowControl", true, 0, null, null, 64, null);
                    return true;
                }
            };
            flowRegistry.getClass();
            C2268221DjV.LIZ().LJL().registerFlowControlService(iFlowControlService);
            ((ArrayList) flowRegistry.LIZ).add("AlbumEmptyInitFlowControl");
            InterfaceC674290QQe interfaceC674290QQeLIZLLL = C763150Tpu.LIZIZ.LIZLLL();
            if (interfaceC674290QQeLIZLLL != null && (iFlowControlUIAlbumArrLJ = interfaceC674290QQeLIZLLL.LJ(activity)) != null) {
                for (IFlowControlUIAlbum iFlowControlUIAlbum : iFlowControlUIAlbumArrLJ) {
                    registerFlowControlUIAlbum(iFlowControlUIAlbum);
                }
            }
            Iterator<IFlowControlUIAlbum> it = C2359731HIq.LIZIZ.LJIIJJI(activity, shortVideoContext.U6).iterator();
            while (it.hasNext()) {
                registerFlowControlUIAlbum(it.next());
            }
        }
    }
}

package com.tt.miniapp.modal;

import X.AbstractC1809090x4K;
import X.C12K8;
import X.C1809100x4L;
import X.C1809110x4M;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.media.ImageService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.ImageInfo;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.toast.BdpExceptionPopupDetection;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public final class ShowModalApiHandler extends AbstractC1809090x4K {
    public final String TAG;
    public final List<String> supportFormatList;
    public final List<String> supportFormatListAndroid;

    private final Bitmap checkPathValidAndGetBitmap(String str) {
        boolean z;
        List listSplit$default;
        String str2;
        if (URLUtil.isNetworkUrl(str)) {
            try {
                byte[] image = ImageUtil.readImage(str);
                if (image != null) {
                    if (image.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(image, 0, image.length, options);
                        int screenAvailableWidth = WindowAdapterUtil.getScreenAvailableWidth(getContext().getCurrentActivity());
                        int i = options.outHeight;
                        int i2 = options.outWidth;
                        options.inSampleSize = ImageUtil.calculateInSampleSize(i2, i, screenAvailableWidth, (int) (((screenAvailableWidth * i) * 1.0f) / i2));
                        options.inJustDecodeBounds = false;
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(image, 0, image.length, options);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray == null) {
                            callbackUnsupportedImageType();
                        } else {
                            String str3 = options.outMimeType;
                            if (str3 != null) {
                                listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"/"}, false, 0, 6, (Object) null);
                            } else {
                                listSplit$default = null;
                            }
                            if (listSplit$default != null && listSplit$default.size() == 2 && Intrinsics.areEqual(listSplit$default.get(0), "image")) {
                                str2 = (String) listSplit$default.get(1);
                            } else {
                                str2 = "";
                            }
                            if (!checkImageTypeValid(true, str2)) {
                                callbackUnsupportedImageType();
                                return null;
                            }
                            if (!checkImageSizeValid(true, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getHeight())) {
                                callbackIamgeSizeInvalid();
                                return null;
                            }
                        }
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
                    }
                }
                callbackNoValidImageSrc();
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.modal.sho97", "chpatvalandgbit", "java/lang/Exception", ProfileManager.VERSION);
                callbackNoValidImageSrc();
                BdpLogger.e(this.TAG, e);
                return null;
            }
        }
        ImageInfo imageInfoSync = ((ImageService) getContext().getService(ImageService.class)).getImageInfoSync(str);
        if (imageInfoSync == null) {
            callbackNoValidImageSrc();
            return null;
        }
        if (!checkImageTypeValid(false, imageInfoSync.getType())) {
            callbackUnsupportedImageType();
            return null;
        }
        if (!checkImageSizeValid(false, imageInfoSync.getWidth(), imageInfoSync.getHeight())) {
            callbackIamgeSizeInvalid();
            return null;
        }
        int screenAvailableWidth2 = WindowAdapterUtil.getScreenAvailableWidth(getContext().getCurrentActivity());
        Bitmap bitmapCompressImagePathToBitmap = ((ImageService) getContext().getService(ImageService.class)).compressImagePathToBitmap(imageInfoSync.getPath(), imageInfoSync.getWidth(), imageInfoSync.getHeight(), screenAvailableWidth2, (int) (screenAvailableWidth2 / 2.0d));
        if (bitmapCompressImagePathToBitmap == null) {
            callbackNoValidImageSrc();
            return bitmapCompressImagePathToBitmap;
        }
        return bitmapCompressImagePathToBitmap;
    }

    private final boolean checkImageTypeValid(boolean z, String str) {
        if (z) {
            return this.supportFormatListAndroid.contains(str);
        }
        return this.supportFormatList.contains(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowModalApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "ShowModalApiHandler";
        this.supportFormatList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"jpg", "jpeg", "png", "bmp"});
        this.supportFormatListAndroid = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"jpg", "jpeg", "png", "bmp", LiveAudienceAvatarConfig.V2});
    }

    @Override // X.AbstractC1809090x4K
    public void handleApi(C1809100x4L paramParser, ApiInvokeInfo apiInvokeInfo) {
        Bitmap bitmapCheckPathValidAndGetBitmap;
        BaseOperateResult baseOperateResultShowModal;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.LIZ;
        String str2 = paramParser.LIZIZ;
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str)) {
            callbackNoValidContent();
            return;
        }
        String str3 = paramParser.LJIIIZ;
        if (str3 != null) {
            bitmapCheckPathValidAndGetBitmap = checkPathValidAndGetBitmap(str3);
            if (bitmapCheckPathValidAndGetBitmap == null) {
                return;
            }
        } else {
            bitmapCheckPathValidAndGetBitmap = null;
        }
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.setParams(apiInvokeInfo.getJsonParams().toString());
        builder.setTitle(str);
        builder.setContent(str2);
        Boolean bool = paramParser.LJ;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.showCancel");
        builder.showCancel(bool.booleanValue());
        builder.cancelable(true);
        builder.setCancelText(paramParser.LIZLLL);
        builder.setCancelColor(paramParser.LJI);
        builder.setConfirmText(paramParser.LIZJ);
        builder.setConfirmColor(paramParser.LJFF);
        Boolean bool2 = paramParser.LJII;
        Intrinsics.checkNotNullExpressionValue(bool2, "paramParser.editable");
        builder.setEditable(bool2.booleanValue());
        builder.setPlaceholderText(paramParser.LJIIIIZZ);
        BdpModalConfig modalConfig = builder.build();
        if (bitmapCheckPathValidAndGetBitmap != null) {
            modalConfig.imageBitmap = bitmapCheckPathValidAndGetBitmap;
        }
        if (ShowModalV2Experiment.INSTANCE.getEnable()) {
            ShowModalHelper showModalHelper = ShowModalHelper.INSTANCE;
            BdpAppContext context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            Intrinsics.checkNotNullExpressionValue(modalConfig, "modalConfig");
            baseOperateResultShowModal = showModalHelper.show(context, modalConfig, new BdpShowModalCallback() { // from class: com.tt.miniapp.modal.ShowModalApiHandler$handleApi$result$1
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onShow() {
                    BdpShowModalCallback.CC.$default$onShow(this);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onCancelClick() {
                    ShowModalApiHandler showModalApiHandler = this.this$0;
                    C1809110x4M c1809110x4M = new C1809110x4M();
                    c1809110x4M.LIZIZ(Boolean.FALSE);
                    c1809110x4M.LIZ(Boolean.TRUE);
                    showModalApiHandler.callbackOk(c1809110x4M.LIZ);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onConfirmClick() {
                    ShowModalApiHandler showModalApiHandler = this.this$0;
                    C1809110x4M c1809110x4M = new C1809110x4M();
                    c1809110x4M.LIZIZ(Boolean.TRUE);
                    c1809110x4M.LIZ(Boolean.FALSE);
                    showModalApiHandler.callbackOk(c1809110x4M.LIZ);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onConfirmClickWithContent(String str4) {
                    ShowModalApiHandler showModalApiHandler = this.this$0;
                    C1809110x4M c1809110x4M = new C1809110x4M();
                    c1809110x4M.LIZIZ(Boolean.TRUE);
                    c1809110x4M.LIZ(Boolean.FALSE);
                    c1809110x4M.LIZ.put(MiPushMessage.KEY_CONTENT, str4);
                    showModalApiHandler.callbackOk(c1809110x4M.LIZ);
                }
            });
        } else {
            BasicUiService basicUiService = (BasicUiService) getContext().getService(BasicUiService.class);
            Intrinsics.checkNotNullExpressionValue(modalConfig, "modalConfig");
            baseOperateResultShowModal = basicUiService.showModal(modalConfig, new BdpShowModalCallback() { // from class: com.tt.miniapp.modal.ShowModalApiHandler$handleApi$result$2
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onShow() {
                    BdpShowModalCallback.CC.$default$onShow(this);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onCancelClick() {
                    ShowModalApiHandler showModalApiHandler = this.this$0;
                    C1809110x4M c1809110x4M = new C1809110x4M();
                    c1809110x4M.LIZIZ(Boolean.FALSE);
                    c1809110x4M.LIZ(Boolean.TRUE);
                    showModalApiHandler.callbackOk(c1809110x4M.LIZ);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onConfirmClick() {
                    ShowModalApiHandler showModalApiHandler = this.this$0;
                    C1809110x4M c1809110x4M = new C1809110x4M();
                    c1809110x4M.LIZIZ(Boolean.TRUE);
                    c1809110x4M.LIZ(Boolean.FALSE);
                    showModalApiHandler.callbackOk(c1809110x4M.LIZ);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onConfirmClickWithContent(String str4) {
                    ShowModalApiHandler showModalApiHandler = this.this$0;
                    C1809110x4M c1809110x4M = new C1809110x4M();
                    c1809110x4M.LIZIZ(Boolean.TRUE);
                    c1809110x4M.LIZ(Boolean.FALSE);
                    c1809110x4M.LIZ.put(MiPushMessage.KEY_CONTENT, str4);
                    showModalApiHandler.callbackOk(c1809110x4M.LIZ);
                }
            });
        }
        new C12K8(getContext(), BdpExceptionPopupDetection.ExceptionModelType.MODAL, str, str2).LIZ();
        if (!baseOperateResultShowModal.isSuccess()) {
            callbackData(buildCommonError(baseOperateResultShowModal));
        }
    }

    private final boolean checkImageSizeValid(boolean z, int i, int i2) {
        boolean z2;
        if (i > 0 && i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            return z2;
        }
        if (!z2 || i / i2 != 2) {
            return false;
        }
        return true;
    }
}

package com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.service.protocol.media.ImageService;
import com.byted.mgl.merge.base.service.protocol.media.entity.ImageInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsShowModalApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.OnScreenOrientationChangedListener;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ScreenOrientationService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public final class ShowModalApiHandler extends AbsShowModalApiHandler {
    public final Map<String, BdpModalConfig.ModalRefreshLayoutCallback> idRefreshCbMap;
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
                        int screenWidth = DevicesUtil.getScreenWidth(getContext().getApplicationContext());
                        int i = options.outHeight;
                        int i2 = options.outWidth;
                        options.inSampleSize = ImageUtil.calculateInSampleSize(i2, i, screenWidth, (int) (((screenWidth * i) * 1.0f) / i2));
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
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.cp.im.com.ha.ui.sho97", "chpatvalandgbit", "java/lang/Exception", ProfileManager.VERSION);
                callbackNoValidImageSrc();
                BdpLogger.e("ShowModalApiHandler", e);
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
        int screenWidth2 = DevicesUtil.getScreenWidth(getContext().getApplicationContext());
        Bitmap bitmapCompressImagePathToBitmap = ((ImageService) getContext().getService(ImageService.class)).compressImagePathToBitmap(imageInfoSync.getPath(), imageInfoSync.getWidth(), imageInfoSync.getHeight(), screenWidth2, (int) (screenWidth2 / 2.0d));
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
        this.supportFormatList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"jpg", "jpeg", "png", "bmp"});
        this.supportFormatListAndroid = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"jpg", "jpeg", "png", "bmp", LiveAudienceAvatarConfig.V2});
        this.idRefreshCbMap = new LinkedHashMap();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui.ShowModalApiHandler$handleApi$listener$1] */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsShowModalApiHandler
    public void handleApi(AbsShowModalApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Bitmap bitmapCheckPathValidAndGetBitmap;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.title;
        String str2 = paramParser.content;
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str)) {
            callbackNoValidContent();
            return;
        }
        String str3 = paramParser.imageSrc;
        if (str3 != null) {
            bitmapCheckPathValidAndGetBitmap = checkPathValidAndGetBitmap(str3);
            if (bitmapCheckPathValidAndGetBitmap == null) {
                return;
            }
        } else {
            bitmapCheckPathValidAndGetBitmap = null;
        }
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        final ?? r3 = new OnScreenOrientationChangedListener() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui.ShowModalApiHandler$handleApi$listener$1
            @Override // com.bytedance.minigame.merge.cpapi.impl.handler.device.OnScreenOrientationChangedListener
            public void onScreenOrientationChanged(int i) {
                BdpModalConfig.ModalRefreshLayoutCallback modalRefreshLayoutCallback = this.this$0.idRefreshCbMap.get(string);
                if (modalRefreshLayoutCallback != null) {
                    modalRefreshLayoutCallback.refresh();
                }
            }
        };
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.setParams(apiInvokeInfo.getJsonParams().toString());
        builder.setTitle(str);
        builder.setContent(str2);
        Boolean bool = paramParser.showCancel;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.showCancel");
        builder.showCancel(bool.booleanValue());
        builder.cancelable(true);
        builder.setCancelText(paramParser.cancelText);
        builder.setCancelColor(paramParser.cancelColor);
        builder.setConfirmText(paramParser.confirmText);
        builder.setConfirmColor(paramParser.confirmColor);
        Boolean bool2 = paramParser.editable;
        Intrinsics.checkNotNullExpressionValue(bool2, "paramParser.editable");
        builder.setEditable(bool2.booleanValue());
        builder.setPlaceholderText(paramParser.placeholderText);
        builder.setOnModalStatusListener(new BdpModalConfig.OnModalStatusListener() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui.ShowModalApiHandler$handleApi$modalConfig$1
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig.OnModalStatusListener
            public void onDismiss() {
                BdpLogger.i("ShowModalApiHandler", "onModalDismiss");
                ((ScreenOrientationService) this.this$0.getContext().getService(ScreenOrientationService.class)).unregisterOnScreenOrientationChangedListener(r3);
                this.this$0.idRefreshCbMap.remove(string);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig.OnModalStatusListener
            public void onShow(BdpModalConfig.ModalRefreshLayoutCallback modalRefreshLayoutCallback) {
                BdpLogger.i("ShowModalApiHandler", "onModalShow");
                ((ScreenOrientationService) this.this$0.getContext().getService(ScreenOrientationService.class)).registerOnScreenOrientationChangedListener(r3);
                if (modalRefreshLayoutCallback != null) {
                    this.this$0.idRefreshCbMap.put(string, modalRefreshLayoutCallback);
                }
            }
        });
        BdpModalConfig modalConfig = builder.build();
        if (bitmapCheckPathValidAndGetBitmap != null) {
            modalConfig.imageBitmap = bitmapCheckPathValidAndGetBitmap;
        }
        BasicUiService basicUiService = (BasicUiService) getContext().getService(BasicUiService.class);
        Intrinsics.checkNotNullExpressionValue(modalConfig, "modalConfig");
        BaseOperateResult baseOperateResultShowModal = basicUiService.showModal(modalConfig, new BdpShowModalCallback() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui.ShowModalApiHandler$handleApi$result$1
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onShow() {
                BdpShowModalCallback.CC.$default$onShow(this);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public void onCancelClick() {
                ShowModalApiHandler showModalApiHandler = this.this$0;
                AbsShowModalApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsShowModalApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.confirm(Boolean.FALSE);
                callbackParamBuilderCreate.cancel(Boolean.TRUE);
                showModalApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public void onConfirmClick() {
                ShowModalApiHandler showModalApiHandler = this.this$0;
                AbsShowModalApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsShowModalApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.confirm(Boolean.TRUE);
                callbackParamBuilderCreate.cancel(Boolean.FALSE);
                showModalApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public void onConfirmClickWithContent(String str4) {
                ShowModalApiHandler showModalApiHandler = this.this$0;
                AbsShowModalApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsShowModalApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.confirm(Boolean.TRUE);
                callbackParamBuilderCreate.cancel(Boolean.FALSE);
                callbackParamBuilderCreate.content(str4);
                showModalApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }
        });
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

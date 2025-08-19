package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.sharedalbum;

import X.AbstractC1671740tUn;
import X.C01G4;
import X.C1728430uyE;
import X.C1735510v9e;
import X.C1754270vdu;
import X.C556930Lm4;
import X.C558580Loj;
import X.C558590Lok;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.widget.photodraweeview.PhotoDraweeView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SharedAlbumPhotoViewHolder extends AbstractC1671740tUn {
    public EncryptUrlModel c;
    public final Lazy d;
    public final C1735510v9e e;
    public final C1728430uyE f;

    @Override // X.AbstractC1671740tUn
    public final int LIZIZ() {
        return R.layout.__res_0x7f0d17e5;
    }

    @Override // X.AbstractC1671740tUn
    public final void LIZJ() {
        View view = (View) this.d.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.051N
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, C051N.class.getName());
                    return LIZ(this, view2);
                }

                public static boolean LIZ(C051N c051n, View view2) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c051n.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.msg3.f.sha84.SharedAlbumPhotoViewHolder$initView$1", "com_ss_android_ugc_aweme_im_sdk_msgdetail_feed_sharedalbum_SharedAlbumPhotoViewHolder$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    c051n.a.getClass();
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }

    @Override // X.AbstractC1671740tUn
    public final void LIZ(C556930Lm4 media) {
        EncryptUrlModel encryptUrlModelLIZ;
        Intrinsics.checkNotNullParameter(media, "media");
        View view = (View) this.d.getValue();
        if (view != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
        C558590Lok c558590LokLJI = media.LJI();
        if (c558590LokLJI != null) {
            encryptUrlModelLIZ = C558580Loj.LIZ(c558590LokLJI);
        } else {
            encryptUrlModelLIZ = null;
        }
        this.c = encryptUrlModelLIZ;
        boolean zUserFrescoImPrivateCache = C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache();
        boolean zUserFrescoImEncryptCache = C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache();
        UrlModel urlModelConvert = EncryptUrlModel.convert(this.c);
        String strLJJII = ImFrescoHelper.LJJII(EncryptUrlModel.convert(this.c, "medium"), zUserFrescoImPrivateCache, zUserFrescoImEncryptCache);
        ImageView imageView = (ImageView) this.d.getValue();
        if (imageView != null) {
            if (urlModelConvert == null) {
                IMLog.LIZJ("imageUrlModel null");
                return;
            }
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(imageView);
            frescoLoadParams.setUrlModel(urlModelConvert);
            frescoLoadParams.setUsePrivate(zUserFrescoImPrivateCache);
            frescoLoadParams.setUseEncrypt(zUserFrescoImEncryptCache);
            frescoLoadParams.setLowUrl(strLJJII);
            frescoLoadParams.setFrescoDisplayListener(this.f);
            if (!C01G4.LIZ(2)) {
                frescoLoadParams.LJIILIIL = this.e;
            }
            frescoLoadParams.setPostprocessor(null);
            frescoLoadParams.LJFF = UIUtils.getScreenWidth(imageView.getContext());
            frescoLoadParams.LJI = UIUtils.getScreenHeight(imageView.getContext());
            frescoLoadParams.LJII = 10240.0f;
            frescoLoadParams.setCallerId("SharedAlbumPhotoViewHolder");
            frescoLoadParams.setAutoPlayAnimations(true);
            frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0v9e] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0uyE] */
    public SharedAlbumPhotoViewHolder(View view, VideoViewHolderProducerParams params) {
        super(view, params);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 474));
        this.e = new BaseRequestListener() { // from class: X.0v9e
            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
                super.onRequestSuccess(imageRequest, str, z);
                this.LIZ.getClass();
            }
        };
        this.f = new BaseControllerListener<ImageInfo>() { // from class: X.0uyE
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
                if (th == null) {
                    th = new Exception();
                }
                IMLog.e("loadImage onFailure", th);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                PhotoDraweeView photoDraweeView;
                ImageInfo imageInfo = (ImageInfo) obj;
                super.onFinalImageSet(str, imageInfo, animatable);
                IMLog.i("loadImage onFinalImageSet");
                if (imageInfo != null) {
                    SimpleDraweeView simpleDraweeView = (SimpleDraweeView) this.LIZ.d.getValue();
                    if ((simpleDraweeView instanceof PhotoDraweeView) && (photoDraweeView = (PhotoDraweeView) simpleDraweeView) != null) {
                        photoDraweeView.update(imageInfo.getWidth(), imageInfo.getHeight());
                    }
                }
            }
        };
    }
}

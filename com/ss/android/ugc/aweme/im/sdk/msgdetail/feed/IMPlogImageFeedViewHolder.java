package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed;

import X.C1671330tU8;
import X.C1671340tU9;
import X.C1728440uyF;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtension;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogImageUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemImageContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.DownloadPicOrVideoUtil;
import com.ss.android.ugc.aweme.im.sdk.widget.photodraweeview.PhotoDraweeView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class IMPlogImageFeedViewHolder extends AbsIMStoryTypeViewHolder {
    public UrlModel r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C1728440uyF f10781t;

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final boolean LIZJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final int LJI() {
        return R.layout.__res_0x7f0d17e0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIILLIIL() {
        new DownloadPicOrVideoUtil().LIZIZ(this.d, this.r, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        Object value = this.s.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener((View) value, new View.OnLongClickListener() { // from class: X.0522
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, AnonymousClass0522.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(AnonymousClass0522 anonymousClass0522, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(anonymousClass0522.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.msg3.f.IMPlogImageFeedViewHolder$initView$1", "com_ss_android_ugc_aweme_im_sdk_msgdetail_feed_IMPlogImageFeedViewHolder$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                anonymousClass0522.a.LJIJ(true);
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIJ(boolean z) {
        AwemeExtension.LJIIJ(this.f, z);
        if (MessageExtKt.LJIIJ(this.c)) {
            AwemeExtension.LJIILIIL(this.f);
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "setSupportImEdit", null);
        }
        if (MessageExtKt.LJIIIZ(this.c)) {
            AwemeExtension.LJIILJJIL(this.f);
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "setSupportMessageIndex", null);
        }
        Aweme aweme = this.f;
        if (aweme != null) {
            AwemeExtension.LJIIJJI(aweme, "edit_media_detail");
        }
        Aweme aweme2 = this.f;
        if (aweme2 != null) {
            AwemeExtension.LJIIIZ(aweme2);
        }
        C1671330tU8 c1671330tU8 = C1671330tU8.LIZ;
        Context context = this.d;
        VideoViewHolderProducerParams videoViewHolderProducerParams = this.a;
        C1671340tU9 c1671340tU9 = new C1671340tU9(context, videoViewHolderProducerParams.LJ, null, videoViewHolderProducerParams.LJIIIIZZ, videoViewHolderProducerParams.LIZLLL.getFeedParamP(), "AbsIMStoryTypeViewHolder", this.a.LJI.LIZ(), this.f, LJII() / 2.0f, LJII() / 2.0f, null, 9380);
        c1671330tU8.getClass();
        C1671330tU8.LIZ(c1671340tU9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0uyF] */
    public IMPlogImageFeedViewHolder(View view, VideoViewHolderProducerParams params) {
        super(view, params);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        this.s = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS865S0100000_34(this, 923));
        this.f10781t = new BaseControllerListener<ImageInfo>() { // from class: X.0uyF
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
                    Object value = this.LIZ.s.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    SimpleDraweeView simpleDraweeView = (SimpleDraweeView) value;
                    if ((simpleDraweeView instanceof PhotoDraweeView) && (photoDraweeView = (PhotoDraweeView) simpleDraweeView) != null) {
                        photoDraweeView.update(imageInfo.getWidth(), imageInfo.getHeight());
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LIZ(Message msg, BaseContent baseContent) {
        String extra;
        Integer intOrNull;
        int iIntValue;
        AIPlogMsgContent aIPlogMsgContent;
        PlogItemImageContent plogItemImageContent;
        PlogElement plogElement;
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.LIZ(msg, baseContent);
        Object value = this.s.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ImageView pictureIv = (ImageView) value;
        Aweme aweme = this.f;
        if (aweme != null && (extra = aweme.getExtra()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(extra)) != null && (iIntValue = intOrNull.intValue()) >= 0) {
            BaseContent baseContent2 = this.e;
            PlogItemBaseContent realContent = null;
            if ((baseContent2 instanceof AIPlogMsgContent) && (aIPlogMsgContent = (AIPlogMsgContent) baseContent2) != null) {
                List<PlogElement> plogElements = aIPlogMsgContent.getPlogElements();
                if (plogElements != null && (plogElement = (PlogElement) CollectionsKt___CollectionsKt.getOrNull(plogElements, iIntValue)) != null) {
                    realContent = plogElement.getRealContent();
                }
                if ((realContent instanceof PlogItemImageContent) && (plogItemImageContent = (PlogItemImageContent) realContent) != null) {
                    Intrinsics.checkNotNullParameter(pictureIv, "pictureIv");
                    PlogImageUrlModel resourceUrl = plogItemImageContent.getResourceUrl();
                    if (resourceUrl != null) {
                        UrlModel urlModel = new UrlModel();
                        urlModel.setUrlList(resourceUrl.getUrlList());
                        urlModel.setUri(resourceUrl.getUri());
                        this.r = urlModel;
                    }
                    FrescoLoadParams frescoLoadParams = new FrescoLoadParams(pictureIv);
                    frescoLoadParams.setUrlModel(this.r);
                    frescoLoadParams.setFrescoDisplayListener(this.f10781t);
                    frescoLoadParams.setCallerId(this.b);
                    frescoLoadParams.setAutoPlayAnimations(true);
                    ImFrescoHelper.loadFresco(frescoLoadParams);
                    return;
                }
                AFLambdaS332S0000000_34.get$arr$(669);
                return;
            }
            return;
        }
        IMLog iMLog = IMLog.LIZ;
    }
}

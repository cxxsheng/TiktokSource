package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related;

import X.C0OXB;
import X.C0OXC;
import X.C0OXI;
import X.C14QQ;
import X.C1886380z4z;
import X.C19871112iA;
import X.C2346411GmK;
import X.C612440NtP;
import X.C623660ORl;
import X.C624550OUw;
import X.InterfaceC20298514Nw;
import X.InterfaceC624370OUe;
import Y.AConsumerS102S0100000_15;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.OptCardUtil;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUISmallPopCard;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$FromSource;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$Scene;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.RelatedInfoManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS476S0000000_14;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class PromotionCardLoadOptUtils {
    public static final HashMap<String, PromotionCardLoadOptUtils> LJIILIIL = new HashMap<>();
    public static final Lazy<C14QQ> LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
    public final Function3<InterfaceC624370OUe, String, Boolean, Observable<ECCurrentPromotion>> LIZ;
    public final int LIZIZ;
    public final InterfaceC20298514Nw LIZJ;
    public volatile boolean LIZLLL;
    public volatile Long LJ;
    public volatile Long LJFF;
    public volatile ECUIPromotion LJI;
    public volatile boolean LJII;
    public volatile Disposable LJIIIIZZ;
    public volatile Function1<? super ECUIPromotion, Unit> LJIIIZ;
    public C2346411GmK LJIIJ;
    public volatile boolean LJIIJJI;
    public WeakReference<Context> LJIIL;

    public static final class Companion {
        public static PromotionCardLoadOptUtils LIZIZ(String roomId) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            HashMap<String, PromotionCardLoadOptUtils> map = PromotionCardLoadOptUtils.LJIILIIL;
            PromotionCardLoadOptUtils promotionCardLoadOptUtils = map.get(roomId);
            if (promotionCardLoadOptUtils == null) {
                PromotionCardLoadOptUtils promotionCardLoadOptUtils2 = new PromotionCardLoadOptUtils(AFLambdaS476S0000000_14.get$arr$(3), PromotionCardLoadOptUtils.LJIILJJIL.getValue());
                map.put(roomId, promotionCardLoadOptUtils2);
                return promotionCardLoadOptUtils2;
            }
            return promotionCardLoadOptUtils;
        }

        public static void LIZJ(ECUIPromotion eCUIPromotion) {
            Unit unit;
            String str;
            String firstUrl;
            try {
                String imageUrl = eCUIPromotion.imageUrl;
                Intrinsics.checkNotNullExpressionValue(imageUrl, "imageUrl");
                C1886380z4z.LJII.getClass();
                C1886380z4z c1886380z4zLIZIZ = C612440NtP.LIZIZ("goods_card_view");
                Priority priority = Priority.IMMEDIATE;
                ImageExtensionsKt.LJJIFFI(null, null, c1886380z4zLIZIZ, imageUrl, null, priority, null, new BaseRequestListener() { // from class: X.0OW1
                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestSuccess(ImageRequest imageRequest, String str2, boolean z) {
                        super.onRequestSuccess(imageRequest, str2, z);
                        OptCardUtil.debug("image", "prefetch success");
                    }

                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestStart(ImageRequest imageRequest, Object obj, String str2, boolean z) {
                        super.onRequestStart(imageRequest, obj, str2, z);
                        OptCardUtil.debug("image", "prefetch start");
                    }
                }, true);
                ECUrlModel eCUrlModel = eCUIPromotion.topIcon;
                if (eCUrlModel != null && (firstUrl = eCUrlModel.getFirstUrl()) != null) {
                    ImageExtensionsKt.LJJIFFI(null, null, C612440NtP.LIZIZ("goods_card_top_up_view"), firstUrl, null, priority, null, new BaseRequestListener() { // from class: X.0OW2
                        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestSuccess(ImageRequest imageRequest, String str2, boolean z) {
                            super.onRequestSuccess(imageRequest, str2, z);
                            OptCardUtil.debug("image", "prefetch success");
                        }

                        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestStart(ImageRequest imageRequest, Object obj, String str2, boolean z) {
                            super.onRequestStart(imageRequest, obj, str2, z);
                            OptCardUtil.debug("image", "prefetch start");
                        }
                    }, true);
                }
                if (!C0OXB.LJIIL) {
                    return;
                }
                String normalBottonIcon = eCUIPromotion.normalBottonIcon;
                Intrinsics.checkNotNullExpressionValue(normalBottonIcon, "normalBottonIcon");
                ImageExtensionsKt.LJJIFFI(null, null, C612440NtP.LIZIZ("goods_card_botton_normal_view"), normalBottonIcon, null, priority, null, new BaseRequestListener() { // from class: X.0OVz
                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestSuccess(ImageRequest imageRequest, String str2, boolean z) {
                        super.onRequestSuccess(imageRequest, str2, z);
                        OptCardUtil.debug("image", "botton prefetch success");
                    }

                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestStart(ImageRequest imageRequest, Object obj, String str2, boolean z) {
                        super.onRequestStart(imageRequest, obj, str2, z);
                        OptCardUtil.debug("image", "botton prefetch start");
                    }
                }, true);
                String qIvIcon = eCUIPromotion.qIvIcon;
                Intrinsics.checkNotNullExpressionValue(qIvIcon, "qIvIcon");
                ImageExtensionsKt.LJJIFFI(null, null, C612440NtP.LIZIZ("goods_card_up_view"), qIvIcon, null, priority, null, new BaseRequestListener() { // from class: X.0OW4
                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestSuccess(ImageRequest imageRequest, String str2, boolean z) {
                        super.onRequestSuccess(imageRequest, str2, z);
                        OptCardUtil.debug("image", "up prefetch success");
                    }

                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestStart(ImageRequest imageRequest, Object obj, String str2, boolean z) {
                        super.onRequestStart(imageRequest, obj, str2, z);
                        OptCardUtil.debug("image", "up prefetch start");
                    }
                }, true);
                ECUISmallPopCard eCUISmallPopCard = eCUIPromotion.smallPopCard;
                if (eCUISmallPopCard == null || (str = eCUISmallPopCard.backgroundImgNew) == null) {
                    unit = null;
                } else {
                    ImageExtensionsKt.LJJIFFI(null, null, C612440NtP.LIZIZ("goods_card_activity_view"), str, null, priority, null, new BaseRequestListener() { // from class: X.0OW6
                        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestSuccess(ImageRequest imageRequest, String str2, boolean z) {
                            super.onRequestSuccess(imageRequest, str2, z);
                            OptCardUtil.debug("image", "activity prefetch success");
                        }

                        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestStart(ImageRequest imageRequest, Object obj, String str2, boolean z) {
                            super.onRequestStart(imageRequest, obj, str2, z);
                            OptCardUtil.debug("image", "activity prefetch start");
                        }
                    }, true);
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.wid.pro30.rel6.pro190", "preimg", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }

        public static void LIZ(int i, Context context) {
            InflateTransaction inflateTransactionAsyncInflate = ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(context, true)).asyncInflate();
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0da7, i, "ec_explain_card_uimodule_above");
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0da5, i, "ec_explain_card_bottom_layout");
            inflateTransactionAsyncInflate.commit();
        }
    }

    public PromotionCardLoadOptUtils(Function3 dataSource, C14QQ monitor) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.LIZ = dataSource;
        this.LIZIZ = 1;
        this.LIZJ = monitor;
    }

    public final void LIZIZ(final String roomId, final String anchorId, final Map eventParams, JSONObject ecomLiveParams) {
        Activity activityByLevel;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(ecomLiveParams, "ecomLiveParams");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("optCardLoadV3Api: ");
        boolean z = C0OXB.LJIIIZ;
        sb.append(z);
        sb.append(",optCardLoadV3Layout: ");
        boolean z2 = C0OXB.LJIIJ;
        sb.append(z2);
        sb.append(",optCardLoadV3Event: ");
        sb.append(C0OXB.LJIIJJI);
        sb.append(",optCardLoadV3Image: ");
        sb.append(C0OXB.LJIIL);
        sb.append("\necomLiveParams: ");
        sb.append(ecomLiveParams);
        sb.append("\n eventParams: ");
        sb.append(GsonProtectorUtils.toJson(C19871112iA.LIZ, eventParams));
        OptCardUtil.debug("roomEnter", StringBuilderCache.release(sb));
        String strOptString = ecomLiveParams.optString("related_info");
        boolean z3 = EntryController.T1;
        RelatedInfoManager relatedInfoManagerLJJLIIIJLLLLLLLZ = ControllerCenter.LJ(roomId, null).LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNull(strOptString);
        relatedInfoManagerLJJLIIIJLLLLLLLZ.LJIIJJI(strOptString, IRelatedInfoManager$FromSource.ENTER_ECOM_LIVE_PARAMS);
        String strLJI = relatedInfoManagerLJJLIIIJLLLLLLLZ.LJI(IRelatedInfoManager$Scene.CARRY_ON_CARD);
        if (strLJI == null) {
            return;
        }
        if (!this.LIZLLL && !this.LJII && this.LJIIIIZZ == null) {
            if (z) {
                final HashMap map = new HashMap();
                Iterator<String> itKeys = ecomLiveParams.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, ecomLiveParams.optString(next));
                }
                InterfaceC624370OUe interfaceC624370OUe = new InterfaceC624370OUe() { // from class: X.0OTa
                    @Override // X.InterfaceC624370OUe
                    public final String LIZ() {
                        return "";
                    }

                    @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
                    public final String broadcastSecId() {
                        return "0";
                    }

                    @Override // X.InterfaceC624370OUe
                    public final boolean isAnchor() {
                        return false;
                    }

                    @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
                    public final String broadcastId() {
                        return anchorId;
                    }

                    @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
                    public final String roomId() {
                        return roomId;
                    }

                    @Override // X.InterfaceC624370OUe
                    public final String LIZIZ() {
                        return ControllerCenter.LIZLLL(roomId, null).LJJIZ();
                    }

                    @Override // X.InterfaceC624370OUe
                    public final String getGroupId() {
                        return eventParams.get("group_id");
                    }

                    @Override // X.InterfaceC624370OUe
                    public final String LIZJ(String carrierType) {
                        Intrinsics.checkNotNullParameter(carrierType, "carrierType");
                        ECEventUtilsV2 eCEventUtilsV2 = ECEventUtilsV2.LIZ;
                        Map<String, String> map2 = eventParams;
                        Map<String, String> map3 = map;
                        String strLIZJ = C0OTZ.LIZJ(map3);
                        eCEventUtilsV2.getClass();
                        return ECEventUtilsV2.LIZIZ(carrierType, null, null, strLIZJ, map2, map3);
                    }
                };
                this.LIZLLL = true;
                this.LJ = Long.valueOf(SystemClock.elapsedRealtime());
                this.LJIIIIZZ = this.LIZ.invoke(interfaceC624370OUe, strLJI, Boolean.FALSE).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS237S0300000_14(this, (PromotionCardLoadOptUtils) map, (Map<String, String>) interfaceC624370OUe, (InterfaceC624370OUe) 28), 316), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 724), 316));
                return;
            }
            return;
        }
        if (z2 && !this.LJIIJJI && (activityByLevel = ECAppInfoService.INSTANCE.getActivityByLevel(0)) != null) {
            this.LJIIJJI = true;
            this.LJIIL = new WeakReference<>(activityByLevel);
            Companion.LIZ(this.LIZIZ, activityByLevel);
        }
    }

    public final void LIZ(Context context, C624550OUw liveRoomInfo, C2346411GmK ecContext, C0OXI c0oxi, String str) {
        boolean z;
        Context context2;
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        Intrinsics.checkNotNullParameter(liveRoomInfo, "liveRoomInfo");
        if (ECLiveABUtils.INSTANCE.getENABLE_KMP_POP_CARD()) {
            return;
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveCardLoad");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload related card, is instant = ");
        if (c0oxi != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (c0oxi != null) {
            c0oxi.LIZJ(ecContext, liveRoomInfo, str);
            return;
        }
        if (str == null || !C0OXC.LJFF) {
            return;
        }
        if (!this.LIZLLL && !this.LJII) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("request=");
            sb2.append(C0OXC.LJII);
            sb2.append(" bind=");
            sb2.append(C0OXC.LJIIIIZZ);
            sb2.append(" show=");
            sb2.append(C0OXC.LJIIIZ);
            sb2.append(" CardDoFrame=");
            sb2.append(C0OXC.LJIIJ);
            sb2.append(" PicPreload=");
            sb2.append(C0OXC.LJIIJJI);
            sb2.append(" PicDoFrame=");
            sb2.append(C0OXC.LJIIL);
            OptCardUtil.debug(null, StringBuilderCache.release(sb2));
            this.LIZLLL = true;
            this.LIZJ.LJ(ecContext.el1().getValue());
            Disposable disposableSubscribe = this.LIZ.invoke(liveRoomInfo, str, Boolean.TRUE).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS487S0200000_14(this, ecContext, 44), 316), new AConsumerS102S0100000_15((Function1) new ALambdaS487S0200000_14(this, ecContext, 45), 316));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C623660ORl.LIZ(disposableSubscribe, ecContext.cl1().getValue());
        }
        this.LJIIJ = ecContext;
        if (context != null) {
            if (C0OXB.LJIIJ) {
                WeakReference<Context> weakReference = this.LJIIL;
                if (weakReference != null) {
                    context2 = weakReference.get();
                } else {
                    context2 = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(context2, context);
                this.LIZJ.LIZJ(ecContext.el1().getValue(), zAreEqual);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("async layout same: ");
                sb3.append(zAreEqual);
                OptCardUtil.debug(null, StringBuilderCache.release(sb3));
                if (!this.LJIIJJI || !zAreEqual) {
                    Companion.LIZ(this.LIZIZ, context);
                    return;
                }
                return;
            }
            Companion.LIZ(this.LIZIZ, context);
        }
    }
}

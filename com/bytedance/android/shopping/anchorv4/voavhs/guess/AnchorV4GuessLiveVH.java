package com.bytedance.android.shopping.anchorv4.voavhs.guess;

import X.C0CS9;
import X.C1886380z4z;
import X.C326810Ckm;
import X.C332610Cu8;
import X.C332620Cu9;
import X.C334360Cwx;
import X.C334380Cwz;
import X.C334460Cx7;
import X.C337620D5h;
import X.C347140DcT;
import X.C357840Dtj;
import X.InterfaceC337720D5r;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.SpanUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.widget.RoundedLinearLayout;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.AdInfoStruct;
import com.bytedance.android.ec.model.response.anchorv3.ProductDiscountPrice;
import com.bytedance.android.ec.model.response.anchorv3.PromotionMarketFloor;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrice;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardLiveStruct;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardProductStruct;
import com.bytedance.android.shopping.anchorv3.view.AnchorV3GuessULikeFeedbackView;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.GULShowManager;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter;
import com.bytedance.android.shopping.widget.PriceView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class AnchorV4GuessLiveVH extends C334360Cwx implements InterfaceC337720D5r {
    public final ViewGroup g;
    public final CompositeDisposable h;
    public final RecyclerView.Adapter<?> i;
    public final RecyclerView j;
    public final GULShowManager k;
    public final AnchorV4VM l;

    /* renamed from: m, reason: collision with root package name */
    public final int f7061m;
    public final int n;

    @Override // X.C334360Cwx, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC337720D5r
    public final int J() {
        return this.f7061m;
    }

    @Override // X.InterfaceC337720D5r
    public final int LLLFZ() {
        return this.n;
    }

    @Override // X.C334360Cwx, X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC337720D5r
    public final void LJJIIZI() {
        C334380Cwz c334380Cwz;
        C334380Cwz c334380Cwz2;
        C332620Cu9 c332620Cu9;
        View view = this.itemView;
        if (view instanceof C334380Cwz) {
            c334380Cwz = (C334380Cwz) view;
        } else {
            c334380Cwz = null;
        }
        if (c334380Cwz != null) {
            AnchorV3GuessULikeFeedbackView anchorV3GuessULikeFeedbackView = (AnchorV3GuessULikeFeedbackView) c334380Cwz.LIZ(R.id.apn);
            if (anchorV3GuessULikeFeedbackView.v) {
                RecyclerView recyclerView = anchorV3GuessULikeFeedbackView.a;
                if (recyclerView != null) {
                    recyclerView.removeOnScrollListener(anchorV3GuessULikeFeedbackView.f7033t);
                }
                RecyclerView recyclerView2 = anchorV3GuessULikeFeedbackView.a;
                if (recyclerView2 != null) {
                    recyclerView2.removeOnItemTouchListener(anchorV3GuessULikeFeedbackView.u);
                }
                anchorV3GuessULikeFeedbackView.v = false;
            }
        }
        if (((C332620Cu9) getItem()).LIZ() != null) {
            View view2 = this.itemView;
            if ((view2 instanceof C334380Cwz) && (c334380Cwz2 = (C334380Cwz) view2) != null && c334380Cwz2.j && (c332620Cu9 = c334380Cwz2.c) != null && c332620Cu9.LIZ() != null) {
                c334380Cwz2.j = false;
                c334380Cwz2.i = true;
            }
        }
    }

    @Override // X.InterfaceC337720D5r
    public final void onShow() {
        C334380Cwz c334380Cwz;
        C334380Cwz c334380Cwz2;
        C332620Cu9 c332620Cu9;
        AdInfoStruct adInfoStructLIZ;
        View view = this.itemView;
        if (view instanceof C334380Cwz) {
            c334380Cwz = (C334380Cwz) view;
        } else {
            c334380Cwz = null;
        }
        if (c334380Cwz != null) {
            AnchorV3GuessULikeFeedbackView anchorV3GuessULikeFeedbackView = (AnchorV3GuessULikeFeedbackView) c334380Cwz.LIZ(R.id.apn);
            if (!anchorV3GuessULikeFeedbackView.v) {
                RecyclerView recyclerView = anchorV3GuessULikeFeedbackView.a;
                if (recyclerView != null) {
                    recyclerView.addOnScrollListener(anchorV3GuessULikeFeedbackView.f7033t);
                }
                RecyclerView recyclerView2 = anchorV3GuessULikeFeedbackView.a;
                if (recyclerView2 != null) {
                    recyclerView2.addOnItemTouchListener(anchorV3GuessULikeFeedbackView.u);
                }
                anchorV3GuessULikeFeedbackView.v = true;
            }
        }
        if (((C332620Cu9) getItem()).LIZ() != null) {
            View view2 = this.itemView;
            if ((view2 instanceof C334380Cwz) && (c334380Cwz2 = (C334380Cwz) view2) != null && c334380Cwz2.i && (c332620Cu9 = c334380Cwz2.c) != null && (adInfoStructLIZ = c332620Cu9.LIZ()) != null) {
                c334380Cwz2.i = false;
                c334380Cwz2.j = true;
                SystemClock.elapsedRealtime();
                C334460Cx7 c334460Cx7 = C334460Cx7.LIZ;
                C332620Cu9 c332620Cu92 = c334380Cwz2.c;
                c334460Cx7.getClass();
                C334460Cx7.LIZIZ("show", c332620Cu92, null, null);
                C334460Cx7.LIZJ("show", adInfoStructLIZ);
            }
        }
    }

    @Override // X.C334360Cwx, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final /* bridge */ /* synthetic */ void onBind(C332620Cu9 c332620Cu9) {
        onBind(c332620Cu9);
    }

    @Override // X.C334360Cwx
    /* renamed from: i2 */
    public final void onBind(C332620Cu9 item) throws Resources.NotFoundException {
        String uid;
        String roomId;
        String productId;
        String string;
        Object obj;
        String str;
        JSONObject jSONObjectOrNull;
        Integer status;
        final C334380Cwz c334380Cwz;
        Boolean boolValueOf;
        ECUrlModel cover;
        String title;
        PromotionProductPrice price;
        Long lValueOf;
        ECUrlModel icon;
        ECUrlModel avatar;
        String nickName;
        List<String> relationTags;
        String str2;
        String liveDescription;
        boolean zAreEqual;
        ECUrlModel liveIcon;
        LinearLayout.LayoutParams layoutParams;
        ECUrlModel avatar2;
        Long number;
        String nickName2;
        Intrinsics.checkNotNullParameter(item, "item");
        this.f = item;
        View view = this.itemView;
        if ((view instanceof C334380Cwz) && (c334380Cwz = (C334380Cwz) view) != null) {
            CompositeDisposable compositeDisposable = this.h;
            RecyclerView.Adapter<?> adapter = this.i;
            RecyclerView recyclerView = this.j;
            String requestId = item.getRequestId();
            ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(this, 437);
            String str3 = this.c.vl1().LIZIZ;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            C332610Cu8 logAction = this.e;
            int i = item.k;
            CommonMeta commonMetaBl1 = this.l.bl1();
            if (commonMetaBl1 != null) {
                boolValueOf = Boolean.valueOf(commonMetaBl1.getEnablePDPOptimize());
            } else {
                boolValueOf = null;
            }
            boolean zLJIIIIZZ = C337620D5h.LJIIIIZZ(boolValueOf);
            boolean zLJJIJ = BusinessSample.LJJIJ();
            long jLongValue = 0;
            Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(logAction, "logAction");
            c334380Cwz.c = item;
            c334380Cwz.e = logAction;
            c334380Cwz.f = requestId;
            c334380Cwz.g = str3;
            c334380Cwz.h = 0L;
            c334380Cwz.k = i;
            if (zLJJIJ) {
                ItemCardLiveStruct itemCardLiveStructLIZIZ = item.LIZIZ();
                c334380Cwz.LIZ(R.id.apv).setVisibility(8);
                c334380Cwz.LIZ(R.id.apm).setVisibility(0);
                int dimensionPixelOffset = c334380Cwz.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702a4);
                GenericDraweeView genericDraweeView = (GenericDraweeView) c334380Cwz.LIZ(R.id.apl);
                if (itemCardLiveStructLIZIZ != null) {
                    avatar2 = itemCardLiveStructLIZIZ.getAvatar();
                } else {
                    avatar2 = null;
                }
                ECFrescoHelper.bindImage(genericDraweeView, avatar2, dimensionPixelOffset, dimensionPixelOffset);
                TextView textView = (TextView) c334380Cwz.LIZ(R.id.aq__res_0x7f0a094b);
                if (itemCardLiveStructLIZIZ != null && (nickName2 = itemCardLiveStructLIZIZ.getNickName()) != null) {
                    str4 = nickName2;
                }
                textView.setText(str4);
                TextView textView2 = (TextView) c334380Cwz.LIZ(R.id.aq__res_0x7f0a094a);
                if (itemCardLiveStructLIZIZ != null && (number = itemCardLiveStructLIZIZ.getNumber()) != null) {
                    jLongValue = number.longValue();
                }
                textView2.setText(String.valueOf(jLongValue));
            } else {
                ItemCardProductStruct itemCardProductStructLJFF = item.LJFF();
                c334380Cwz.LIZ(R.id.apv).setVisibility(0);
                c334380Cwz.LIZ(R.id.apm).setVisibility(8);
                if (itemCardProductStructLJFF != null && itemCardProductStructLJFF.getCover() != null) {
                    ImageExtensionsKt.LJJIIZ((GenericDraweeView) c334380Cwz.LIZ(R.id.aqm), new C1886380z4z("ec_detail", "ec_recommend_product_image"));
                }
                GenericDraweeView genericDraweeView2 = (GenericDraweeView) c334380Cwz.LIZ(R.id.aqm);
                if (itemCardProductStructLJFF != null) {
                    cover = itemCardProductStructLJFF.getCover();
                } else {
                    cover = null;
                }
                ECFrescoHelper.bindImage(genericDraweeView2, cover, c334380Cwz.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702ab), c334380Cwz.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702ab));
                Disposable disposable = c334380Cwz.b;
                if (disposable != null) {
                    compositeDisposable.remove(disposable);
                }
                ArrayList arrayList = new ArrayList();
                if (itemCardProductStructLJFF != null) {
                    PromotionMarketFloor platformTextActivity = itemCardProductStructLJFF.getPlatformTextActivity();
                    if (platformTextActivity != null && (icon = platformTextActivity.getIcon()) != null) {
                        arrayList.add(icon);
                    }
                    ECUrlModel productIcon = itemCardProductStructLJFF.getProductIcon();
                    if (productIcon != null) {
                        arrayList.add(productIcon);
                    }
                }
                SpanUtil spanUtil = SpanUtil.INSTANCE;
                if (itemCardProductStructLJFF != null) {
                    title = itemCardProductStructLJFF.getTitle();
                } else {
                    title = null;
                }
                Disposable disposableBuildPicturesTextSpan = spanUtil.buildPicturesTextSpan(arrayList, title, 4.0f, 16.0f, (TextView) c334380Cwz.LIZ(R.id.arb), null);
                if (disposableBuildPicturesTextSpan != null) {
                    c334380Cwz.b = disposableBuildPicturesTextSpan;
                    compositeDisposable.add(disposableBuildPicturesTextSpan);
                }
                if (itemCardProductStructLJFF != null && (price = itemCardProductStructLJFF.getPrice()) != null) {
                    ProductDiscountPrice discountPrice = price.getDiscountPrice();
                    if (discountPrice != null) {
                        lValueOf = Long.valueOf(discountPrice.getPrice());
                    } else {
                        lValueOf = null;
                    }
                    Long minPrice = price.getMinPrice();
                    if (minPrice != null) {
                        long jLongValue2 = minPrice.longValue();
                        if (lValueOf != null && lValueOf.longValue() < jLongValue2 && lValueOf.longValue() > 0) {
                            ((PriceView) c334380Cwz.LIZ(R.id.aq5)).setPriceText(C347140DcT.LJ(lValueOf.longValue()));
                        } else {
                            ((PriceView) c334380Cwz.LIZ(R.id.aq5)).setPriceText(C347140DcT.LJ(jLongValue2));
                        }
                    }
                }
                TimonTransmit.android_view_View_post(c334380Cwz.LIZ(R.id.aq5), new Runnable() { // from class: X.0Cx8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        int width = c334380Cwz.LIZ(R.id.apv).getWidth() - c334380Cwz.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702a5);
                        c334380Cwz.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702b4);
                        c334380Cwz.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702b6);
                        c334380Cwz.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702a6);
                        ((com.bytedance.android.ec.core.widget.price.PriceView) c334380Cwz.LIZ(R.id.aq5)).setMaxWidth(width);
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c334380Cwz.LIZ(R.id.aqk), new View.OnClickListener() { // from class: X.0549
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, AnonymousClass0549.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(AnonymousClass0549 anonymousClass0549, View view2) {
                        C334380Cwz c334380Cwz2 = c334380Cwz;
                        c334380Cwz2.d = "click";
                        String simpleName = null;
                        ((AnchorV3GuessULikeFeedbackView) c334380Cwz2.LIZ(R.id.apn)).H1(c334380Cwz, null, true);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(anonymousClass0549.toString());
                                sb.append(',');
                                if (view2 != null) {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.AnchorV3GuessULikeLiveView$bindProductInfo$8", "com_bytedance_android_shopping_anchorv3_view_AnchorV3GuessULikeLiveView$bindProductInfo$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            final ItemCardLiveStruct itemCardLiveStructLIZIZ2 = item.LIZIZ();
            TimonTransmit.android_view_View_post(c334380Cwz.LIZ(R.id.apt), new Runnable() { // from class: X.0Cx6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ECUrlModel cover2;
                    RelativeLayout.LayoutParams layoutParams2;
                    ItemCardLiveStruct itemCardLiveStruct = itemCardLiveStructLIZIZ2;
                    if (itemCardLiveStruct != null && (cover2 = itemCardLiveStruct.getCover()) != null) {
                        C334380Cwz c334380Cwz2 = c334380Cwz;
                        ViewGroup.LayoutParams layoutParams3 = c334380Cwz2.LIZ(R.id.aqj).getLayoutParams();
                        if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                            int width = (int) ((c334380Cwz2.getWidth() * 3.0f) / 2);
                            layoutParams2.height = width;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c334380Cwz2.LIZ(R.id.aqj), layoutParams2);
                            ECFrescoHelper.bindImage((GenericDraweeView) c334380Cwz2.LIZ(R.id.aqj), cover2, c334380Cwz2.getWidth(), width);
                        }
                    }
                }
            });
            if (zLJJIJ) {
                c334380Cwz.LIZ(R.id.aoq).setVisibility(8);
            } else {
                c334380Cwz.LIZ(R.id.aoq).setVisibility(0);
                GenericDraweeView genericDraweeView3 = (GenericDraweeView) c334380Cwz.LIZ(R.id.aqd);
                if (itemCardLiveStructLIZIZ2 != null) {
                    avatar = itemCardLiveStructLIZIZ2.getAvatar();
                } else {
                    avatar = null;
                }
                ECFrescoHelper.bindImage(genericDraweeView3, avatar, c334380Cwz.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702a4), c334380Cwz.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702a4));
                TextView textView3 = (TextView) c334380Cwz.LIZ(R.id.aqy);
                if (itemCardLiveStructLIZIZ2 != null) {
                    nickName = itemCardLiveStructLIZIZ2.getNickName();
                } else {
                    nickName = null;
                }
                textView3.setText(nickName);
            }
            if (!zLJJIJ && itemCardLiveStructLIZIZ2 != null && (relationTags = itemCardLiveStructLIZIZ2.getRelationTags()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) relationTags)) != null) {
                c334380Cwz.LIZ(R.id.aqs).setVisibility(0);
                ((TextView) c334380Cwz.LIZ(R.id.aqs)).setText(str2);
            } else {
                c334380Cwz.LIZ(R.id.aqs).setVisibility(8);
            }
            TextView textView4 = (TextView) c334380Cwz.LIZ(R.id.ara);
            if (itemCardLiveStructLIZIZ2 != null) {
                liveDescription = itemCardLiveStructLIZIZ2.getLiveDescription();
            } else {
                liveDescription = null;
            }
            textView4.setText(liveDescription);
            if (itemCardLiveStructLIZIZ2 != null && (liveIcon = itemCardLiveStructLIZIZ2.getLiveIcon()) != null) {
                ((ImageView) c334380Cwz.LIZ(R.id.apq)).setVisibility(0);
                ViewGroup.LayoutParams layoutParams2 = c334380Cwz.LIZ(R.id.apq).getLayoutParams();
                if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.width = C357840Dtj.LIZIZ(Integer.valueOf(liveIcon.getWidth()));
                    layoutParams.height = C357840Dtj.LIZIZ(Integer.valueOf(liveIcon.getHeight()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c334380Cwz.LIZ(R.id.apq), layoutParams);
                }
                ECFrescoHelper.bindImage((GenericDraweeView) c334380Cwz.LIZ(R.id.apq), liveIcon, C357840Dtj.LIZIZ(Integer.valueOf(liveIcon.getWidth())), C357840Dtj.LIZIZ(Integer.valueOf(liveIcon.getHeight())));
            } else {
                ((ImageView) c334380Cwz.LIZ(R.id.apq)).setVisibility(8);
            }
            ((LottieAnimationView) c334380Cwz.LIZ(R.id.apr)).setAnimation("ec_commerce_recommend_live_anim.json");
            ((LottieAnimationView) c334380Cwz.LIZ(R.id.apr)).playAnimation();
            ((AnchorV3GuessULikeFeedbackView) c334380Cwz.LIZ(R.id.apn)).D1(item, new Function0<String>() { // from class: com.bytedance.android.shopping.anchorv3.view.AnchorV3GuessULikeLiveView$fill$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    return c334380Cwz.d;
                }
            }, recyclerView, adapter, false, logAction, aLambdaS838S0100000_7);
            AdInfoStruct adInfoStructLIZ = item.LIZ();
            if (zLJJIJ) {
                if (adInfoStructLIZ != null) {
                    zAreEqual = Intrinsics.areEqual(adInfoStructLIZ.getShowAdTag(), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                if (zAreEqual) {
                    c334380Cwz.LIZ(R.id.aq_).setVisibility(0);
                } else {
                    c334380Cwz.LIZ(R.id.aq_).setVisibility(8);
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c334380Cwz, R.id.wsh);
                if (adInfoStructLIZ != null && Intrinsics.areEqual(adInfoStructLIZ.getShowAdTag(), Boolean.TRUE)) {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                } else {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
            }
            if (zLJIIIIZZ) {
                ((RoundedLinearLayout) c334380Cwz.LIZ(R.id.app)).setRadius(C357840Dtj.LIZIZ(8));
            }
        }
        GULShowManager gULShowManager = this.k;
        gULShowManager.getClass();
        gULShowManager.LIZ.add(this);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        this.e.LIZ("show_ecom_card", null, null, false);
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.c;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            Pair[] pairArr = new Pair[7];
            ItemCardLiveStruct itemCardLiveStructLIZIZ3 = item.LIZIZ();
            if (itemCardLiveStructLIZIZ3 != null) {
                uid = itemCardLiveStructLIZIZ3.getUid();
            } else {
                uid = null;
            }
            pairArr[0] = TuplesKt.to("anchor_id", uid);
            ItemCardLiveStruct itemCardLiveStructLIZIZ4 = item.LIZIZ();
            if (itemCardLiveStructLIZIZ4 != null) {
                roomId = itemCardLiveStructLIZIZ4.getRoomId();
            } else {
                roomId = null;
            }
            pairArr[1] = TuplesKt.to("room_id", roomId);
            ItemCardProductStruct itemCardProductStructLJFF2 = item.LJFF();
            if (itemCardProductStructLJFF2 != null) {
                productId = itemCardProductStructLJFF2.getProductId();
            } else {
                productId = null;
            }
            pairArr[2] = TuplesKt.to("product_id", productId);
            ItemCardLiveStruct itemCardLiveStructLIZIZ5 = item.LIZIZ();
            if (itemCardLiveStructLIZIZ5 == null || (status = itemCardLiveStructLIZIZ5.getStatus()) == null || (string = status.toString()) == null) {
                string = "0";
            }
            pairArr[3] = TuplesKt.to("live_status", string);
            pairArr[4] = TuplesKt.to("enter_from_merge", "guessyoulike_product_detail");
            pairArr[5] = TuplesKt.to("enter_method", "native");
            LinkedTreeMap<String, Object> linkedTreeMapIm1 = this.c.im1();
            if (linkedTreeMapIm1 != null) {
                obj = linkedTreeMapIm1.get("entrance_info");
            } else {
                obj = null;
            }
            if ((obj instanceof String) && (str = (String) obj) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str)) != null) {
                jSONObjectOrNull.remove("creative_id");
                jSONObjectOrNull.remove("is_other_channel");
                jSONObjectOrNull.remove("log_extra");
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
            }
            pairArr[6] = TuplesKt.to("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            C334360Cwx.h2(item.LIZ(), Integer.valueOf(item.k), mapMutableMapOf);
            anchorV4TrackerImplLIZIZ.LIZLLL = mapMutableMapOf;
            anchorV4TrackerImplLIZIZ.LIZ("livesdk_live_show", true, "", false, null);
        }
    }

    @Override // X.C334360Cwx, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final /* bridge */ /* synthetic */ void onBind(C332620Cu9 c332620Cu9, int i, List list) {
        onBind(c332620Cu9, i, list);
    }

    @Override // X.C334360Cwx
    /* renamed from: j2 */
    public final void onBind(C332620Cu9 item, int i, List<Object> list) {
        C334380Cwz c334380Cwz;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        if (list != null && list.contains("hide_feedback")) {
            View view = this.itemView;
            if ((view instanceof C334380Cwz) && (c334380Cwz = (C334380Cwz) view) != null) {
                ((AnchorV3GuessULikeFeedbackView) c334380Cwz.LIZ(R.id.apn)).H1(c334380Cwz, "4", false);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AnchorV4GuessLiveVH(ViewGroup viewGroup, VisibleLogManager logManager, CompositeDisposable compositeDisposable, AnchorV4Adapter adapter, RecyclerView recyclerView, GULShowManager gulShowManager, AnchorV4VM viewModel) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(gulShowManager, "gulShowManager");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C0CS9 c0cs9 = C334380Cwz.l;
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c0cs9.getClass();
        super(new C334380Cwz(context), logManager, recyclerView, viewModel);
        this.g = viewGroup;
        this.h = compositeDisposable;
        this.i = adapter;
        this.j = recyclerView;
        this.k = gulShowManager;
        this.l = viewModel;
        this.f7061m = ((int) UIUtils.dip2Px(this.itemView.getContext(), 132.0f)) - ScreenUtils.getStatusBarHeightNew();
        this.n = (int) UIUtils.dip2Px(this.itemView.getContext(), 60.0f);
    }
}

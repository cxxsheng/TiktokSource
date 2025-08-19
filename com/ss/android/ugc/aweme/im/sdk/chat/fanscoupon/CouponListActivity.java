package com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon;

import X.C0BCN;
import X.C0M19;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2239161Cdj;
import X.C2239201Cdn;
import X.InterfaceC1512505pI;
import X.InterfaceC1847080y3b;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.CouponDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.ProductDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.ShopDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.CouponStatusInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.CouponStatusResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.FansGroupCouponApi;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CouponListActivity extends BaseImSlideActivity implements InterfaceC1512505pI {
    public C2239201Cdn h;
    public Map<Integer, View> d = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 211));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 209));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 210));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 212));
    public long j = -1;
    public long k = -1;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "coupon_list";
    }

    public final C2239161Cdj X3() {
        return (C2239161Cdj) this.i.getValue();
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        X3().kl1(true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        X3().ll1(false);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.fan8.CouponListActivity", "com_ss_android_ugc_aweme_im_sdk_chat_fanscoupon_CouponListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.cha.fan8.CouponListActivity", "com_ss_android_ugc_aweme_im_sdk_chat_fanscoupon_CouponListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Z3() {
        DmtDefaultView dmtDefaultView = new DmtDefaultView(this, null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
        builder.title(R.string.__res_0x7f1142f5);
        builder.desc(R.string.__res_0x7f1142f6);
        builder.LIZLLL(R.drawable.__res_0x7f0840be);
        dmtDefaultView.setStatus(builder.build());
        DmtStatusView dmtStatusView = (DmtStatusView) this.g.getValue();
        DmtStatusView.Builder builder2 = new DmtStatusView.Builder(this);
        builder2.setEmptyView(dmtDefaultView);
        dmtStatusView.setBuilder(builder2);
        ((DmtStatusView) this.g.getValue()).reset();
        ((DmtStatusView) this.g.getValue()).showEmpty();
        ((View) this.g.getValue()).setVisibility(0);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.d).get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.d.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
    
        if (r20.getCouponStatus() == 5) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y3(com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.CouponDetail r20) {
        /*
            r19 = this;
            r3 = 1
            r7 = 0
            r2 = r20
            r4 = r19
            if (r2 == 0) goto Ld5
            int r0 = r2.getCouponStatus()
            if (r0 != r3) goto Ld2
            r0 = 1
        Lf:
            r6 = 5
            if (r0 != 0) goto Lce
            if (r2 == 0) goto Ld5
            int r0 = r2.getCouponStatus()
            if (r0 != r6) goto Ld5
        L1a:
            java.lang.String r0 = r2.getUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lc7
            X.1Cdj r5 = r4.X3()
            r5.getClass()
            java.lang.String r0 = r2.getCouponMetaId()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L50
            int r0 = r2.getCouponStatus()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L50
            int r0 = r1.intValue()
            if (r0 == r6) goto L4b
            int r0 = r1.intValue()
            if (r0 != r3) goto L50
        L4b:
            java.util.ArrayList<com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.CouponDetail> r0 = r5.l
            r0.add(r2)
        L50:
            java.lang.String r1 = r2.getUrl()
            java.lang.String r0 = "coupon_list"
            X.C1726060uuP.LIZIZ(r1, r0)
            X.14qf r5 = X.C1723450uqC.LIZ()
            long r0 = r4.j
            java.lang.String r0 = java.lang.String.valueOf(r0)
            com.bytedance.im.core.model.Conversation r5 = r5.LJII(r0)
            java.lang.String r8 = "fansgroup_coupon_forward"
            com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.ProductDetail r0 = r2.getProductDetail()
            java.lang.String r15 = ""
            if (r0 == 0) goto L77
            java.lang.String r9 = r0.getProductId()
            if (r9 != 0) goto L78
        L77:
            r9 = r15
        L78:
            com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.ShopDetail r0 = r2.getShopDetail()
            if (r0 == 0) goto L84
            java.lang.String r10 = r0.getShopId()
            if (r10 != 0) goto L85
        L84:
            r10 = r15
        L85:
            java.lang.String r11 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJJZ(r5)
            java.lang.String r12 = r2.getCouponMetaId()
            if (r12 != 0) goto L90
            r12 = r15
        L90:
            long r0 = r4.j
            java.lang.String r13 = java.lang.String.valueOf(r0)
            if (r5 == 0) goto Lcb
            boolean r0 = r5.isSingleChat()
            if (r0 != r3) goto Lcb
            java.lang.String r14 = "private"
        La0:
            if (r5 == 0) goto Lac
            boolean r0 = r5.isGroupChat()
            if (r0 != r3) goto Lac
            java.lang.String r15 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJLZIJ(r5)
        Lac:
            java.lang.String r16 = "coupon_page"
            int r0 = r2.getCouponStatus()
            java.lang.String r17 = java.lang.String.valueOf(r0)
            int r0 = r2.getCouponType()
            boolean r0 = X.C577110MdW.LIZ(r0)
            if (r0 == 0) goto Lc8
            java.lang.String r18 = "product"
        Lc2:
            r6 = 80
            X.C1848800y6N.LJJJJ(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
        Lc7:
            return
        Lc8:
            java.lang.String r18 = "shop"
            goto Lc2
        Lcb:
            java.lang.String r14 = "group"
            goto La0
        Lce:
            if (r2 == 0) goto Lc7
            goto L1a
        Ld2:
            r0 = 0
            goto Lf
        Ld5:
            X.0MdX r1 = X.C577120MdX.LIZ
            if (r2 == 0) goto Le8
            int r0 = r2.getCouponStatus()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        Le1:
            r1.getClass()
            X.C577120MdX.LJIIIIZZ(r4, r0)
            return
        Le8:
            r0 = 0
            goto Le1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.CouponListActivity.Y3(com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.CouponDetail):void");
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.1Cdk] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.1Cdn] */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = CouponListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1639);
        this.j = getIntent().getLongExtra("group_id", -1L);
        this.k = getIntent().getLongExtra("read_index", -1L);
        C2239161Cdj c2239161CdjX3 = X3();
        long j = this.j;
        long j2 = this.k;
        c2239161CdjX3.getClass();
        c2239161CdjX3.g = j;
        c2239161CdjX3.f = j2;
        c2239161CdjX3.e = this;
        X3().cl1(this, C0M19.LIZ(AFLambdaS346S0000000_48.get$arr$(267), new ALambdaS932S0100000_48(this, 185), new ALambdaS984S0100000_48(this, 28)), C0M19.LIZ(new ALambdaS879S0100000_48(this, 208), new ALambdaS932S0100000_48(this, 186), new ALambdaS984S0100000_48(this, 29)), null);
        X3().ll1(true);
        ((RecyclerView) this.f.getValue()).setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.h = new BaseAdapter<CouponDetail>(this.j, new C0BCN() { // from class: X.1Cdk
            @Override // X.C0BCN
            public final void LIZ(CouponDetail couponDetail) {
                this.LIZ.Y3(couponDetail);
            }

            @Override // X.C0BCN
            public final void LIZIZ(final CouponDetail couponDetail) throws Throwable {
                String couponMetaId;
                String couponMetaId2;
                if (couponDetail != null && couponDetail.getCouponStatus() == 5) {
                    final C2239161Cdj c2239161CdjX32 = this.LIZ.X3();
                    long serverMessageId = 0;
                    if (c2239161CdjX32.g >= 0) {
                        if (couponDetail != null) {
                            couponMetaId = couponDetail.getCouponMetaId();
                        } else {
                            couponMetaId = null;
                        }
                        if (!TextUtils.isEmpty(couponMetaId)) {
                            FansGroupCouponApi fansGroupCouponApi = (FansGroupCouponApi) C1831510xeU.LIZ(FansGroupCouponApi.class);
                            long j3 = c2239161CdjX32.g;
                            C577130MdY c577130MdY = new C577130MdY();
                            if (couponDetail == null || (couponMetaId2 = couponDetail.getCouponMetaId()) == null) {
                                couponMetaId2 = "";
                            }
                            c577130MdY.LIZ(couponMetaId2);
                            if (couponDetail != null) {
                                serverMessageId = couponDetail.getServerMessageId();
                            }
                            c577130MdY.LIZIZ(serverMessageId);
                            Single.fromObservable(fansGroupCouponApi.applyCoupon(j3, GsonUtil.LJIIJJI(c577130MdY), 0)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<CouponStatusResponse>() { // from class: X.1Cdl
                                @Override // io.reactivex.SingleObserver
                                public final void onSubscribe(Disposable d) {
                                    Intrinsics.checkNotNullParameter(d, "d");
                                }

                                @Override // io.reactivex.SingleObserver
                                public final void onError(Throwable e) {
                                    String couponMetaId3;
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    C398470Fd4.LIZ(c2239161CdjX32.e, "");
                                    String str = c2239161CdjX32.f4646m;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("getGroupCoupon couponMetaId = ");
                                    CouponDetail couponDetail2 = couponDetail;
                                    if (couponDetail2 != null) {
                                        couponMetaId3 = couponDetail2.getCouponMetaId();
                                    } else {
                                        couponMetaId3 = null;
                                    }
                                    sb.append(couponMetaId3);
                                    sb.append(" Throwable = ");
                                    sb.append(e);
                                    IMLog.e(str, StringBuilderCache.release(sb));
                                }

                                @Override // io.reactivex.SingleObserver
                                public final void onSuccess(CouponStatusResponse couponStatusResponse) {
                                    Integer numValueOf;
                                    String productId;
                                    String shopId;
                                    String str;
                                    String str2;
                                    CouponStatusResponse result = couponStatusResponse;
                                    Intrinsics.checkNotNullParameter(result, "result");
                                    if (result.status_code == 0 && result.getCouponStatus() != null) {
                                        CouponStatusInfo couponStatus = result.getCouponStatus();
                                        Integer numValueOf2 = null;
                                        if (couponStatus != null) {
                                            numValueOf = Integer.valueOf(couponStatus.getCouponStatus());
                                        } else {
                                            numValueOf = null;
                                        }
                                        CouponDetail couponDetail2 = couponDetail;
                                        if (couponDetail2 != null) {
                                            numValueOf2 = Integer.valueOf(couponDetail2.getCouponStatus());
                                        }
                                        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
                                            CouponStatusInfo couponStatus2 = result.getCouponStatus();
                                            if (couponStatus2 != null) {
                                                CouponDetail couponDetail3 = couponDetail;
                                                if (couponDetail3 != null) {
                                                    couponDetail3.setCouponStatus(couponStatus2.getCouponStatus());
                                                }
                                                if (!TextUtils.isEmpty(couponStatus2.getShowExpireTime()) && couponDetail3 != null) {
                                                    couponDetail3.setShowExpireTime(couponStatus2.getShowExpireTime());
                                                }
                                            }
                                            CouponDetail couponDetail4 = couponDetail;
                                            if (couponDetail4 != null) {
                                                EventBusWrapper.post(new C577090MdU(new CouponDetail[]{couponDetail4}));
                                            }
                                            c2239161CdjX32.bl1().LIZLLL();
                                        }
                                        Context context = c2239161CdjX32.e;
                                        if (context != null && !TextUtils.isEmpty(result.getToast())) {
                                            C1745020vOz.LJIIIIZZ(context, result.getToast(), 0, 12);
                                        }
                                        CouponDetail couponDetail5 = couponDetail;
                                        if (couponDetail5 != null) {
                                            C2239161Cdj c2239161Cdj = c2239161CdjX32;
                                            Conversation conversationLJII = C1723450uqC.LIZ().LJII(String.valueOf(c2239161Cdj.g));
                                            ProductDetail productDetail = couponDetail5.getProductDetail();
                                            String strLJJJLZIJ = "";
                                            if (productDetail == null || (productId = productDetail.getProductId()) == null) {
                                                productId = "";
                                            }
                                            ShopDetail shopDetail = couponDetail5.getShopDetail();
                                            if (shopDetail == null || (shopId = shopDetail.getShopId()) == null) {
                                                shopId = "";
                                            }
                                            String strLJJJJZ = ConversationExtKt.LJJJJZ(conversationLJII);
                                            String couponMetaId3 = couponDetail5.getCouponMetaId();
                                            if (couponMetaId3 == null) {
                                                couponMetaId3 = "";
                                            }
                                            String strValueOf = String.valueOf(c2239161Cdj.g);
                                            if (conversationLJII != null && conversationLJII.isSingleChat()) {
                                                str = "private";
                                            } else {
                                                str = "group";
                                            }
                                            if (conversationLJII != null && conversationLJII.isGroupChat()) {
                                                strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
                                            }
                                            String strValueOf2 = String.valueOf(couponDetail5.getCouponStatus());
                                            if (C577110MdW.LIZ(couponDetail5.getCouponType())) {
                                                str2 = "product";
                                            } else {
                                                str2 = "shop";
                                            }
                                            C1848800y6N.LJJJJ(80, 0, "fansgroup_coupon_click", productId, shopId, strLJJJJZ, couponMetaId3, strValueOf, str, strLJJJLZIJ, "coupon_page", strValueOf2, str2);
                                            return;
                                        }
                                        return;
                                    }
                                    C398470Fd4.LIZ(c2239161CdjX32.e, result.status_msg);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.LIZ.Y3(couponDetail);
            }
        }) { // from class: X.1Cdn
            public final long x;
            public final C0BCN y;
            public final HashSet<Long> z = new HashSet<>();

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                if (i < this.mItems.size()) {
                    return ((CouponDetail) this.mItems.get(i)).getShowType();
                }
                return super.getItemViewType(i);
            }

            @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                CouponDetail couponDetail;
                String productId;
                String shopId;
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewAttachedToWindow(holder);
                if ((holder instanceof C0BCO) && (couponDetail = ((C0BCO) holder).i) != null && !this.z.contains(Long.valueOf(couponDetail.getServerMessageId()))) {
                    this.z.add(Long.valueOf(couponDetail.getServerMessageId()));
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(String.valueOf(this.x));
                    ProductDetail productDetail = couponDetail.getProductDetail();
                    String strLJJJLZIJ = "";
                    if (productDetail == null || (productId = productDetail.getProductId()) == null) {
                        productId = "";
                    }
                    ShopDetail shopDetail = couponDetail.getShopDetail();
                    if (shopDetail == null || (shopId = shopDetail.getShopId()) == null) {
                        shopId = "";
                    }
                    String strLJJJJZ = ConversationExtKt.LJJJJZ(conversationLJII);
                    String couponMetaId = couponDetail.getCouponMetaId();
                    if (couponMetaId == null) {
                        couponMetaId = "";
                    }
                    String strValueOf = String.valueOf(this.x);
                    if (conversationLJII != null && conversationLJII.isSingleChat()) {
                        str = "private";
                    } else {
                        str = "group";
                    }
                    if (conversationLJII != null && conversationLJII.isGroupChat()) {
                        strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
                    }
                    String strValueOf2 = String.valueOf(couponDetail.getCouponStatus());
                    if (C577110MdW.LIZ(couponDetail.getCouponType())) {
                        str2 = "product";
                    } else {
                        str2 = "shop";
                    }
                    C1848800y6N.LJJJJ(80, 0, "fansgroup_coupon_show", productId, shopId, strLJJJJZ, couponMetaId, strValueOf, str, strLJJJLZIJ, "coupon_page", strValueOf2, str2);
                }
            }

            {
                this.x = j;
                this.y = c2239171Cdk;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (i == 1) {
                    int i2 = C0BCO.j;
                    C0BCN c0bcn = this.y;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1755, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C0BCO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c0bcn);
                }
                int i3 = C2239211Cdo.b;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1756, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new C2239211Cdo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                String shopLogo;
                String productImg;
                String productName;
                if (viewHolder instanceof C0BCO) {
                    C0BCO c0bco = (C0BCO) viewHolder;
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    CouponDetail model = (CouponDetail) obj;
                    c0bco.getClass();
                    Intrinsics.checkNotNullParameter(model, "model");
                    c0bco.i = model;
                    if (C577110MdW.LIZ(model.getCouponType())) {
                        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(c0bco.c);
                        ProductDetail productDetail = model.getProductDetail();
                        if (productDetail != null) {
                            productImg = productDetail.getProductImg();
                        } else {
                            productImg = null;
                        }
                        frescoLoadParams.LIZLLL = productImg;
                        frescoLoadParams.setCallerId("cause_CouponViewHolder0");
                        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
                        DmtTextView dmtTextView = c0bco.g;
                        ProductDetail productDetail2 = model.getProductDetail();
                        if (productDetail2 != null) {
                            productName = productDetail2.getProductName();
                        } else {
                            productName = null;
                        }
                        dmtTextView.setText(productName);
                        c0bco.f.setText(model.getCouponName());
                    } else {
                        FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(c0bco.c);
                        ShopDetail shopDetail = model.getShopDetail();
                        if (shopDetail != null) {
                            shopLogo = shopDetail.getShopLogo();
                        } else {
                            shopLogo = null;
                        }
                        frescoLoadParams2.LIZLLL = shopLogo;
                        frescoLoadParams2.setCallerId("cause_CouponViewHolder1");
                        ImFrescoHelper.LJJIJIIJI(frescoLoadParams2);
                        c0bco.g.setText(model.getTypeString());
                        c0bco.f.setText(model.getCouponName());
                    }
                    C577120MdX c577120MdX = C577120MdX.LIZ;
                    DmtTextView dmtTextView2 = c0bco.d;
                    Integer numValueOf = Integer.valueOf(model.getCouponStatus());
                    c577120MdX.getClass();
                    C577120MdX.LIZIZ(dmtTextView2, numValueOf);
                    C577120MdX.LIZ(c0bco.e, model.getCouponType(), model.getDiscount(), model.getCredit(), null);
                    c0bco.h.setText(model.getShowExpireTime());
                    return;
                }
                if (!(viewHolder instanceof C2239211Cdo)) {
                    return;
                }
                C2239211Cdo c2239211Cdo = (C2239211Cdo) viewHolder;
                Object obj2 = this.mItems.get(i);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                CouponDetail model2 = (CouponDetail) obj2;
                c2239211Cdo.getClass();
                Intrinsics.checkNotNullParameter(model2, "model");
                if (model2.getShowType() != 2) {
                    return;
                }
                c2239211Cdo.a.setText(c2239211Cdo.itemView.getResources().getString(R.string.__res_0x7f114273));
            }
        };
        ((RecyclerView) this.f.getValue()).setAdapter(this.h);
        C2239201Cdn c2239201Cdn = this.h;
        if (c2239201Cdn != null) {
            c2239201Cdn.o = this;
        }
        ((ImTextTitleBar) this.e.getValue()).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.1Cdq
            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                this.LIZ.finish();
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CouponListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}

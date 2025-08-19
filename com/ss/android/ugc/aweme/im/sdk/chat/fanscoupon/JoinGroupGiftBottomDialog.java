package com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon;

import X.C1297304vg;
import X.C1321004zV;
import X.C1754050vdY;
import X.C1831510xeU;
import X.C1836070xlq;
import X.C1836440xmR;
import X.C1836460xmT;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C568800MCl;
import X.InterfaceC1836480xmV;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS718S0100000_36;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.CouponDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.JoinGroupGiftBottomDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.CouponSetStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.FansGroupCouponApi;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.JoinCouponGiftStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.JoinGroupGiftInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.SetJoinGroupGiftResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.UpdateGiftStatus;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.setting.CommitAlertDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import io.reactivex.Observable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class JoinGroupGiftBottomDialog extends BottomSheetDialogFragment implements InterfaceC1836480xmV {
    public static final C1297304vg Companion = new C1297304vg();
    public static String enterMethod = "";
    public C1836460xmT adapter;
    public CommitAlertDialog alertDialog;
    public ImageView close;
    public String couponMetaId;
    public DmtTextView createCoupon;
    public DmtTextView description;
    public ViewGroup emptyLayout;
    public ViewGroup mRootView;
    public RecyclerView recyclerView;
    public DmtStatusView statusView;
    public final Lazy joinGroupGiftViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 437));
    public boolean isSelect = true;
    public boolean needRefresh = true;

    @JvmStatic
    public static final JoinGroupGiftBottomDialog show(FragmentManager fragmentManager, String str) {
        Companion.getClass();
        return C1297304vg.LIZ(fragmentManager, str);
    }

    private final C1836070xlq getJoinGroupGiftViewModel() {
        return (C1836070xlq) this.joinGroupGiftViewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.needRefresh) {
            fetch();
        }
    }

    private final void initView() {
        ImageView imageView = this.close;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2650));
        }
        DmtTextView dmtTextView = this.createCoupon;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2651));
        }
        initStatusView();
    }

    private final void initStatusView() {
        Drawable lightDrawable;
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        Context context = getContext();
        if (context != null) {
            lightDrawable = ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0840bf);
        } else {
            lightDrawable = null;
        }
        builder.placeHolderDrawable(lightDrawable);
        builder.title(R.string.__res_0x7f113da2);
        builder.desc(R.string.__res_0x7f113da1);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2649));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        DmtStatusView dmtStatusView2 = this.statusView;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setForceLightTheme(Boolean.TRUE);
        }
    }

    public final void doCommit() {
        final int value;
        String str;
        if (this.couponMetaId == null) {
            return;
        }
        if (this.isSelect) {
            value = UpdateJoinGroupGiftType.Set.getValue();
        } else {
            value = UpdateJoinGroupGiftType.Cancel.getValue();
        }
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        FansGroupCouponApi.LIZ.getClass();
        FansGroupCouponApi fansGroupCouponApiLIZ = FansGroupCouponApi.Companion.LIZ();
        long jLIZLLL = C568800MCl.LIZLLL();
        String str2 = this.couponMetaId;
        Intrinsics.checkNotNull(str2);
        Observable<SetJoinGroupGiftResponse> observableUpdateJoinGroupGift = fansGroupCouponApiLIZ.updateJoinGroupGift(jLIZLLL, value, str2);
        final Context context = getContext();
        C1831510xeU.LIZJ(observableUpdateJoinGroupGift, new ApiObserver<SetJoinGroupGiftResponse>(this, context, value) { // from class: X.0UYF
            public final /* synthetic */ int d;
            public final /* synthetic */ JoinGroupGiftBottomDialog e;

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                C1745020vOz.LJIIIIZZ(this.e.getContext(), this.e.getResources().getString(R.string.__res_0x7f1145f0), 0, 12);
                this.e.fetch();
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(SetJoinGroupGiftResponse setJoinGroupGiftResponse) {
                boolean z;
                SetJoinGroupGiftResponse setJoinGroupGiftResponse2 = setJoinGroupGiftResponse;
                if (setJoinGroupGiftResponse2 != null && setJoinGroupGiftResponse2.status_code == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (setJoinGroupGiftResponse2.LJJLIIIJLJLI() == UpdateGiftStatus.StatusSuccess.getValue()) {
                        if (this.d == 1) {
                            C1745020vOz.LJII(this.e.getContext(), R.string.__res_0x7f113b31, 0, 12);
                        } else {
                            C1745020vOz.LJII(this.e.getContext(), R.string.__res_0x7f113b39, 0, 12);
                        }
                        this.e.dismiss();
                        return;
                    }
                } else {
                    if (setJoinGroupGiftResponse2 != null) {
                    }
                    C1745020vOz.LJIIIIZZ(this.e.getContext(), this.e.getResources().getString(R.string.__res_0x7f1145f0), 0, 12);
                    this.e.fetch();
                }
                if (setJoinGroupGiftResponse2.LJJLIIIJLJLI() == UpdateGiftStatus.CouponUnusable.getValue()) {
                    C1745020vOz.LJIIIIZZ(this.e.getContext(), this.e.getResources().getString(R.string.__res_0x7f113db5), 0, 12);
                    this.e.fetch();
                    return;
                }
                C1745020vOz.LJIIIIZZ(this.e.getContext(), this.e.getResources().getString(R.string.__res_0x7f1145f0), 0, 12);
                this.e.fetch();
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                FragmentActivity fragmentActivity;
                this.d = value;
                this.e = this;
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                super(fragmentActivity);
            }
        }, null);
        String enterMethod2 = enterMethod;
        if (this.isSelect) {
            str = "add";
        } else {
            str = "delete";
        }
        String str3 = C1848800y6N.LIZ;
        Intrinsics.checkNotNullParameter(enterMethod2, "enterMethod");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", enterMethod2);
        c1849320y7D.LJJIFFI("click_type", str);
        C1866710yZG.LJFF("click_group_gift_settings", c1849320y7D.builder());
    }

    public final void fetch() {
        if (PlatformAbility.LIZIZ.getNetwork().LJIIJJI(getContext())) {
            this.needRefresh = false;
            final C1836070xlq joinGroupGiftViewModel = getJoinGroupGiftViewModel();
            Boolean value = joinGroupGiftViewModel.a.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                long jLIZLLL = C568800MCl.LIZLLL();
                joinGroupGiftViewModel.e = jLIZLLL;
                if (jLIZLLL != 0) {
                    joinGroupGiftViewModel.a.setValue(bool);
                    FansGroupCouponApi.LIZ.getClass();
                    Observable<JoinGroupGiftInfoResponse> joinGroupGift = FansGroupCouponApi.Companion.LIZ().getJoinGroupGift(joinGroupGiftViewModel.e, false, false);
                    final LifecycleOwner lifecycleOwner = joinGroupGiftViewModel.d;
                    C1831510xeU.LIZJ(joinGroupGift, new ApiObserver<JoinGroupGiftInfoResponse>(lifecycleOwner) { // from class: X.0xlr
                        @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                        public final void LIZJ(JoinGroupGiftInfoResponse joinGroupGiftInfoResponse) {
                            List<C1836440xmR> listLJJLIIIJLJLI;
                            int iLJJLIIIJLLLLLLLZ;
                            JoinGroupGiftInfoResponse joinGroupGiftInfoResponse2 = joinGroupGiftInfoResponse;
                            MutableLiveData<List<C1836440xmR>> mutableLiveData = joinGroupGiftViewModel.c;
                            if (joinGroupGiftInfoResponse2 != null) {
                                listLJJLIIIJLJLI = joinGroupGiftInfoResponse2.LJJLIIIJLJLI();
                            } else {
                                listLJJLIIIJLJLI = null;
                            }
                            mutableLiveData.setValue(listLJJLIIIJLJLI);
                            MutableLiveData<Integer> mutableLiveData2 = joinGroupGiftViewModel.b;
                            if (joinGroupGiftInfoResponse2 != null) {
                                iLJJLIIIJLLLLLLLZ = joinGroupGiftInfoResponse2.LJJLIIIJLLLLLLLZ();
                            } else {
                                iLJJLIIIJLLLLLLLZ = 0;
                            }
                            mutableLiveData2.setValue(Integer.valueOf(iLJJLIIIJLLLLLLLZ));
                            joinGroupGiftViewModel.a.setValue(Boolean.FALSE);
                        }

                        @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            super.onError(e);
                            joinGroupGiftViewModel.c.setValue(new ArrayList());
                            joinGroupGiftViewModel.b.setValue(Integer.valueOf(JoinCouponGiftStatus.Invalid.getValue()));
                            joinGroupGiftViewModel.a.setValue(Boolean.FALSE);
                        }
                    }, null);
                    return;
                }
                return;
            }
            return;
        }
        IMLog.i("onRefresh network is not available");
        DmtTextView dmtTextView = this.description;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        ViewGroup viewGroup = this.emptyLayout;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        C1836460xmT c1836460xmT = this.adapter;
        if (c1836460xmT != null) {
            c1836460xmT.clearData();
        }
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView == null) {
            return;
        }
        dmtStatusView.showError(true);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0xmT] */
    private final void initParams() {
        RecyclerView recyclerView;
        ImageView imageView;
        DmtTextView dmtTextView;
        DmtStatusView dmtStatusView;
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = this.mRootView;
        DmtTextView dmtTextView2 = null;
        if (viewGroup2 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.recycler_view);
        } else {
            recyclerView = null;
        }
        this.recyclerView = recyclerView;
        ViewGroup viewGroup3 = this.mRootView;
        if (viewGroup3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.close);
        } else {
            imageView = null;
        }
        this.close = imageView;
        ViewGroup viewGroup4 = this.mRootView;
        if (viewGroup4 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.ehv);
        } else {
            dmtTextView = null;
        }
        this.description = dmtTextView;
        ViewGroup viewGroup5 = this.mRootView;
        if (viewGroup5 != null) {
            dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.uje);
        } else {
            dmtStatusView = null;
        }
        this.statusView = dmtStatusView;
        ViewGroup viewGroup6 = this.mRootView;
        if (viewGroup6 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.e___res_0x7f0a2646);
        } else {
            viewGroup = null;
        }
        this.emptyLayout = viewGroup;
        ViewGroup viewGroup7 = this.mRootView;
        if (viewGroup7 != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.fd__res_0x7f0a275e);
        }
        this.createCoupon = dmtTextView2;
        this.adapter = new BaseAdapter<C1836440xmR>(this) { // from class: X.0xmT
            public final InterfaceC1836480xmV x;

            {
                Intrinsics.checkNotNullParameter(this, "listener");
                this.x = this;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final int getBasicItemViewType(int i) {
                CouponDetail couponDetailLIZIZ = ((C1836440xmR) this.mItems.get(i)).LIZIZ();
                if (couponDetailLIZIZ != null) {
                    return couponDetailLIZIZ.getShowType();
                }
                return 1;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C1836450xmS.j;
                InterfaceC1836480xmV listener = this.x;
                Intrinsics.checkNotNullParameter(listener, "listener");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a64, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1836450xmS(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, listener);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
                boolean z;
                boolean z2;
                if (viewHolder instanceof C1836450xmS) {
                    C1836450xmS c1836450xmS = (C1836450xmS) viewHolder;
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    C1836440xmR couponInfo = (C1836440xmR) obj;
                    c1836450xmS.getClass();
                    Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
                    c1836450xmS.i = couponInfo;
                    CouponDetail couponDetailLIZIZ = couponInfo.LIZIZ();
                    if (couponDetailLIZIZ != null) {
                        c1836450xmS.c.setText(couponDetailLIZIZ.getCouponName());
                        if (TextUtils.isEmpty(couponDetailLIZIZ.getCouponName())) {
                            c1836450xmS.c.setVisibility(8);
                        } else {
                            c1836450xmS.c.setVisibility(0);
                            if (C577110MdW.LIZIZ(couponDetailLIZIZ.getCouponType()) && new BigDecimal(String.valueOf(couponDetailLIZIZ.getThreshold() / 100)).stripTrailingZeros().toPlainString().length() >= 4) {
                                c1836450xmS.c.setTextSize(10.0f);
                            } else {
                                c1836450xmS.c.setTextSize(11.0f);
                            }
                        }
                        c1836450xmS.d.setText(c1836450xmS.itemView.getContext().getString(R.string.__res_0x7f113db1, String.valueOf(couponDetailLIZIZ.getLeftCount())));
                        c1836450xmS.e.setText(couponDetailLIZIZ.getTypeString());
                        c1836450xmS.f.setText(couponDetailLIZIZ.getShowExpireTime());
                        C577120MdX c577120MdX = C577120MdX.LIZ;
                        int couponType = couponDetailLIZIZ.getCouponType();
                        couponDetailLIZIZ.getDiscount();
                        int credit = couponDetailLIZIZ.getCredit();
                        c577120MdX.getClass();
                        ArrayList arrayList = new ArrayList();
                        String plainString = new BigDecimal(String.valueOf(credit / 100)).stripTrailingZeros().toPlainString();
                        if (couponType != 21 && couponType != 41) {
                            z = false;
                        } else {
                            z = true;
                        }
                        Integer numValueOf = Integer.valueOf(R.style.__res_0x7f1208b5);
                        Integer numValueOf2 = Integer.valueOf(R.style.__res_0x7f1208be);
                        Integer numValueOf3 = Integer.valueOf(R.style.__res_0x7f1208b8);
                        if (z) {
                            arrayList.add(numValueOf3);
                            arrayList.add(numValueOf);
                            arrayList.add(numValueOf2);
                        } else {
                            if (couponType != 22 && couponType != 42) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                int length = plainString.length();
                                if (length != 1 && length != 2) {
                                    if (length != 3) {
                                        if (length != 4) {
                                            if (length != 5) {
                                                arrayList.add(Integer.valueOf(R.style.__res_0x7f1208b7));
                                                arrayList.add(Integer.valueOf(R.style.__res_0x7f1208b0));
                                                arrayList.add(Integer.valueOf(R.style.__res_0x7f1208bd));
                                            } else {
                                                arrayList.add(numValueOf3);
                                                arrayList.add(Integer.valueOf(R.style.__res_0x7f1208b2));
                                                arrayList.add(numValueOf2);
                                            }
                                        } else {
                                            arrayList.add(numValueOf3);
                                            arrayList.add(Integer.valueOf(R.style.__res_0x7f1208b3));
                                            arrayList.add(numValueOf2);
                                        }
                                    } else {
                                        arrayList.add(Integer.valueOf(R.style.__res_0x7f1208b9));
                                        arrayList.add(Integer.valueOf(R.style.__res_0x7f1208b4));
                                        arrayList.add(Integer.valueOf(R.style.__res_0x7f1208bf));
                                    }
                                } else {
                                    arrayList.add(Integer.valueOf(R.style.__res_0x7f1208bb));
                                    arrayList.add(numValueOf);
                                    arrayList.add(Integer.valueOf(R.style.__res_0x7f1208c1));
                                }
                            } else if (C577110MdW.LIZIZ(couponType)) {
                                int length2 = plainString.length();
                                if (length2 != 1 && length2 != 2) {
                                    if (length2 != 3) {
                                        if (length2 != 4) {
                                            if (length2 != 5) {
                                                arrayList.add(Integer.valueOf(R.style.__res_0x7f1208b7));
                                                arrayList.add(Integer.valueOf(R.style.__res_0x7f1208b0));
                                                arrayList.add(Integer.valueOf(R.style.__res_0x7f1208bd));
                                            } else {
                                                arrayList.add(numValueOf3);
                                                arrayList.add(Integer.valueOf(R.style.__res_0x7f1208b2));
                                                arrayList.add(numValueOf2);
                                            }
                                        } else {
                                            arrayList.add(numValueOf3);
                                            arrayList.add(Integer.valueOf(R.style.__res_0x7f1208b3));
                                            arrayList.add(numValueOf2);
                                        }
                                    } else {
                                        arrayList.add(Integer.valueOf(R.style.__res_0x7f1208b9));
                                        arrayList.add(Integer.valueOf(R.style.__res_0x7f1208b4));
                                        arrayList.add(Integer.valueOf(R.style.__res_0x7f1208bf));
                                    }
                                } else {
                                    arrayList.add(Integer.valueOf(R.style.__res_0x7f1208bb));
                                    arrayList.add(numValueOf);
                                    arrayList.add(Integer.valueOf(R.style.__res_0x7f1208c1));
                                }
                            }
                        }
                        C577120MdX.LIZ(c1836450xmS.b, couponDetailLIZIZ.getCouponType(), couponDetailLIZIZ.getDiscount(), couponDetailLIZIZ.getCredit(), arrayList);
                    }
                    int iLIZJ = couponInfo.LIZJ();
                    if (iLIZJ == CouponSetStatus.Invalid.getValue()) {
                        String string = c1836450xmS.itemView.getResources().getString(R.string.__res_0x7f114339);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        c1836450xmS.h2(R.color.TextReverse3, null, string, false);
                        c1836450xmS.i2(26.0f, R.drawable.im_coupon_left_unselected_icon);
                        c1836450xmS.itemView.setAlpha(0.6f);
                        return;
                    }
                    if (iLIZJ == CouponSetStatus.NotInOperation.getValue()) {
                        String string2 = c1836450xmS.itemView.getResources().getString(R.string.__res_0x7f113af2);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        c1836450xmS.h2(R.color.__res_0x7f060fdb, Integer.valueOf(R.drawable.im_join_group_gift_item_button_add), string2, true);
                        c1836450xmS.i2(26.0f, R.drawable.im_coupon_left_unselected_icon);
                        c1836450xmS.itemView.setAlpha(1.0f);
                        return;
                    }
                    if (iLIZJ != CouponSetStatus.InOperation.getValue()) {
                        return;
                    }
                    String string3 = c1836450xmS.itemView.getResources().getString(R.string.__res_0x7f1148a6);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    c1836450xmS.h2(R.color.__res_0x7f060fdd, Integer.valueOf(R.drawable.im_join_group_gift_item_button_revoke), string3, true);
                    c1836450xmS.i2(131.0f, R.drawable.im_coupon_left_selected_icon);
                    c1836450xmS.itemView.setAlpha(1.0f);
                }
            }
        };
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new WrapLinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.adapter);
        }
        getJoinGroupGiftViewModel().a.observe(this, new C1321004zV(new ALambdaS920S0100000_36(this, 225)));
        getJoinGroupGiftViewModel().c.observe(this, new C1321004zV(new ALambdaS920S0100000_36(this, 226)));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new InnerDialog(this, context, R.style.__res_0x7f1208cc);
    }

    /* loaded from: classes23.dex */
    public final class InnerDialog extends BottomSheetDialog {
        public final /* synthetic */ JoinGroupGiftBottomDialog this$0;

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onCreate(Bundle bundle) {
            BottomSheetBehavior bottomSheetBehaviorFrom;
            super.onCreate(bundle);
            View viewFindViewById = getDelegate().findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent));
            }
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 484.0f);
            if (viewFindViewById != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) != null) {
                bottomSheetBehaviorFrom.setPeekHeight(iDip2Px);
                bottomSheetBehaviorFrom.setState(3);
            }
            Window window = getWindow();
            if (window != null) {
                window.setLayout(-1, iDip2Px);
                window.setGravity(80);
                window.getAttributes().gravity = 80;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerDialog(JoinGroupGiftBottomDialog joinGroupGiftBottomDialog, Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = joinGroupGiftBottomDialog;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1836070xlq joinGroupGiftViewModel = getJoinGroupGiftViewModel();
        joinGroupGiftViewModel.getClass();
        joinGroupGiftViewModel.d = this;
        joinGroupGiftViewModel.e = C568800MCl.LIZLLL();
        initParams();
        initView();
        C1754050vdY.LJ().LIZ.storeInt("key_show_join_group_gift_bar_count", 3);
        String enterMethod2 = enterMethod;
        String str = C1848800y6N.LIZ;
        Intrinsics.checkNotNullParameter(enterMethod2, "enterMethod");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", enterMethod2);
        C1866710yZG.LJFF("show_group_gift_settings", c1849320y7D.builder());
    }

    @Override // X.InterfaceC1836480xmV
    public void selectCoupon(String couponMetaId, boolean z) throws Resources.NotFoundException {
        int i;
        int i2;
        Resources resources;
        int i3;
        CommitAlertDialog commitAlertDialog;
        Intrinsics.checkNotNullParameter(couponMetaId, "couponMetaId");
        this.couponMetaId = couponMetaId;
        this.isSelect = z;
        Resources resources2 = getResources();
        if (z) {
            i = R.string.__res_0x7f11436d;
        } else {
            i = R.string.__res_0x7f11436e;
        }
        String string = resources2.getString(i);
        Intrinsics.checkNotNull(string);
        Resources resources3 = getResources();
        if (z) {
            i2 = R.string.__res_0x7f11436b;
        } else {
            i2 = R.string.__res_0x7f11436c;
        }
        String string2 = resources3.getString(i2);
        Intrinsics.checkNotNull(string2);
        if (z) {
            resources = getResources();
            i3 = R.string.__res_0x7f11436f;
        } else {
            resources = getResources();
            i3 = R.string.__res_0x7f114370;
        }
        String string3 = resources.getString(i3);
        Intrinsics.checkNotNull(string3);
        if (this.alertDialog == null) {
            Context context = getContext();
            if (context != null) {
                commitAlertDialog = new CommitAlertDialog(context, string3, string, string2);
                commitAlertDialog.setOnConfirmClickListener(new JoinGroupGiftBottomDialog$selectCoupon$1$1$1(this));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(commitAlertDialog, new ADListenerS718S0100000_36(this, 5));
            } else {
                commitAlertDialog = null;
            }
            this.alertDialog = commitAlertDialog;
            if (commitAlertDialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commitAlertDialog);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1a65, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            viewGroup2 = null;
        }
        this.mRootView = viewGroup2;
        return viewGroup2;
    }
}

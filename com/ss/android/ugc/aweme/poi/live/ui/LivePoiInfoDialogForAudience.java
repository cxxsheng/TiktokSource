package com.ss.android.ugc.aweme.poi.live.ui;

import X.AbstractC20743315zY;
import X.AbstractC20743415zZ;
import X.AnonymousClass1600;
import X.C1006140cBF;
import X.C1366060lXl;
import X.C1489510oks;
import X.C160M;
import X.C20744015zf;
import X.C20745615zv;
import X.C207494161h;
import X.InterfaceC20743715zc;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.amap.api.location.CoordinateConverter;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.api.PoiApi;
import com.ss.android.ugc.aweme.poi.collect.net.PoiCollectResponse;
import com.ss.android.ugc.aweme.poi.collect.view.LiveAudiencePoiCollectView;
import com.ss.android.ugc.aweme.poi.collect.viewmodel.PoiFeedCollectViewModel;
import com.ss.android.ugc.aweme.poi.coordinate.PoiCoordinate;
import com.ss.android.ugc.aweme.poi.live.ui.LivePoiInfoDialogForAudience;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiExtension;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes38.dex */
public final class LivePoiInfoDialogForAudience extends AppCompatDialog implements InterfaceC20743715zc {
    public PoiFeedCollectViewModel collectViewModel;
    public C20745615zv mAdapter;
    public final String mAnchorId;
    public final Context mContext;
    public Disposable mDisposable;
    public boolean mHasCollected;
    public boolean mHasCoupon;
    public boolean mHasSpu;
    public int mHeightHigh;
    public int mHeightLow;
    public PoiDetail mPoiDetail;
    public final String mPoiId;
    public final String mRoomId;

    @Override // X.InterfaceC20743715zc
    public void onFailed() {
    }

    public final Context getMContext() {
        return this.mContext;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Disposable disposable;
        super.dismiss();
        EventBusWrapper.unregister(this);
        Disposable disposable2 = this.mDisposable;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.mDisposable) != null) {
            disposable.dispose();
        }
    }

    private final void initView() {
        DmtStatusView dmtStatusView = (DmtStatusView) findViewById(R.id.y0f);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setColorMode(1);
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3379));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.nvu), new ACListenerS42S0100000_4(this, 461));
    }

    private final void updatePoiNameParams() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = findViewById(R.id.trp).getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd((int) UIUtils.dip2Px(getContext(), 96.0f));
            }
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.trp), marginLayoutParams);
    }

    private final void fillCollectStatus() {
        Context context = this.mContext;
        if (context instanceof FragmentActivity) {
            PoiFeedCollectViewModel poiFeedCollectViewModel = (PoiFeedCollectViewModel) ViewModelProviders.of((FragmentActivity) context).get(PoiFeedCollectViewModel.class);
            this.collectViewModel = poiFeedCollectViewModel;
            if (poiFeedCollectViewModel != null) {
                ((AbstractC20743315zY) findViewById(R.id.tvh)).Q1(poiFeedCollectViewModel, this.mPoiId, this.mHasCollected, "", "", "");
                ((LiveAudiencePoiCollectView) findViewById(R.id.tvh)).setPoiCollectListener(this);
                ((LiveAudiencePoiCollectView) findViewById(R.id.tvh)).setAnchorId(this.mAnchorId);
                ((LiveAudiencePoiCollectView) findViewById(R.id.tvh)).setRoomId(this.mRoomId);
            }
        }
    }

    public final void queryPoiDetail() {
        findViewById(R.id.e3b).setVisibility(8);
        ((DmtStatusView) findViewById(R.id.y0f)).showLoading();
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        PoiApi.LIZ.queryPoiDetailForLive(this.mPoiId, "all", 0, C1006140cBF.LIZJ(), zIsLocationEnabled ? 1 : 0).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new Observer<PoiDetail>() { // from class: X.1601
            @Override // io.reactivex.Observer
            public final void onComplete() {
                this.a.findViewById(R.id.e3b).setVisibility(0);
                ((DmtStatusView) this.a.findViewById(R.id.y0f)).reset();
            }

            @Override // io.reactivex.Observer
            public final void onNext(PoiDetail poiDetail) throws Resources.NotFoundException {
                PoiDetail poiDetail2 = poiDetail;
                Intrinsics.checkNotNullParameter(poiDetail2, "poiDetail");
                LivePoiInfoDialogForAudience livePoiInfoDialogForAudience = this.a;
                livePoiInfoDialogForAudience.mPoiDetail = poiDetail2;
                livePoiInfoDialogForAudience.fillPoiInfo();
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.mDisposable = d;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ((DmtStatusView) this.a.findViewById(R.id.y0f)).showError();
            }
        });
    }

    private final void fillDistance() {
        PoiStruct poiStruct;
        LocationResult locationFromCache;
        PoiCoordinate.CoordinateType coordinateType;
        String poiLongitude;
        PoiDetail poiDetail = this.mPoiDetail;
        if (poiDetail == null || (poiStruct = poiDetail.poiStruct) == null || (locationFromCache = SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-live_poi_info_dialog_for_audience_calculate_distance_from_cache"))) == null) {
            return;
        }
        CoordinateConverter coordinateConverter = PoiCoordinate.LIZLLL;
        C1489510oks c1489510oks = new C1489510oks();
        c1489510oks.LIZ = locationFromCache.getLatitude();
        c1489510oks.LIZIZ = locationFromCache.getLongitude();
        if (locationFromCache.isGaode()) {
            coordinateType = PoiCoordinate.CoordinateType.GCJ02;
        } else {
            coordinateType = PoiCoordinate.CoordinateType.WGS84;
        }
        c1489510oks.LIZJ = coordinateType;
        PoiCoordinate poiCoordinateLIZ = c1489510oks.LIZ();
        String poiLatitude = poiStruct.getPoiLatitude();
        if ((poiLatitude == null || poiLatitude.length() == 0) && ((poiLongitude = poiStruct.getPoiLongitude()) == null || poiLongitude.length() == 0)) {
            return;
        }
        C1489510oks c1489510oks2 = new C1489510oks();
        String poiLatitude2 = poiStruct.getPoiLatitude();
        Intrinsics.checkNotNullExpressionValue(poiLatitude2, "getPoiLatitude(...)");
        c1489510oks2.LIZ = Double.parseDouble(poiLatitude2);
        String poiLongitude2 = poiStruct.getPoiLongitude();
        Intrinsics.checkNotNullExpressionValue(poiLongitude2, "getPoiLongitude(...)");
        c1489510oks2.LIZIZ = Double.parseDouble(poiLongitude2);
        c1489510oks2.LIZJ = PoiCoordinate.CoordinateType.WGS84;
        PoiCoordinate poiCoordinateLIZ2 = c1489510oks2.LIZ();
        if (C207494161h.LIZIZ(poiCoordinateLIZ.LIZ, poiCoordinateLIZ.LIZIZ) && C207494161h.LIZIZ(poiCoordinateLIZ2.LIZ, poiCoordinateLIZ2.LIZIZ) && C160M.LIZ(locationFromCache, poiStruct)) {
            findViewById(R.id.tro).setVisibility(0);
            ((TextView) findViewById(R.id.tro)).setText(String.format(this.mContext.getResources().getString(R.string.__res_0x7f116936), Double.valueOf(poiCoordinateLIZ.LIZIZ(poiCoordinateLIZ2))));
        } else {
            findViewById(R.id.tro).setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fillPoiInfo() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.live.ui.LivePoiInfoDialogForAudience.fillPoiInfo():void");
    }

    @Override // X.InterfaceC20743715zc
    public void onSuccess(PoiCollectResponse poiCollectResponse) {
        updatePoiNameParams();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1366060lXl event) {
        C20745615zv c20745615zv;
        Intrinsics.checkNotNullParameter(event, "event");
        CouponInfo couponInfo = event.LIZ;
        if (couponInfo != null && (c20745615zv = this.mAdapter) != null) {
            c20745615zv.LLLLIL(couponInfo);
        }
    }

    private final void initLayoutParams(int i) {
        WindowManager.LayoutParams attributes;
        Window window = getWindow();
        if (window != null) {
            attributes = window.getAttributes();
            if (attributes != null) {
                attributes.gravity = 80;
                attributes.width = -1;
                attributes.height = i;
            }
        } else {
            attributes = null;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
        setCanceledOnTouchOutside(true);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d28c5);
        EventBusWrapper.register(this);
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
        initLayoutParams(this.mHeightLow);
        initView();
        queryPoiDetail();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C20744015zf event) {
        boolean z;
        MutableLiveData<AnonymousClass1600> mutableLiveData;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZIZ.poiId, this.mPoiId)) {
            AbstractC20743415zZ abstractC20743415zZ = (AbstractC20743415zZ) findViewById(R.id.tvh);
            boolean z2 = false;
            if (event.LIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            abstractC20743415zZ.setCollectUi(z);
            PoiFeedCollectViewModel poiFeedCollectViewModel = this.collectViewModel;
            if (poiFeedCollectViewModel != null && (mutableLiveData = poiFeedCollectViewModel.b) != null) {
                if (event.LIZ == 1) {
                    z2 = true;
                }
                String poiId = event.LIZIZ.getPoiId();
                if (poiId == null) {
                    poiId = "";
                }
                mutableLiveData.setValue(new AnonymousClass1600(z2, poiId));
            }
            updatePoiNameParams();
        }
    }

    private final String getBusinessTime(Context context, PoiDetail poiDetail) throws Resources.NotFoundException {
        String enterpriseBusinessTime;
        PoiExtension poiExtension;
        if (poiDetail == null) {
            return null;
        }
        if (poiDetail.isPoiOwnerValid()) {
            enterpriseBusinessTime = poiDetail.getEnterpriseBusinessTime(context.getResources().getStringArray(R.array.__res_0x7f030077), context.getResources().getString(R.string.__res_0x7f116ada));
        } else {
            enterpriseBusinessTime = null;
        }
        if (StringUtils.isEmpty(enterpriseBusinessTime) && (poiExtension = poiDetail.poiExtension) != null) {
            enterpriseBusinessTime = poiExtension.open_time;
        }
        if (StringUtils.isEmpty(enterpriseBusinessTime)) {
            return null;
        }
        String string = context.getResources().getString(R.string.__res_0x7f116adb);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{enterpriseBusinessTime}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePoiInfoDialogForAudience(Context mContext, String mPoiId, String mAnchorId, String mRoomId) {
        super(mContext, R.style.__res_0x7f1209f7);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mPoiId, "mPoiId");
        Intrinsics.checkNotNullParameter(mAnchorId, "mAnchorId");
        Intrinsics.checkNotNullParameter(mRoomId, "mRoomId");
        this.mContext = mContext;
        this.mPoiId = mPoiId;
        this.mAnchorId = mAnchorId;
        this.mRoomId = mRoomId;
        this.mHeightHigh = (int) (UIUtils.getScreenHeight(mContext) * 0.6f);
        this.mHeightLow = (int) (UIUtils.getScreenHeight(mContext) * 0.4f);
    }
}

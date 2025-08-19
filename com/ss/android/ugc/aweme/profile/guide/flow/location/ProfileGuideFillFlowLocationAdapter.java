package com.ss.android.ugc.aweme.profile.guide.flow.location;

import X.C0G0D;
import X.C1298280jmR;
import X.C1314090kBw;
import X.C1323790kRa;
import X.C1327970kYK;
import X.InterfaceC1314110kBy;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.profile.guide.flow.location.ProfileGuideFillFlowLocationAdapter;
import com.ss.android.ugc.aweme.profile.model.LocationViewModel;
import com.ss.android.ugc.aweme.profile.model.SelectedLocationViewModel;
import com.ss.android.ugc.aweme.profile.util.RegionLevel;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class ProfileGuideFillFlowLocationAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final FragmentActivity a;
    public String b;
    public final InterfaceC1314110kBy c;
    public final boolean d;
    public RegionLevel e;
    public int f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size = this.e.size();
        boolean z = this.d;
        return size + (z ? 1 : 0) + (z ? 1 : 0);
    }

    public static final class LocationHeaderViewHolder extends RecyclerView.ViewHolder {
        public final FragmentActivity a;
        public final View b;
        public final DmtTextView c;
        public final LinearLayout d;
        public final DmtTextView e;
        public final Lazy f;
        public boolean g;
        public final Lazy h;
        public final ImageView i;

        public final void i2() {
            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
            if (companion.isLocationEnabled()) {
                this.g = true;
                companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-profile_guide_fill_flow_location_tryToLocate"), new LocationCallback() { // from class: X.0kRY
                    @Override // com.ss.android.ugc.aweme.location.LocationCallback
                    public final void onLocationError(LocationException locationException) {
                        Intrinsics.checkNotNullParameter(locationException, "locationException");
                        ProfileGuideFillFlowLocationAdapter.LocationHeaderViewHolder locationHeaderViewHolder = this.a;
                        locationHeaderViewHolder.g = false;
                        DmtToast.makeNeutralToast(locationHeaderViewHolder.a, R.string.__res_0x7f1170f8).show();
                    }

                    @Override // com.ss.android.ugc.aweme.location.LocationCallback
                    public final void onLocationSuccess(LocationResult locationResult) {
                        ProfileGuideFillFlowLocationAdapter.LocationHeaderViewHolder locationHeaderViewHolder = this.a;
                        locationHeaderViewHolder.g = false;
                        ((C1298280jmR) locationHeaderViewHolder.f.getValue()).a.setValue(locationResult);
                        this.a.bind();
                    }
                });
            }
        }

        public final void bind() {
            if (C0G0D.LIZLLL(((C1298280jmR) this.f.getValue()).b.getValue())) {
                h2(5);
                return;
            }
            if (SimpleLocationHelper.Companion.isLocationEnabled()) {
                LocationResult value = ((C1298280jmR) this.f.getValue()).a.getValue();
                if (value == null) {
                    if (this.g) {
                        h2(3);
                        return;
                    } else {
                        h2(2);
                        return;
                    }
                }
                if (StringUtilKt.isNotNullOrEmpty(C1323790kRa.LIZIZ(value))) {
                    h2(4);
                    return;
                } else {
                    h2(2);
                    return;
                }
            }
            h2(1);
        }

        public final void h2(int i) {
            String string;
            C1327970kYK c1327970kYKLIZIZ;
            LocationResult locationResult;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                this.c.setText("当前选择");
                                this.d.setVisibility(0);
                                this.i.setVisibility(8);
                                DmtTextView dmtTextView = this.e;
                                ArrayList<RegionLevel> value = ((SelectedLocationViewModel) this.h.getValue()).Yk1().getValue();
                                FragmentActivity fragmentActivity = this.a;
                                if (value != null && fragmentActivity != null && (c1327970kYKLIZIZ = C1327970kYK.LIZIZ(value)) != null && (locationResult = c1327970kYKLIZIZ.LIZLLL) != null) {
                                    StringBuilder sb = new StringBuilder();
                                    String country = locationResult.getCountry();
                                    if (StringUtilKt.isNotNullOrEmpty(country)) {
                                        sb.append(country);
                                    }
                                    String province = locationResult.getProvince();
                                    String city = locationResult.getCity();
                                    if (StringUtilKt.isNotNullOrEmpty(province)) {
                                        sb.append(" · ");
                                        sb.append(province);
                                        if (StringUtilKt.isNotNullOrEmpty(city) && !Intrinsics.areEqual(province, city)) {
                                            sb.append(" · ");
                                            sb.append(city);
                                        }
                                    } else if (StringUtilKt.isNotNullOrEmpty(city)) {
                                        sb.append(" · ");
                                        sb.append(city);
                                    }
                                    String district = locationResult.getDistrict();
                                    if (StringUtilKt.isNotNullOrEmpty(district)) {
                                        sb.append(" · ");
                                        sb.append(district);
                                    }
                                    string = sb.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                } else {
                                    string = "";
                                }
                                dmtTextView.setText(string);
                                ViewExtensionFunctionsKt.onDebounceClick(500L, this.b, AFLambdaS386S0000000_28.get$arr$(NitaOptAB.OPEN_ALL));
                                return;
                            }
                            return;
                        }
                        this.c.setText("点击选择定位");
                        this.d.setVisibility(0);
                        this.e.setText(C1323790kRa.LIZIZ(((C1298280jmR) this.f.getValue()).a.getValue()));
                        this.i.setVisibility(8);
                        ViewExtensionFunctionsKt.onDebounceClick(500L, this.b, new ALambdaS912S0100000_28(this, 341));
                        return;
                    }
                    this.c.setText("获取定位中...");
                    this.d.setVisibility(8);
                    ViewExtensionFunctionsKt.onDebounceClick(500L, this.b, AFLambdaS386S0000000_28.get$arr$(126));
                    this.i.setVisibility(8);
                    return;
                }
                this.c.setText("点击获取定位");
                this.d.setVisibility(8);
                ViewExtensionFunctionsKt.onDebounceClick(500L, this.b, new ALambdaS912S0100000_28(this, 340));
                this.i.setVisibility(0);
                return;
            }
            this.c.setText("点击开启定位");
            this.d.setVisibility(8);
            ViewExtensionFunctionsKt.onDebounceClick(500L, this.b, new ALambdaS912S0100000_28(this, 339));
            this.i.setVisibility(0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LocationHeaderViewHolder(FragmentActivity mActivity, View mItemView) {
            super(mItemView);
            Intrinsics.checkNotNullParameter(mActivity, "mActivity");
            Intrinsics.checkNotNullParameter(mItemView, "mItemView");
            this.a = mActivity;
            this.b = mItemView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.lo__res_0x7f0a4f36);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.v_v);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.d = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.pz7);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
            this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 582));
            this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 581));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.dvz);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        }
    }

    public final RegionLevel LLLLIL() {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) this.b, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
        RegionLevel regionLevel = (RegionLevel) ((LocationViewModel) ViewModelProviders.of(this.a).get(LocationViewModel.class)).Yk1(this.a).getValue();
        if (regionLevel == null) {
            regionLevel = new RegionLevel();
        }
        if ((!listSplit$default.isEmpty()) && ((CharSequence) listSplit$default.get(0)).length() > 0) {
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) it.next());
                if (intOrNull != null && intOrNull.intValue() >= 0 && intOrNull.intValue() < regionLevel.size()) {
                    RegionLevel regionLevel2 = regionLevel.get(intOrNull.intValue());
                    Intrinsics.checkNotNullExpressionValue(regionLevel2, "get(...)");
                    regionLevel = regionLevel2;
                }
            }
            this.f = listSplit$default.size();
            return regionLevel;
        }
        CollectionsKt__MutableCollectionsKt.removeAll((List) regionLevel, (Function1) AFLambdaS386S0000000_28.get$arr$(128));
        this.f = 0;
        return regionLevel;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        boolean z = this.d;
        if (z) {
            if (i == 0) {
                return 0;
            }
            if (z && i == getItemCount() - 1) {
                return 2;
            }
            return 1;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof LocationHeaderViewHolder) {
            ((LocationHeaderViewHolder) holder).bind();
            return;
        }
        if (!(holder instanceof C1314090kBw)) {
            return;
        }
        final int i2 = i - (this.d ? 1 : 0);
        final RegionLevel regionLevel = (RegionLevel) CollectionsKt___CollectionsKt.getOrNull(this.e, i2);
        if (regionLevel == null) {
            return;
        }
        final C1314090kBw c1314090kBw = (C1314090kBw) holder;
        final int i3 = this.f;
        c1314090kBw.getClass();
        c1314090kBw.c.setText(regionLevel.getName());
        ImageView imageView = c1314090kBw.d;
        if (regionLevel.size() > 0) {
            z = true;
        } else {
            z = false;
        }
        ViewExtentionKt.LIZIZ(imageView, z);
        ViewExtensionFunctionsKt.onDebounceClick(500L, c1314090kBw.b, new Function1<View, Unit>() { // from class: com.ss.android.ugc.aweme.profile.guide.flow.location.ProfileGuideFillFlowLocationAdapter$LocationItemViewHolder$bind$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                boolean z2;
                View it = view;
                Intrinsics.checkNotNullParameter(it, "it");
                InterfaceC1314110kBy interfaceC1314110kBy = c1314090kBw.a;
                String code = regionLevel.getCode();
                String name = regionLevel.getName();
                int i4 = i2;
                int i5 = i3;
                if (regionLevel.size() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                interfaceC1314110kBy.LIZ(i4, i5, code, name, z2);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 2) {
                InterfaceC1314110kBy interfaceC1314110kBy = this.c;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b5d, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C1314090kBw(interfaceC1314110kBy, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            Context context = parent.getContext();
            final View view = new View(context);
            if (context == null) {
                return new RecyclerView.ViewHolder(view) { // from class: X.0kBx
                    public final View a;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(view);
                        Intrinsics.checkNotNullParameter(view, "itemView");
                        this.a = view;
                    }
                };
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, (int) UIUtils.dip2Px(context, 76.0f)));
            return new RecyclerView.ViewHolder(view) { // from class: X.0kBx
                public final View a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(view);
                    Intrinsics.checkNotNullParameter(view, "itemView");
                    this.a = view;
                }
            };
        }
        FragmentActivity fragmentActivity = this.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b5b, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new LocationHeaderViewHolder(fragmentActivity, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    public ProfileGuideFillFlowLocationAdapter(FragmentActivity mActivity, String mTrace, InterfaceC1314110kBy mListener, boolean z) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(mTrace, "mTrace");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.a = mActivity;
        this.b = mTrace;
        this.c = mListener;
        this.d = z;
        this.e = LLLLIL();
    }
}

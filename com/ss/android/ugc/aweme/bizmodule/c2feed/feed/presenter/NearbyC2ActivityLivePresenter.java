package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter;

import X.AbstractC992160boh;
import X.C2227308hI;
import X.C507600Joh;
import X.C787530Uo8;
import X.C787670UoM;
import X.C787680UoN;
import X.C794060Uyf;
import X.C988120biB;
import X.InterfaceC997190bwo;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.UiConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MallLiveResourceInfo;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class NearbyC2ActivityLivePresenter extends AbstractC992160boh {
    public DuxTextView n;
    public LottieAnimationView o;
    public ViewGroup p;
    public SmartImageView q;
    public ImageView r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public SmartImageView f8714t;
    public final Lazy u;
    public C787530Uo8 v;

    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @Override // X.AbstractC992160boh
    public final void LJIJ() {
        super.LJIJ();
        LJJI();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        LottieAnimationView lottieAnimationView = this.o;
        if (lottieAnimationView != null) {
            lottieAnimationView.pauseAnimation();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        LottieAnimationView lottieAnimationView = this.o;
        if (lottieAnimationView != null) {
            lottieAnimationView.resumeAnimation();
        }
    }

    public final Room LJIJJ() {
        Aweme aweme;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData == null || (aweme = nearbyC2CardData.getAweme()) == null) {
            return null;
        }
        return AwemeUtilsKt.LIZ(aweme);
    }

    public final void LJJI() {
        ViewGroup viewGroup = this.p;
        if (viewGroup != null && viewGroup.getVisibility() == 8) {
            return;
        }
        ViewGroup viewGroup2 = this.p;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView = this.o;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        LottieAnimationView lottieAnimationView2 = this.o;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.clearAnimation();
        }
    }

    public final void LJJ() {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playBubbleAnimation ");
        LottieAnimationView lottieAnimationView = this.o;
        if (lottieAnimationView != null) {
            boolValueOf = Boolean.valueOf(lottieAnimationView.isAnimating());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        LottieAnimationView lottieAnimationView2 = this.o;
        if (lottieAnimationView2 != null && lottieAnimationView2.isAnimating()) {
            return;
        }
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView3 = this.o;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.setImageAssetsFolder("live/images");
        }
        LottieAnimationView lottieAnimationView4 = this.o;
        if (lottieAnimationView4 != null) {
            lottieAnimationView4.setAnimation("nearby_live_bubble.json");
        }
        LottieAnimationView lottieAnimationView5 = this.o;
        if (lottieAnimationView5 != null) {
            lottieAnimationView5.setRepeatCount(-1);
        }
        LottieAnimationView lottieAnimationView6 = this.o;
        if (lottieAnimationView6 != null) {
            lottieAnimationView6.playAnimation();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2ActivityLivePresenter(InterfaceC997190bwo nearbyC2VideoContext) {
        super(nearbyC2VideoContext);
        Intrinsics.checkNotNullParameter(nearbyC2VideoContext, "nearbyC2VideoContext");
        this.u = LazyKt__LazyJVMKt.lazy((NearbyC2ActivityLivePresenter$backGroundDrawable$2) new Function0<GradientDrawable>() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2ActivityLivePresenter$backGroundDrawable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ GradientDrawable invoke() {
                boolean z;
                int[] iArr;
                String[] liveBackGradientColors;
                Integer activityLiveCardStyle;
                C787670UoM.LIZ.getClass();
                UiConfig uiConfigLIZ = C787670UoM.LIZ();
                if (uiConfigLIZ != null && (activityLiveCardStyle = uiConfigLIZ.getActivityLiveCardStyle()) != null && activityLiveCardStyle.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                float[] liveBackGradientLocations = null;
                if (z) {
                    return null;
                }
                UiConfig uiConfigLIZ2 = C787670UoM.LIZ();
                if (uiConfigLIZ2 != null && (liveBackGradientColors = uiConfigLIZ2.getLiveBackGradientColors()) != null) {
                    iArr = new int[liveBackGradientColors.length];
                    for (IndexedValue indexedValue : ArraysKt___ArraysKt.withIndex(liveBackGradientColors)) {
                        iArr[indexedValue.getIndex()] = UIUtils.parseColor((String) indexedValue.getValue());
                    }
                } else {
                    iArr = null;
                }
                C787670UoM.LIZ.getClass();
                UiConfig uiConfigLIZ3 = C787670UoM.LIZ();
                if (uiConfigLIZ3 != null) {
                    liveBackGradientLocations = uiConfigLIZ3.getLiveBackGradientLocations();
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, (float) 8.0d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (Build.VERSION.SDK_INT >= 29) {
                    gradientDrawable.setColors(iArr, liveBackGradientLocations);
                    return gradientDrawable;
                }
                gradientDrawable.setColors(iArr);
                return gradientDrawable;
            }
        });
    }

    @Override // X.AbstractC992160boh
    public final void LJIIJJI(View itemView) {
        Integer activityLiveCardStyle;
        Integer activityLiveCardStyle2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bal);
        if (smartImageView != null) {
            if (this.u.getValue() != null) {
                smartImageView.setPlaceholderImage((Drawable) this.u.getValue());
            }
        } else {
            smartImageView = null;
        }
        this.q = smartImageView;
        this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        this.o = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.crk);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.crl);
        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p8z);
        this.s = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zyr);
        C787670UoM.LIZ.getClass();
        UiConfig uiConfigLIZ = C787670UoM.LIZ();
        if (uiConfigLIZ != null && (activityLiveCardStyle2 = uiConfigLIZ.getActivityLiveCardStyle()) != null && activityLiveCardStyle2.intValue() == 0) {
            return;
        }
        this.r = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.blt);
        UiConfig uiConfigLIZ2 = C787670UoM.LIZ();
        if (uiConfigLIZ2 == null || (activityLiveCardStyle = uiConfigLIZ2.getActivityLiveCardStyle()) == null || activityLiveCardStyle.intValue() != 2) {
            return;
        }
        this.f8714t = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zyt);
    }

    @Override // X.AbstractC992160boh
    public final void LJII(C988120biB model) {
        boolean z;
        UiConfig uiConfigLIZ;
        String nearbyLiveActivityBgUrl;
        UiConfig uiConfigLIZ2;
        String tagIvBackgroundUrl;
        UiConfig uiConfigLIZ3;
        String tagIvUrl;
        UiConfig uiConfigLIZ4;
        String backgroundLogoUrl;
        Aweme aweme;
        MallLiveResourceInfo mallLiveResourceInfo;
        String title;
        SmartImageView smartImageView;
        Aweme aweme2;
        MallLiveResourceInfo mallLiveResourceInfo2;
        UrlModel titleImage;
        Aweme aweme3;
        MallLiveResourceInfo mallLiveResourceInfo3;
        UrlModel backgroundImage;
        Integer activityLiveCardStyle;
        Intrinsics.checkNotNullParameter(model, "model");
        C787670UoM.LIZ.getClass();
        UiConfig uiConfigLIZ5 = C787670UoM.LIZ();
        if (uiConfigLIZ5 != null && (activityLiveCardStyle = uiConfigLIZ5.getActivityLiveCardStyle()) != null && activityLiveCardStyle.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            NearbyC2CardData nearbyC2CardData = this.f;
            if (nearbyC2CardData != null && (aweme3 = nearbyC2CardData.getAweme()) != null && (mallLiveResourceInfo3 = aweme3.getMallLiveResourceInfo()) != null && (backgroundImage = mallLiveResourceInfo3.getBackgroundImage()) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(backgroundImage));
                lightenImageRequestBuilderLoad.into(this.q);
                lightenImageRequestBuilderLoad.display();
            }
            ImageView imageView = this.s;
            if ((imageView instanceof SmartImageView) && (smartImageView = (SmartImageView) imageView) != null) {
                NearbyC2CardData nearbyC2CardData2 = this.f;
                if (nearbyC2CardData2 != null && (aweme2 = nearbyC2CardData2.getAweme()) != null && (mallLiveResourceInfo2 = aweme2.getMallLiveResourceInfo()) != null && (titleImage = mallLiveResourceInfo2.getTitleImage()) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(titleImage));
                    lightenImageRequestBuilderLoad2.into(smartImageView);
                    lightenImageRequestBuilderLoad2.display();
                } else {
                    smartImageView.setActualImageResource(R.drawable.__res_0x7f084a13);
                }
            }
        } else {
            ImageView imageView2 = this.r;
            if (imageView2 != null && (uiConfigLIZ4 = C787670UoM.LIZ()) != null && (backgroundLogoUrl = uiConfigLIZ4.getBackgroundLogoUrl()) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLIZ = new C787680UoN(backgroundLogoUrl, false).LIZ().LIZ();
                lightenImageRequestBuilderLIZ.actualImageScaleType(ScaleType.FIT_XY);
                lightenImageRequestBuilderLIZ.intoImageView(imageView2);
                lightenImageRequestBuilderLIZ.display();
            }
            ImageView imageView3 = this.s;
            if (imageView3 != null && (uiConfigLIZ3 = C787670UoM.LIZ()) != null && (tagIvUrl = uiConfigLIZ3.getTagIvUrl()) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLIZ2 = new C787680UoN(tagIvUrl, false).LIZ().LIZ();
                lightenImageRequestBuilderLIZ2.actualImageScaleType(ScaleType.FIT_XY);
                lightenImageRequestBuilderLIZ2.intoImageView(imageView3);
                lightenImageRequestBuilderLIZ2.display();
            }
            SmartImageView smartImageView2 = this.f8714t;
            if (smartImageView2 != null && (uiConfigLIZ2 = C787670UoM.LIZ()) != null && (tagIvBackgroundUrl = uiConfigLIZ2.getTagIvBackgroundUrl()) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLIZ3 = new C787680UoN(tagIvBackgroundUrl, false).LIZ().LIZ();
                lightenImageRequestBuilderLIZ3.actualImageScaleType(ScaleType.FIT_XY);
                lightenImageRequestBuilderLIZ3.intoImageView(smartImageView2);
                lightenImageRequestBuilderLIZ3.display();
            }
            SmartImageView smartImageView3 = this.q;
            if (smartImageView3 != null && (uiConfigLIZ = C787670UoM.LIZ()) != null && (nearbyLiveActivityBgUrl = uiConfigLIZ.getNearbyLiveActivityBgUrl()) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLIZ4 = new C787680UoN(nearbyLiveActivityBgUrl, false).LIZ().LIZ();
                lightenImageRequestBuilderLIZ4.actualImageScaleType(ScaleType.FIT_XY);
                lightenImageRequestBuilderLIZ4.into(smartImageView3);
                lightenImageRequestBuilderLIZ4.display();
            }
        }
        NearbyC2CardData nearbyC2CardData3 = this.f;
        if (nearbyC2CardData3 != null && (aweme = nearbyC2CardData3.getAweme()) != null && (mallLiveResourceInfo = aweme.getMallLiveResourceInfo()) != null && (title = mallLiveResourceInfo.getTitle()) != null) {
            if (!TextUtils.isEmpty(title)) {
                DuxTextView duxTextView = this.n;
                if (duxTextView != null) {
                    duxTextView.setVisibility(0);
                }
                DuxTextView duxTextView2 = this.n;
                if (duxTextView2 != null) {
                    duxTextView2.setText(title);
                    return;
                }
                return;
            }
            DuxTextView duxTextView3 = this.n;
            if (duxTextView3 == null) {
                return;
            }
            duxTextView3.setVisibility(8);
        }
    }

    @Override // X.AbstractC992160boh
    public final void LJIILL(Fragment fragment, LifecycleOwner lifecycleOwner) {
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData2;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData3;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData4;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData5;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData6;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData7;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData8;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        super.LJIILL(fragment, lifecycleOwner);
        C787530Uo8 c787530Uo8LIZ = C794060Uyf.LIZ(fragment);
        this.v = c787530Uo8LIZ;
        if (c787530Uo8LIZ != null && (mutableLiveData8 = c787530Uo8LIZ.a) != null) {
            mutableLiveData8.observe(fragment, new C507600Joh(new ALambdaS903S0100000_19(this, 407)));
        }
        C787530Uo8 c787530Uo8 = this.v;
        if (c787530Uo8 != null && (mutableLiveData7 = c787530Uo8.d) != null) {
            mutableLiveData7.observe(fragment, new C507600Joh(new ALambdaS903S0100000_19(this, 408)));
        }
        C787530Uo8 c787530Uo82 = this.v;
        if (c787530Uo82 != null && (mutableLiveData6 = c787530Uo82.e) != null) {
            mutableLiveData6.observe(fragment, new C507600Joh(new ALambdaS903S0100000_19(this, 409)));
        }
        C787530Uo8 c787530Uo83 = this.v;
        if (c787530Uo83 != null && (mutableLiveData5 = c787530Uo83.f) != null) {
            mutableLiveData5.observe(fragment, new C507600Joh(new ALambdaS903S0100000_19(this, 410)));
        }
        C787530Uo8 c787530Uo84 = this.v;
        if (c787530Uo84 != null && (mutableLiveData4 = c787530Uo84.b) != null) {
            mutableLiveData4.observe(fragment, new C507600Joh(new ALambdaS903S0100000_19(this, 411)));
        }
        C787530Uo8 c787530Uo85 = this.v;
        if (c787530Uo85 != null && (mutableLiveData3 = c787530Uo85.c) != null) {
            mutableLiveData3.observe(fragment, new C507600Joh(new ALambdaS903S0100000_19(this, 412)));
        }
        C787530Uo8 c787530Uo86 = this.v;
        if (c787530Uo86 != null && (mutableLiveData2 = c787530Uo86.g) != null) {
            mutableLiveData2.observe(fragment, new C507600Joh(new ALambdaS903S0100000_19(this, 413)));
        }
        C787530Uo8 c787530Uo87 = this.v;
        if (c787530Uo87 != null && (mutableLiveData = c787530Uo87.h) != null) {
            mutableLiveData.observe(fragment, new C507600Joh(new ALambdaS903S0100000_19(this, 414)));
        }
    }
}

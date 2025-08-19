package com.ss.android.ugc.aweme.hotspot.list;

import X.AbstractC1033950cu6;
import X.C1313890kBc;
import X.C1319970kLQ;
import X.C1320190kLm;
import X.C19818012Zb;
import X.C19818112Zc;
import X.C1HGI;
import X.C2178908Yu;
import X.C2227308hI;
import X.C930390aD4;
import X.C945530abU;
import X.InterfaceC1320060kLZ;
import X.InterfaceC945500abR;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchAdData;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.hotspot.list.HotSpotViewHolder;
import com.ss.android.ugc.aweme.hotspot.searchlegacy.HotSearchTitleTextView;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class HotSpotViewHolder extends RecyclerView.ViewHolder implements InterfaceC1320060kLZ<HotSearchItem> {
    public static final /* synthetic */ int r = 0;
    public final int a;
    public final boolean b;
    public final TextView c;
    public final HotSearchTitleTextView d;
    public final TextView e;
    public final RecyclerView f;
    public final RelativeLayout g;
    public C945530abU h;
    public final TextView i;
    public InterfaceC945500abR j;
    public long k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f10427m;
    public final View n;
    public final View o;
    public final LottieAnimationView p;
    public final Lazy q;

    public final Map<String, String> i2() {
        HotSpotParam hotSpotParamBl1;
        Map<String, String> mobLogMap;
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HotSpotMainViewModel hotSpotMainViewModel = (HotSpotMainViewModel) this.q.getValue();
        boolean z2 = false;
        if (hotSpotMainViewModel != null) {
            if (hotSpotMainViewModel.i != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                z2 = true;
            }
        }
        if (z2) {
            HotSpotMainViewModel hotSpotMainViewModel2 = (HotSpotMainViewModel) this.q.getValue();
            if (hotSpotMainViewModel2 != null && (hotSpotParamBl1 = hotSpotMainViewModel2.bl1()) != null && (mobLogMap = hotSpotParamBl1.getMobLogMap()) != null) {
                linkedHashMap.putAll(mobLogMap);
            }
            String str = (String) linkedHashMap.get("hotspot_params");
            if (str != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    jSONObject.remove("gid");
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.lis.hot33", "getHotspotParamsWithoutGid", "java/lang/Exception", ProfileManager.VERSION);
                }
                linkedHashMap.put("hotspot_params", str);
            }
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1320060kLZ
    public final void LLLLIL(C1313890kBc c1313890kBc) {
        this.j = c1313890kBc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotViewHolder(View itemView, int i) {
        boolean z;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = i;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        this.g = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mf3);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 307));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ksy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zkr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (HotSearchTitleTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ks1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.l = smartImageView;
        if (i == 1) {
            smartImageView.getHierarchy().setPlaceholderImage(R.color.__res_0x7f060e2f);
            RoundingParams roundingParams = new RoundingParams();
            roundingParams.setCornersRadius(UIUtils.dip2Px(UGFileUtilsKt.getContext(), 6.0f));
            smartImageView.getHierarchy().setRoundingParams(roundingParams);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ksx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.f10427m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yu__res_0x7f0aa223);
        this.p = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ks9);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vvh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.f = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(itemView.getContext()));
        if (i == 1) {
            this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0cz_res_0x7f0aabda);
            this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pu7);
        }
    }

    @Override // X.InterfaceC1320060kLZ
    /* renamed from: h2, reason: merged with bridge method [inline-methods] */
    public final void F0(final HotSearchItem hotSearchItem, final int i) {
        int i2;
        int position;
        float f;
        String string;
        HotSearchAdData adData;
        String string2;
        HotSearchAdData adData2;
        String logExtra;
        Object objCreateFailure;
        String mBoardSubType;
        float f2;
        int i3;
        if (hotSearchItem == null) {
            return;
        }
        if (!hotSearchItem.isPlaceholder()) {
            ViewUtils.LJIILIIL(this.n, 8);
            ViewUtils.LJIILIIL(this.o, 0);
        }
        if (this.b) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TextView textView = this.c;
            Intrinsics.checkNotNullParameter(textView, "textView");
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        i3 = R.color.__res_0x7f060097;
                    } else {
                        i3 = R.color.__res_0x7f060001;
                    }
                } else {
                    i3 = R.color.__res_0x7f060009;
                }
            } else {
                i3 = R.color.__res_0x7f06000a;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), i3));
        } else {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            TextView textView2 = this.c;
            Intrinsics.checkNotNullParameter(textView2, "textView");
            if (i < 3) {
                i2 = R.color.Secondary;
            } else {
                i2 = R.color.__res_0x7f060098;
            }
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context2.getResources(), i2));
        }
        TextView textView3 = this.c;
        Intrinsics.checkNotNullParameter(textView3, "textView");
        if (hotSearchItem.isPlaceholder()) {
            textView3.setText(textView3.getResources().getString(R.string.__res_0x7f11399c, Integer.valueOf(i + 1)));
        } else {
            if (hotSearchItem.getPosition() >= 0) {
                position = hotSearchItem.getPosition();
            } else {
                position = i + 1;
            }
            if (hotSearchItem.getRankPattern() == 0 && position > 0) {
                textView3.setText(textView3.getResources().getString(R.string.__res_0x7f11399c, Integer.valueOf(position)));
            } else if (hotSearchItem.getRankPattern() == 1) {
                textView3.setText("•");
            } else if (hotSearchItem.getRankPattern() == 2) {
                textView3.setText("商");
            }
        }
        TextView textView4 = this.c;
        boolean z = this.b;
        Intrinsics.checkNotNullParameter(textView4, "textView");
        if (Intrinsics.areEqual(textView4.getText().toString(), "商")) {
            if (z) {
                f2 = 11.0f;
            } else {
                f2 = 13.0f;
            }
            textView4.setTextSize(1, f2);
        } else {
            if (z) {
                f = 15.0f;
            } else {
                f = 17.0f;
            }
            textView4.setTextSize(1, f);
        }
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2_m_res_0x7f0abdfa);
        UrlModel trackUrl = null;
        if (textView5 != null) {
            HotSpotBoardTabStruct hotSpotBoardTabStruct = hotSearchItem.channelInfo;
            if (hotSpotBoardTabStruct != null) {
                mBoardSubType = hotSpotBoardTabStruct.getMBoardSubType();
            } else {
                mBoardSubType = null;
            }
            if (Intrinsics.areEqual(mBoardSubType, "hotspot_challenge")) {
                if (ABManager.getInstance().getBooleanValue(true, "hotpoint_flashmob_title_change", 31744, false)) {
                    textView5.setText(this.itemView.getContext().getString(R.string.__res_0x7f1139fa));
                }
                int iDp2px = UnitUtils.dp2px(12.0d);
                UIUtils.expandClickRegion(textView5, 0, iDp2px, 0, iDp2px);
                textView5.setVisibility(0);
                ViewExtensionFunctionsKt.onDebounceClick(500L, textView5, new ALambdaS501S0200000_28(hotSearchItem, this, 33));
            } else {
                textView5.setVisibility(8);
            }
        }
        if (hotSearchItem.isAd()) {
            ViewUtils.LJIILIIL(this.e, 8);
            ViewUtils.LJIILIIL(this.f10427m, 8);
        } else {
            ViewUtils.LJIILIIL(this.e, 0);
            this.e.setText(C1HGI.LIZIZ(hotSearchItem.getHotValue()));
            ViewUtils.LJIILIIL(this.f10427m, 0);
        }
        this.d.setHotSearchItem(hotSearchItem);
        if (hotSearchItem.getLabel() == 6) {
            LottieAnimationView lottieAnimationView = this.p;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView2 = this.p;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setRepeatCount(-1);
            }
            LottieAnimationView lottieAnimationView3 = this.p;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setAnimation("live_tag_new.json");
            }
            LottieAnimationView lottieAnimationView4 = this.p;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.playAnimation();
            }
        } else {
            LottieAnimationView lottieAnimationView5 = this.p;
            if (lottieAnimationView5 != null) {
                lottieAnimationView5.setVisibility(8);
            }
        }
        Map<Integer, Integer> map = C2178908Yu.LIZ;
        Context context3 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        C2178908Yu.LIZIZ(context3, this.d, hotSearchItem.getLabel(), hotSearchItem.getLabelUrl());
        TextView textView6 = this.i;
        if (this.b && hotSearchItem.getRoomCount() > 0) {
            string = this.itemView.getContext().getString(R.string.__res_0x7f113a02, Integer.valueOf(hotSearchItem.getRoomCount()), Integer.valueOf(hotSearchItem.getVideoCount()));
        } else if ((!this.b || hotSearchItem.getRoomCount() > 0) && hotSearchItem.getRoomCount() > 0) {
            string = this.itemView.getContext().getString(R.string.__res_0x7f113a01, Integer.valueOf(hotSearchItem.getVideoCount()), Integer.valueOf(hotSearchItem.getRoomCount()));
        } else {
            string = this.itemView.getContext().getString(R.string.__res_0x7f113a03, Integer.valueOf(hotSearchItem.getVideoCount()));
        }
        textView6.setText(string);
        if (hotSearchItem.getUrlModel() != null) {
            if (this.l.getWidth() > 0) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(hotSearchItem.getUrlModel()));
                lightenImageRequestBuilderLoad.resize(this.l.getWidth(), this.l.getHeight());
                lightenImageRequestBuilderLoad.into(this.l);
                lightenImageRequestBuilderLoad.display();
            } else {
                try {
                    int i4 = this.a;
                    if (i4 != 1) {
                        if (i4 == 2) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(hotSearchItem.getUrlModel()));
                            lightenImageRequestBuilderLoad2.resize(this.l.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070632), this.l.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070631));
                            lightenImageRequestBuilderLoad2.into(this.l);
                            lightenImageRequestBuilderLoad2.display();
                        } else {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(C2227308hI.LIZ(hotSearchItem.getUrlModel()));
                            lightenImageRequestBuilderLoad3.resize(this.l.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07062f), this.l.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070630));
                            lightenImageRequestBuilderLoad3.into(this.l);
                            lightenImageRequestBuilderLoad3.display();
                        }
                    } else {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load(C2227308hI.LIZ(hotSearchItem.getUrlModel()));
                        lightenImageRequestBuilderLoad4.resize(this.l.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07062f), this.l.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07062f));
                        lightenImageRequestBuilderLoad4.into(this.l);
                        lightenImageRequestBuilderLoad4.display();
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.lis.hot33", "secon2v", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
        } else {
            this.l.setImageResource(R.color.__res_0x7f060e2f);
        }
        AbstractC1033950cu6 abstractC1033950cu6 = new AbstractC1033950cu6() { // from class: X.0kM5
            @Override // X.AbstractC1033950cu6
            public final void LIZLLL(MotionEvent event, View view) {
                HotSearchAdData adData3;
                String string3;
                HotSearchAdData adData4;
                String logExtra2;
                UrlModel trackUrl2;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(event, "event");
                long jCurrentTimeMillis = System.currentTimeMillis();
                HotSpotViewHolder hotSpotViewHolder = this.b;
                if (jCurrentTimeMillis - hotSpotViewHolder.k < 500) {
                    return;
                }
                hotSpotViewHolder.k = System.currentTimeMillis();
                InterfaceC945500abR interfaceC945500abR = this.b.j;
                if (interfaceC945500abR != null) {
                    interfaceC945500abR.LIZ(hotSearchItem, view);
                }
                if (!this.b.b && CollectionUtils.isEmpty(hotSearchItem.getRelatedWords())) {
                    this.b.g.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1EFFFFFF"));
                }
                if (hotSearchItem.isFromNearby()) {
                    this.b.getClass();
                } else {
                    Context context4 = this.b.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    HotSearchItem hotSearchItem2 = hotSearchItem;
                    this.b.getClass();
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_topic_click", (Map<String, String>) C1320190kLm.LIZLLL(context4, hotSearchItem2, false, Integer.valueOf(i)), "com.ss.android.ugc.aweme.hotspot.list.HotSpotViewHolder", "com.ss.android.ugc.aweme.hotspot.list.HotSpotViewHolder$setContentView$onTouchListener$1", "onAction", "(Landroid/view/View;Landroid/view/MotionEvent;)V", "0");
                    Context context5 = this.b.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", (Map<String, String>) C1320190kLm.LJI(context5, hotSearchItem, i), "com.ss.android.ugc.aweme.hotspot.list.HotSpotViewHolder", "com.ss.android.ugc.aweme.hotspot.list.HotSpotViewHolder$setContentView$onTouchListener$1", "onAction", "(Landroid/view/View;Landroid/view/MotionEvent;)V", "0");
                }
                if (hotSearchItem.isAd() && (adData3 = hotSearchItem.getAdData()) != null && (string3 = Long.valueOf(adData3.getCreativeId()).toString()) != null && (adData4 = hotSearchItem.getAdData()) != null && (logExtra2 = adData4.getLogExtra()) != null) {
                    C19818112Zc c19818112ZcLIZJ = C19818012Zb.LIZJ("trending_word_ad", "click", string3, logExtra2, null, null, Boolean.FALSE, null);
                    c19818112ZcLIZJ.LIZLLL("hot_search_word", "refer");
                    c19818112ZcLIZJ.LJIIIZ();
                    ISendTrackService.LIZ.getClass();
                    ISendTrackService iSendTrackServiceLIZ = C930390aD4.LIZ();
                    HotSearchAdData adData5 = hotSearchItem.getAdData();
                    if (adData5 != null) {
                        trackUrl2 = adData5.getTrackUrl();
                    } else {
                        trackUrl2 = null;
                    }
                    iSendTrackServiceLIZ.LIZ("click", trackUrl2, Long.valueOf(Long.parseLong(string3)), logExtra2);
                }
            }
        };
        if (this.b) {
            abstractC1033950cu6.a = false;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.itemView, abstractC1033950cu6);
        Activity activity = ViewUtils.getActivity(this.itemView.getContext());
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        C1319970kLQ.LIZ(fragmentActivity, fragmentActivity, new ALambdaS245S0300000_22(fragmentActivity, hotSearchItem, this, 33));
        if (!CollectionUtils.isEmpty(hotSearchItem.getRelatedWords()) && hotSearchItem.getShowRelatedWords()) {
            int i5 = this.a;
            InterfaceC945500abR interfaceC945500abR = this.j;
            if (interfaceC945500abR != null) {
                this.h = new C945530abU(hotSearchItem, interfaceC945500abR, i5);
            }
            ViewUtils.LJIILIIL(this.f, 0);
        } else {
            int i6 = this.a;
            InterfaceC945500abR interfaceC945500abR2 = this.j;
            if (interfaceC945500abR2 != null) {
                this.h = new C945530abU(hotSearchItem, interfaceC945500abR2, i6);
            }
            ViewUtils.LJIILIIL(this.f, 8);
        }
        this.f.setAdapter(this.h);
        if (!hotSearchItem.getHasSentMob() && !hotSearchItem.isFromNearby() && !hotSearchItem.isPlaceholder()) {
            hotSearchItem.setHasSentMob(true);
            Context context4 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_topic_show", (Map<String, String>) C1320190kLm.LIZLLL(context4, hotSearchItem, false, Integer.valueOf(i)), "com.ss.android.ugc.aweme.hotspot.list.HotSpotViewHolder", "com.ss.android.ugc.aweme.hotspot.list.HotSpotViewHolder", "bindData", "(Lcom/ss/android/ugc/aweme/discover/model/HotSearchItem;I)V", "0");
            Context context5 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", (Map<String, String>) C1320190kLm.LJI(context5, hotSearchItem, i), "com.ss.android.ugc.aweme.hotspot.list.HotSpotViewHolder", "com.ss.android.ugc.aweme.hotspot.list.HotSpotViewHolder", "bindData", "(Lcom/ss/android/ugc/aweme/discover/model/HotSearchItem;I)V", "0");
            if (hotSearchItem.isAd() && (adData = hotSearchItem.getAdData()) != null && (string2 = Long.valueOf(adData.getCreativeId()).toString()) != null && (adData2 = hotSearchItem.getAdData()) != null && (logExtra = adData2.getLogExtra()) != null) {
                C19818112Zc c19818112ZcLIZJ = C19818012Zb.LIZJ("trending_word_ad", "show", string2, logExtra, null, null, Boolean.FALSE, null);
                c19818112ZcLIZJ.LIZLLL("hot_search_word", "refer");
                c19818112ZcLIZJ.LJIIIZ();
                ISendTrackService.LIZ.getClass();
                ISendTrackService iSendTrackServiceLIZ = C930390aD4.LIZ();
                HotSearchAdData adData3 = hotSearchItem.getAdData();
                if (adData3 != null) {
                    trackUrl = adData3.getTrackUrl();
                }
                iSendTrackServiceLIZ.LIZ("show", trackUrl, Long.valueOf(Long.parseLong(string2)), logExtra);
            }
        }
    }
}

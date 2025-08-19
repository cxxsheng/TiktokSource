package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1090710eNe;
import X.C1090720eNf;
import X.C1693090u3E;
import X.C1972707hK;
import X.C1994307ko;
import X.C21629519e6;
import X.C562730LvQ;
import X.C829940WaL;
import X.C841600Wt9;
import X.C882420Ycn;
import X.C979103lS;
import X.InterfaceC841560Wt5;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDanmakuSwitchModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleItemStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS94S0110000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class LPPDanmakuSwitchModule extends LongPressPanelAbsModule {
    public LongPressPanelCommonItemView g;
    public LongPressPanelViewModel h;
    public final String i = (String) PadCommonServiceImpl.LIZJ().LJJIFFI(AFLambdaS322S0000000_24.get$arr$(414), AFLambdaS322S0000000_24.get$arr$(415));

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPDanmakuSwitchModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPFeedbackAndControlSpace.PRIORITY_DAN_MAKU_SWITCH;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
        LiveData liveData;
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = LJIJ().LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (liveData = (LiveData) longPressPanelViewModelLIZLLL.f.getValue()) != null) {
            C979103lS.LIZ(liveData, LJIJ().LIZJ(), new AObjectS162S0100000_24(this, 62));
        }
    }

    public final void LJJIZ() {
        Set<String> setKeySet;
        String string;
        Object obj;
        C562730LvQ c562730LvQ = C1994307ko.b;
        FragmentActivity fragmentActivityLIZIZ = LJIJ().LIZIZ();
        c562730LvQ.getClass();
        String accountType = C562730LvQ.LIZ(fragmentActivityLIZIZ).getAccountType();
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        FragmentActivity fragmentActivityLIZIZ2 = LJIJ().LIZIZ();
        Aweme aweme = LJIL().getAweme();
        String str = LJIL().b;
        String str2 = LJIL().d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Bundle extras = LJIL().getExtras();
        if (extras != null && (setKeySet = extras.keySet()) != null) {
            for (String str3 : setKeySet) {
                Bundle extras2 = LJIL().getExtras();
                if (extras2 == null || (obj = extras2.get(str3)) == null || (string = obj.toString()) == null) {
                    string = "";
                }
                linkedHashMap.put(str3, string);
            }
        }
        iDanmakuServiceLIZ.V(fragmentActivityLIZIZ2, aweme, str, str2, "long_press", accountType, linkedHashMap);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        Aweme aweme;
        String aid;
        String authorUid;
        LVideoBriefStruct lVideoBriefStruct;
        int i;
        long j;
        String str;
        String str2;
        LongPressPanelParams longPressPanelParamsLJIL = LJIL();
        String requestId = null;
        if (longPressPanelParamsLJIL != null) {
            aweme = longPressPanelParamsLJIL.getAweme();
        } else {
            aweme = null;
        }
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        LJIL();
        if (iDanmakuServiceLIZ.v0(aweme)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", LJIL().b);
            eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
            String str3 = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                authorUid = "";
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            if (aweme != null) {
                requestId = aweme.getRequestId();
            }
            eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
            if (aweme != null && aweme.isCopyRightLongVideo() && (lVideoBriefStruct = aweme.lvideoBrief) != null) {
                AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
                if (albumInfoStruct != null) {
                    i = albumInfoStruct.groupSource;
                } else {
                    i = -1;
                }
                eventMapBuilderNewBuilder.appendParam("group_source", i);
                EpisodeInfoStructNew episodeInfoStructNew = lVideoBriefStruct.episodeInfo;
                if (episodeInfoStructNew != null) {
                    j = episodeInfoStructNew.episodeType;
                } else {
                    j = -1;
                }
                eventMapBuilderNewBuilder.appendParam("episode_type", j);
                AlbumInfoStruct albumInfoStruct2 = lVideoBriefStruct.albumInfo;
                if (albumInfoStruct2 == null || (str = albumInfoStruct2.albumId) == null) {
                    str = "";
                }
                eventMapBuilderNewBuilder.appendParam("album_id", str);
                EpisodeInfoStructNew episodeInfoStructNew2 = lVideoBriefStruct.episodeInfo;
                if (episodeInfoStructNew2 != null && (str2 = episodeInfoStructNew2.episodeId) != null) {
                    str3 = str2;
                }
                eventMapBuilderNewBuilder.appendParam("episode_id", str3);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_switch_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDanmakuSwitchModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDanmakuSwitchModule", "mobDanSwitchShow", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        ICastService companion = ICastService.LIZ.getInstance();
        Aweme aweme = params.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (companion.LJIIL(aid) || Intrinsics.areEqual(params.b, "search_music") || C21629519e6.LJJLIIIJLLLLLLLZ(params.getAweme()) || C1693090u3E.LJIILL(params.getAweme())) {
            return 8;
        }
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        if (!iDanmakuServiceLIZ.v0(params.getAweme())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIZI(Context context) throws Resources.NotFoundException {
        String aid;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        String str = this.i;
        Aweme aweme = LJIL().getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        boolean zT = iDanmakuServiceLIZ.T(str, aid);
        C1090720eNf c1090720eNfLIZ = C1090710eNe.LIZ(context, LJIL());
        if (zT) {
            c1090720eNfLIZ.H1(R.drawable.__res_0x7f082bd3);
            string = context.getResources().getString(R.string.__res_0x7f111a30);
        } else {
            c1090720eNfLIZ.E1(R.drawable.__res_0x7f082bd3);
            string = context.getResources().getString(R.string.__res_0x7f111a2f);
        }
        Intrinsics.checkNotNull(string);
        c1090720eNfLIZ.L1(string);
        LJJIJL(c1090720eNfLIZ, new ALambdaS94S0110000_24(zT, this, 11));
        return c1090720eNfLIZ;
    }

    public final void LJJJIL(View view) {
        LinkedHashMap linkedHashMap;
        MutableLiveData<Boolean> mutableLiveData;
        String string;
        Bundle extras = LJIL().getExtras();
        if (extras != null) {
            linkedHashMap = new LinkedHashMap();
            Set<String> setKeySet = extras.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                Object obj = extras.get(str);
                if (obj == null || (string = obj.toString()) == null) {
                    string = "";
                }
                linkedHashMap.put(str, string);
            }
        } else {
            linkedHashMap = null;
        }
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        Aweme aweme = LJIL().getAweme();
        String str2 = this.i;
        String str3 = LJIL().b;
        String str4 = LJIL().P;
        if (str4.length() == 0) {
            str4 = "long_press";
        }
        iDanmakuServiceLIZ.X(aweme, str2, str3, str4, linkedHashMap, true, true);
        LongPressPanelViewModel longPressPanelViewModel = this.h;
        if (longPressPanelViewModel != null && (mutableLiveData = longPressPanelViewModel.j) != null) {
            mutableLiveData.postValue(Boolean.TRUE);
        }
        DuxToast.showText(view.getContext(), "弹幕已开启");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) throws Resources.NotFoundException {
        String aid;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        String str = this.i;
        Aweme aweme = LJIL().getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        boolean zT = iDanmakuServiceLIZ.T(str, aid);
        this.h = LJIJ().LIZLLL();
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        this.g = longPressPanelCommonItemViewLIZ;
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082bd3, false);
        IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
        if (iDanmakuServiceLIZ2.M()) {
            string = context.getResources().getString(R.string.__res_0x7f111a2f);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = context.getResources().getString(R.string.__res_0x7f111a32);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        longPressPanelCommonItemViewLIZ.e2(string);
        LJJIL(longPressPanelCommonItemViewLIZ, zT, iDanmakuServiceLIZ, applicationContext);
        LongPressPanelCommonItemView longPressPanelCommonItemView = this.g;
        if (longPressPanelCommonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switcher");
            return null;
        }
        return longPressPanelCommonItemView;
    }

    public final void LJJIL(final LongPressPanelCommonItemView longPressPanelCommonItemView, boolean z, final IDanmakuService iDanmakuService, final Context context) {
        if (z) {
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            if (iDanmakuServiceLIZ.M()) {
                LPPModuleItemStruct lPPModuleItemStruct = this.e;
                if (lPPModuleItemStruct != null) {
                    lPPModuleItemStruct.getItemId();
                }
                longPressPanelCommonItemView.P1(new Function1<FrameLayout, Unit>() { // from class: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDanmakuSwitchModule$bindTail$3
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FrameLayout frameLayout) {
                        float f;
                        int i;
                        FrameLayout customTail = frameLayout;
                        Intrinsics.checkNotNullParameter(customTail, "$this$customTail");
                        if (customTail.getChildCount() == 0) {
                            LPPDanmakuSwitchModule lPPDanmakuSwitchModule = this.this$0;
                            lPPDanmakuSwitchModule.getClass();
                            LinearLayout linearLayout = new LinearLayout(customTail.getContext());
                            linearLayout.setGravity(17);
                            Context context2 = customTail.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            DuxTextView duxTextView = new DuxTextView(context2, null, 0);
                            duxTextView.setText(R.string.__res_0x7f111a2e);
                            if (lPPDanmakuSwitchModule.LJIL().H0.LIZIZ()) {
                                f = 13.0f;
                            } else {
                                f = 14.0f;
                            }
                            if (lPPDanmakuSwitchModule.LJIL().H0.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
                                i = R.color.__res_0x7f0608d3;
                            } else {
                                i = R.color.__res_0x7f0608d7;
                            }
                            duxTextView.setTextSize(1, f);
                            AhaUtil.Companion.getClass();
                            Context context3 = customTail.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            duxTextView.setTextColor(C829940WaL.LIZ(context3, i));
                            Context context4 = customTail.getContext();
                            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                            DuxImageView duxImageView = new DuxImageView(context4, null, 6, 0);
                            float f2 = 12;
                            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            float f3 = 16;
                            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            duxImageView.setImageResource(R.drawable.__res_0x7f082ad9);
                            Drawable drawable = duxImageView.getDrawable();
                            if (Build.VERSION.SDK_INT >= 29) {
                                if (drawable != null) {
                                    Context context5 = customTail.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                                    drawable.setColorFilter(new BlendModeColorFilter(C829940WaL.LIZ(context5, i), BlendMode.SRC_IN));
                                }
                            } else if (drawable != null) {
                                Context context6 = customTail.getContext();
                                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                                drawable.setColorFilter(C829940WaL.LIZ(context6, i), PorterDuff.Mode.SRC_IN);
                            }
                            duxImageView.setImageDrawable(drawable);
                            View view = new View(customTail.getContext());
                            linearLayout.addView(duxTextView);
                            linearLayout.addView(duxImageView, marginLayoutParams);
                            linearLayout.addView(view, new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                            customTail.addView(linearLayout);
                            if (lPPDanmakuSwitchModule.LJIL().LIZ() && !lPPDanmakuSwitchModule.LJIL().H0.LIZIZ()) {
                                LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
                                longPressPanelUtils.getClass();
                                LongPressPanelUtils.LJIILLIIL(duxTextView, null);
                                LppAdaptLargeFontModeExp.LIZ.getClass();
                                if (LppAdaptLargeFontModeExp.LIZLLL()) {
                                    LongPressPanelUtils.LJIJ(longPressPanelUtils, duxImageView, Integer.valueOf(LongPressPanelUtils.LIZLLL()), null, null, 12);
                                } else {
                                    LongPressPanelUtils.LJIJ(longPressPanelUtils, duxImageView, Integer.valueOf(LongPressPanelUtils.LIZJ()), null, null, 12);
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                LJJIJL(longPressPanelCommonItemView, new ALambdaS908S0100000_24(this, 420));
                return;
            }
        }
        DuxSwitch switchTail = longPressPanelCommonItemView.getSwitchTail();
        if (switchTail != null) {
            switchTail.LIZLLL();
        }
        DuxSwitch darkSwitchTail = longPressPanelCommonItemView.getDarkSwitchTail();
        if (darkSwitchTail != null) {
            darkSwitchTail.LIZLLL();
        }
        longPressPanelCommonItemView.a2(z, new CompoundButton.OnCheckedChangeListener() { // from class: X.0eDj
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                LinkedHashMap linkedHashMap;
                MutableLiveData<Boolean> mutableLiveData;
                String string;
                if (z2) {
                    LPPDanmakuSwitchModule lPPDanmakuSwitchModule = this.a;
                    Intrinsics.checkNotNull(compoundButton);
                    lPPDanmakuSwitchModule.LJJJIL(compoundButton);
                    this.a.LJJIL(longPressPanelCommonItemView, true, iDanmakuService, context);
                    return;
                }
                LPPDanmakuSwitchModule lPPDanmakuSwitchModule2 = this.a;
                Intrinsics.checkNotNull(compoundButton);
                Bundle extras = lPPDanmakuSwitchModule2.LJIL().getExtras();
                if (extras != null) {
                    linkedHashMap = new LinkedHashMap();
                    Set<String> setKeySet = extras.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                    for (String str : setKeySet) {
                        Object obj = extras.get(str);
                        if (obj == null || (string = obj.toString()) == null) {
                            string = "";
                        }
                        linkedHashMap.put(str, string);
                    }
                } else {
                    linkedHashMap = null;
                }
                IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
                Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
                Aweme aweme = lPPDanmakuSwitchModule2.LJIL().getAweme();
                String str2 = lPPDanmakuSwitchModule2.i;
                String str3 = lPPDanmakuSwitchModule2.LJIL().b;
                String str4 = lPPDanmakuSwitchModule2.LJIL().P;
                if (str4.length() == 0) {
                    str4 = "long_press";
                }
                iDanmakuServiceLIZ2.X(aweme, str2, str3, str4, linkedHashMap, false, true);
                LongPressPanelViewModel longPressPanelViewModel = lPPDanmakuSwitchModule2.h;
                if (longPressPanelViewModel != null && (mutableLiveData = longPressPanelViewModel.j) != null) {
                    mutableLiveData.postValue(Boolean.FALSE);
                }
                DuxToast.showText(compoundButton.getContext(), "弹幕已关闭");
                lPPDanmakuSwitchModule2.LJJII();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressPanelCommonItemView, new ACListenerS40S0100000_2(longPressPanelCommonItemView, 2079));
    }
}

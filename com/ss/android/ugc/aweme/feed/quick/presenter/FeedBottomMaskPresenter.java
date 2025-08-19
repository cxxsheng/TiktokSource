package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C09EE;
import X.C1025120cfr;
import X.C1227770hwi;
import X.C1390930mBs;
import X.C1390940mBt;
import X.C14AO;
import X.C192240102p;
import X.C2075407xt;
import X.C836440Wkp;
import X.C965970b8S;
import X.InterfaceC861103Hy;
import X.InterfaceC965980b8T;
import Y.AObserverS249S0100000_19;
import Y.AObserverS400S0200000_40;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.desc.VideoDescConstants$Status;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.mask.ui.MultiSegmentMaskView;
import com.ss.android.ugc.aweme.feed.mask.utils.CheckType;
import com.ss.android.ugc.aweme.feed.mask.utils.DynamicLightCheck;
import com.ss.android.ugc.aweme.feed.mask.utils.VideoBottomLightUtilsKt;
import com.ss.android.ugc.aweme.feed.mask.utils.VideoMaskChecker;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class FeedBottomMaskPresenter extends IExtendBusinessFeedKtAsyncPresenter<InterfaceC861103Hy, InterfaceC965980b8T> {
    public Triple<String, ? extends VerifyResult, ? extends List<C2075407xt>> A;
    public Pair<String, ? extends List<C2075407xt>> B;
    public boolean C;
    public boolean D;
    public FeedItemFragmentVM F;
    public JSONObject I;

    /* renamed from: J, reason: collision with root package name */
    public volatile boolean f10021J;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10022t = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 131));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 134));
    public final C965970b8S v = new C965970b8S(LJJJLIIL());
    public final String w = "FeedBottomMaskPresenter";
    public final Lazy x = LazyKt__LazyJVMKt.lazy((FeedBottomMaskPresenter$defaultMaskConfig$2) new Function0<C1390930mBs>() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter$defaultMaskConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C1390930mBs invoke() {
            return new C1390930mBs(0.68f, 240.0f, 1.0f, 64.0f);
        }
    });
    public final Lazy y = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(297));
    public final int z = 49;
    public VerifyResult E = VerifyResult.NORMAL;
    public final ConcurrentHashMap<String, String> G = new ConcurrentHashMap<>();
    public final List<C14AO> H = new ArrayList();

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter
    public final Class<InterfaceC861103Hy> LJJJJLL() {
        return InterfaceC861103Hy.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter
    public final Class<InterfaceC965980b8T> LJJJJZ() {
        return InterfaceC965980b8T.class;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class VerifyResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VerifyResult[] $VALUES;
        public static final VerifyResult NORMAL;
        public static final VerifyResult TEXTURE;

        public static EnumEntries<VerifyResult> getEntries() {
            return $ENTRIES;
        }

        public static VerifyResult[] values() {
            return (VerifyResult[]) $VALUES.clone();
        }

        static {
            VerifyResult verifyResult = new VerifyResult("NORMAL", 0);
            NORMAL = verifyResult;
            VerifyResult verifyResult2 = new VerifyResult("TEXTURE", 1);
            TEXTURE = verifyResult2;
            VerifyResult[] verifyResultArr = {verifyResult, verifyResult2};
            $VALUES = verifyResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(verifyResultArr);
        }

        public static VerifyResult valueOf(String str) {
            return (VerifyResult) Enum.valueOf(VerifyResult.class, str);
        }

        public VerifyResult(String str, int i) {
        }
    }

    public final MultiSegmentMaskView LJJL() {
        return (MultiSegmentMaskView) this.f10022t.getValue();
    }

    public final View LJJLI() {
        return (View) this.u.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        String aid = null;
        this.A = null;
        this.B = null;
        this.C = false;
        this.D = false;
        if (PlayerSettingCenter.getBottomMaskReport()) {
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS871S0100000_40(this, 133));
        }
        if (PlayerSettingCenter.INSTANCE.getVideoBrightConfig().LJJII()) {
            Lazy lazy = DynamicLightCheck.LIZ;
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                aid = awemeLJJIJLIJ.getAid();
            }
            DynamicLightCheck.LIZJ(aid);
        }
    }

    public final boolean LJJLIIIJLJLI() {
        if (!C192240102p.LIZJ(LJJIJLIJ()) && !C192240102p.LIZIZ(LJJIJLIJ()) && !C192240102p.LIZLLL(LJJIJLIJ())) {
            return false;
        }
        return true;
    }

    public static String LJJLIIIIJ(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return "visible";
            }
            if (num.intValue() == 4) {
                return "invisible";
            }
            if (num.intValue() == 8) {
                return "gone";
            }
            return "unknown";
        }
        return "unknown";
    }

    public final int LJJJZ(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLI(), R.id._4lb_res_0x7f0ac672);
        int measuredHeight = 0;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return 0;
        }
        int[] iArr = new int[2];
        UIUtils.getLocationInUpView(LJJLI(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr, false);
        int i2 = iArr[1];
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.desc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getMeasuredHeight();
        }
        return ((LJJLI().getMeasuredHeight() - i2) - measuredHeight) + i;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        MutableLiveData<Triple<Integer, Integer, Integer>> mutableLiveData;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        MutableLiveData<Pair<VideoDescConstants$Status, Integer>> mutableLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        this.F = feedItemFragmentVM;
        if (feedItemFragmentVM != null && (mutableLiveData2 = feedItemFragmentVM.L5) != null) {
            mutableLiveData2.observe(fragment, new C09EE(new ALambdaS924S0100000_40(this, 105)));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.F;
        if (feedItemFragmentVM2 != null && (qLiveData3 = feedItemFragmentVM2.v6) != null) {
            qLiveData3.observe(fragment, new AObserverS249S0100000_19(this, 21));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.F;
        if (feedItemFragmentVM3 != null && (qLiveData2 = feedItemFragmentVM3.u6) != null) {
            qLiveData2.observe(fragment, new AObserverS249S0100000_19(this, 22));
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.F;
        if (feedItemFragmentVM4 != null && (qLiveData = feedItemFragmentVM4.b) != null) {
            qLiveData.observe(fragment, new AObserverS400S0200000_40(this, (C1025120cfr) fragment, 1));
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.F;
        if (feedItemFragmentVM5 != null && (mutableLiveData = feedItemFragmentVM5.X6) != null) {
            mutableLiveData.observe(fragment, new C09EE(new ALambdaS924S0100000_40(this, 106)));
        }
    }

    public final void LJJLIIIJILLIZJL(boolean z) {
        float fLIZ;
        if (z) {
            fLIZ = ((C1390940mBt) this.y.getValue()).LIZ();
        } else {
            fLIZ = ((C1390930mBs) this.x.getValue()).LIZ();
        }
        int i = (int) fLIZ;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && awemeLJJIJLIJ.getAwemeType() == 3) {
            MultiSegmentMaskView multiSegmentMaskViewLJJL = LJJL();
            if (multiSegmentMaskViewLJJL != null) {
                int i2 = i + this.z;
                Lazy lazy = UtilsKt.LIZ;
                UtilsKt.LJI(UnitUtils.dp2px(i2), multiSegmentMaskViewLJJL);
                return;
            }
            return;
        }
        MultiSegmentMaskView multiSegmentMaskViewLJJL2 = LJJL();
        if (multiSegmentMaskViewLJJL2 == null) {
            return;
        }
        Lazy lazy2 = UtilsKt.LIZ;
        UtilsKt.LJI(UnitUtils.dp2px(i), multiSegmentMaskViewLJJL2);
    }

    public final void LJJLIIIJ(Integer num) {
        int height;
        MultiSegmentMaskView multiSegmentMaskViewLJJL = LJJL();
        if (multiSegmentMaskViewLJJL == null) {
            return;
        }
        int height2 = LJJLI().getHeight() - C1227770hwi.LIZIZ(UiSizeChangeExtKt.LJIIZILJ(R.id.nv7, LJJLI()), LJJLI())[1];
        if (num != null) {
            int iIntValue = num.intValue();
            View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.desc, LJJLI());
            if (viewLJIIZILJ != null) {
                height = viewLJIIZILJ.getHeight() - iIntValue;
            } else {
                height = 0;
            }
            height2 -= height;
        }
        List<InterfaceC965980b8T> listLJJJLIIL = LJJJLIIL();
        if (!(listLJJJLIIL instanceof Collection) || !listLJJJLIIL.isEmpty()) {
            for (InterfaceC965980b8T interfaceC965980b8T : listLJJJLIIL) {
                LJJIJLIJ();
                interfaceC965980b8T.LIZ();
            }
        }
        if (C192240102p.LIZJ(LJJIJLIJ())) {
            C836440Wkp c836440Wkp = new C836440Wkp();
            c836440Wkp.LIZ.setShader(new LinearGradient(1.0f, 0.0f, 1.0f, TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#09000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000")}, new float[]{0.0f, 0.381f, 1.0f}, Shader.TileMode.CLAMP));
            multiSegmentMaskViewLJJL.setBackground(c836440Wkp);
            Lazy lazy = UtilsKt.LIZ;
            UtilsKt.LJI(UnitUtils.dp2px(120), multiSegmentMaskViewLJJL);
            return;
        }
        if (C192240102p.LIZIZ(LJJIJLIJ())) {
            C836440Wkp c836440Wkp2 = new C836440Wkp();
            Lazy lazy2 = UtilsKt.LIZ;
            c836440Wkp2.LIZ.setShader(new LinearGradient(1.0f, 0.0f, 1.0f, UnitUtils.dp2px(r2) + height2, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#15000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#31000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57000000")}, new float[]{0.0f, 0.15f, 0.37f, 0.58f, 1.0f}, Shader.TileMode.CLAMP));
            multiSegmentMaskViewLJJL.setBackground(c836440Wkp2);
            UtilsKt.LJI(height2 + UnitUtils.dp2px(60), multiSegmentMaskViewLJJL);
            return;
        }
        if (!C192240102p.LIZLLL(LJJIJLIJ())) {
            return;
        }
        C836440Wkp c836440Wkp3 = new C836440Wkp();
        Lazy lazy3 = UtilsKt.LIZ;
        c836440Wkp3.LIZ.setShader(new LinearGradient(1.0f, 0.0f, 1.0f, UnitUtils.dp2px(r2) + height2, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57000000")}, new float[]{0.0f, 0.2f, 0.36f, 0.57f, 1.0f}, Shader.TileMode.CLAMP));
        multiSegmentMaskViewLJJL.setBackground(c836440Wkp3);
        UtilsKt.LJI(height2 + UnitUtils.dp2px(90), multiSegmentMaskViewLJJL);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJJI(java.lang.Integer r14) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter.LJJLIIIJJI(java.lang.Integer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLL(kotlin.Pair<? extends com.ss.android.ugc.aweme.feed.desc.VideoDescConstants$Status, java.lang.Integer> r16) {
        /*
            Method dump skipped, instructions count: 1462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter.LJJJLL(kotlin.Pair):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.A = null;
        this.B = null;
        this.C = false;
        this.D = false;
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS871S0100000_40(this, 132));
    }

    public final void LJJLIIIJJIZ(int i, Integer num, String str, String str2, Map map) {
        float fFloatValue;
        float fFloatValue2;
        String desc;
        C14AO c14aoLIZJ;
        String aid;
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        String str3;
        String str4;
        String strName;
        Object objValueOf4;
        Object obj;
        Object obj2;
        Object rawAdInfo;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData;
        CheckType checkType;
        Video video;
        Video video2;
        Float fLJII = CommonAdUtilsKt.LJII(LJJIJLIJ(), "brightness_mean");
        Float fLJII2 = CommonAdUtilsKt.LJII(LJJIJLIJ(), "bright_ratio_mean");
        Float fLJII3 = CommonAdUtilsKt.LJII(LJJIJLIJ(), "diff_overexposure_ratio");
        Float fLJII4 = CommonAdUtilsKt.LJII(LJJIJLIJ(), "overexposure_ratio_mean");
        Float fLJII5 = CommonAdUtilsKt.LJII(LJJIJLIJ(), "std_brightness");
        Pair<Float, Float> pairLIZ = VideoBottomLightUtilsKt.LIZ(LJJIJLIJ());
        Float fLIZIZ = VideoBottomLightUtilsKt.LIZIZ("std_br_l", LJJIJLIJ(), 4);
        if (fLIZIZ != null) {
            fFloatValue = fLIZIZ.floatValue();
        } else {
            fFloatValue = -1.0f;
        }
        Float fLIZIZ2 = VideoBottomLightUtilsKt.LIZIZ("ratio_br_l", LJJIJLIJ(), 4);
        if (fLIZIZ2 != null) {
            fFloatValue2 = fLIZIZ2.floatValue();
        } else {
            fFloatValue2 = -1.0f;
        }
        if (PlayerSettingCenter.INSTANCE.getVideoBrightConfig().LJJII()) {
            Map<String, C14AO> map2 = VideoMaskChecker.LIZ;
            desc = null;
            c14aoLIZJ = VideoMaskChecker.LIZJ(LJJIJLIJ(), LJJLI(), LJJL(), null, CheckType.OBTAIN);
        } else {
            desc = null;
            c14aoLIZJ = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        eventMapBuilderNewBuilder.appendParam("video_brightness", fLJII);
        eventMapBuilderNewBuilder.appendParam("bright_ratio_mean", fLJII2);
        eventMapBuilderNewBuilder.appendParam("diff_overexposure_ratio", fLJII3);
        eventMapBuilderNewBuilder.appendParam("overexposure_ratio_mean", fLJII4);
        eventMapBuilderNewBuilder.appendParam("std_brightness", fLJII5);
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = desc;
        }
        eventMapBuilderNewBuilder.appendParam("aid", aid);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (video2 = awemeLJJIJLIJ2.getVideo()) != null) {
            objValueOf = Integer.valueOf(video2.getHeight());
        } else {
            objValueOf = desc;
        }
        eventMapBuilderNewBuilder.appendParam("video_height", objValueOf);
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null && (video = awemeLJJIJLIJ3.getVideo()) != null) {
            objValueOf2 = Integer.valueOf(video.getWidth());
        } else {
            objValueOf2 = desc;
        }
        eventMapBuilderNewBuilder.appendParam("video_width", objValueOf2);
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null) {
            objValueOf3 = Boolean.valueOf(awemeLJJIJLIJ4.isAd());
        } else {
            objValueOf3 = desc;
        }
        eventMapBuilderNewBuilder.appendParam("is_ad", objValueOf3);
        eventMapBuilderNewBuilder.appendParam("bottom_mask_visibility", str2);
        eventMapBuilderNewBuilder.appendParam("bottom_mask_height", num);
        eventMapBuilderNewBuilder.appendParam("bottom_mask_alpha", i);
        eventMapBuilderNewBuilder.appendParam("bottom_std_brightness_from_transform", Float.valueOf(fFloatValue));
        eventMapBuilderNewBuilder.appendParam("bottom_video_brightness_from_transform", Float.valueOf(fFloatValue2));
        eventMapBuilderNewBuilder.appendParam("bottom_std_brightness_from_upload", pairLIZ.getSecond());
        eventMapBuilderNewBuilder.appendParam("bottom_video_brightness_from_upload", pairLIZ.getFirst());
        if (c14aoLIZJ != null) {
            str3 = c14aoLIZJ.LJI;
        } else {
            str3 = desc;
        }
        eventMapBuilderNewBuilder.appendParam("calculate_message", str3);
        if (c14aoLIZJ != null) {
            str4 = c14aoLIZJ.LJII;
        } else {
            str4 = desc;
        }
        eventMapBuilderNewBuilder.appendParam("calculate_bright_from", str4);
        if (c14aoLIZJ != null && (checkType = c14aoLIZJ.LJIIIIZZ) != null) {
            strName = checkType.name();
        } else {
            strName = desc;
        }
        eventMapBuilderNewBuilder.appendParam("check_type_final_work", strName);
        if (c14aoLIZJ != null) {
            objValueOf4 = Float.valueOf(c14aoLIZJ.LJ);
        } else {
            objValueOf4 = desc;
        }
        eventMapBuilderNewBuilder.appendParam("calculate_alpha", objValueOf4);
        if (c14aoLIZJ != null) {
            obj = c14aoLIZJ.LJFF;
        } else {
            obj = desc;
        }
        eventMapBuilderNewBuilder.appendParam("calculate_bottom_index", obj);
        eventMapBuilderNewBuilder.appendParam("dl_total_count", ((ArrayList) this.H).size());
        C14AO c14ao = (C14AO) CollectionsKt___CollectionsKt.firstOrNull((List) this.H);
        if (c14ao != null) {
            obj2 = c14ao.LIZJ;
        } else {
            obj2 = desc;
        }
        eventMapBuilderNewBuilder.appendParam("dl_sample_interval", obj2);
        eventMapBuilderNewBuilder.appendParam("dl_calculate_alpha", CollectionsKt___CollectionsKt.joinToString$default(this.H, Constants.ACCEPT_TIME_SEPARATOR_SP, desc, desc, 0, desc, AFLambdaS398S0000000_40.get$arr$(54), 30, desc));
        eventMapBuilderNewBuilder.appendParam("dl_luminance_list", CollectionsKt___CollectionsKt.joinToString$default(this.H, Constants.ACCEPT_TIME_SEPARATOR_SP, desc, desc, 0, desc, AFLambdaS398S0000000_40.get$arr$(55), 30, desc));
        Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
        if (awemeLJJIJLIJ5 != null && awemeLJJIJLIJ5.isAd()) {
            Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
            if (awemeLJJIJLIJ6 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ6)) != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null) {
                rawAdInfo = awemeAdData.getRawAdInfo();
            } else {
                rawAdInfo = desc;
            }
            eventMapBuilderNewBuilder.appendParam("ad_info", rawAdInfo);
        }
        eventMapBuilderNewBuilder.appendParam("report_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_mask_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter", "reportMaskInfo", "(Ljava/lang/String;Ljava/util/Map;ILjava/lang/String;Ljava/lang/Integer;)V", "0");
        Log log = Log.INSTANCE;
        String str5 = this.w;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" report : video desc = ");
        Aweme awemeLJJIJLIJ7 = LJJIJLIJ();
        if (awemeLJJIJLIJ7 != null) {
            desc = awemeLJJIJLIJ7.getDesc();
        }
        sb.append(desc);
        sb.append(", records = ");
        sb.append(map);
        log.d(str5, StringBuilderCache.release(sb));
        map.remove("desc_expand_visibility");
        map.remove("desc_collapse_visibility");
        ((ArrayList) this.H).clear();
    }
}

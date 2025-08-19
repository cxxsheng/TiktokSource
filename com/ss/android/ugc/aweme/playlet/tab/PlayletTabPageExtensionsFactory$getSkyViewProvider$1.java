package com.ss.android.ugc.aweme.playlet.tab;

import X.C03FO;
import X.C0UST;
import X.C1009230cGE;
import X.C1231970i3U;
import X.C1693260u3V;
import X.C1ER5;
import X.C2202031B0c;
import X.C2202041B0d;
import X.C963560b4Z;
import X.InterfaceC1659530tB6;
import X.InterfaceC2332408yF;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.playlet.exp.PlayletTabDefaultStyleExp;
import com.ss.android.ugc.aweme.playlet.tab.skywindow.PlayletXTabSkyLightView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS121S0400000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class PlayletTabPageExtensionsFactory$getSkyViewProvider$1 implements SkyViewProvider {
    public final /* synthetic */ PlayletTabPageExtensionsFactory a;

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void Ln(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void WR(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider, X.InterfaceC994480bsR
    public final String f1() {
        return "homepage_playlet_stream";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final String fz() {
        return "hidePlayletLight";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void gF(View view) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void qN() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void vg(View view) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void yo(View view, String str, String str2) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final String CR() {
        String strLIZIZ;
        C2202041B0d c2202041B0d = C2202031B0c.LIZ;
        C2202041B0d c2202041B0d2 = C2202031B0c.LIZ;
        if (c2202041B0d2 == null || (strLIZIZ = c2202041B0d2.LIZIZ()) == null) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11b861);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return strLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final boolean kJ() {
        if (!PlayletTabDefaultStyleExp.LIZ()) {
            return false;
        }
        C2202041B0d c2202041B0d = C2202031B0c.LIZ;
        if (c2202041B0d != null && c2202041B0d.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void jT() {
        Map<String, String> map = PlayletTabLogger.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(PlayletTabLogger.LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_capsule_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger", "com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger", "logSkyLightEntryClick", "()V", ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final boolean IQ() {
        BaseListFragmentPanel baseListFragmentPanel;
        Fragment fragmentP;
        C1009230cGE c1009230cGE;
        MutableLiveData<C963560b4Z> mutableLiveData;
        MutableLiveData<C963560b4Z> mutableLiveData2;
        C963560b4Z value;
        MutableLiveData<Integer> mutableLiveData3;
        C963560b4Z value2;
        if (SettingsManager.getInstance().getBooleanValue("playlet_cold_start_auto_close_skylight", false)) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.a.h;
            if ((interfaceC1659530tB6 instanceof C1231970i3U) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null && (fragmentP = baseListFragmentPanel.getFragmentP()) != null && !fragmentP.isDetached() && (c1009230cGE = (C1009230cGE) ViewModelProviders.of(fragmentP).get(C1009230cGE.class)) != null && ((((mutableLiveData = c1009230cGE.f) != null && (value2 = mutableLiveData.getValue()) != null && value2.LIZ == 4) || ((mutableLiveData2 = c1009230cGE.f) != null && (value = mutableLiveData2.getValue()) != null && value.LIZ == 3)) && (mutableLiveData3 = c1009230cGE.i) != null)) {
                mutableLiveData3.postValue(1);
            }
        }
        if (!SettingsManager.getInstance().getBooleanValue("playlet_cold_start_auto_close_skylight", false)) {
            return false;
        }
        return true;
    }

    public final void LJJIIJZLJL() {
        String previousPage;
        Observable observableSubscribeOn;
        FeedParam feedParamP;
        PlayletTabDataPreload playletTabDataPreload = PlayletTabDataPreload.LIZ;
        PlayletTabPageExtensionsFactory playletTabPageExtensionsFactory = this.a;
        boolean z = playletTabPageExtensionsFactory.e;
        InterfaceC1659530tB6 interfaceC1659530tB6 = playletTabPageExtensionsFactory.h;
        String str = null;
        if (interfaceC1659530tB6 != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null) {
            previousPage = feedParamP.getPreviousPage();
        } else {
            previousPage = null;
        }
        if (Intrinsics.areEqual(previousPage, "toufanglahuo")) {
            str = "toufanglahuo";
        }
        Observable observableLIZLLL = PlayletTabDataPreload.LIZLLL(playletTabDataPreload, z, "homepage_playlet_stream", false, null, str, 8);
        if (observableLIZLLL != null && (observableSubscribeOn = observableLIZLLL.subscribeOn(Schedulers.io())) != null) {
            observableSubscribeOn.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this.a, 321), 82), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this.a, 322), 82));
        }
    }

    public PlayletTabPageExtensionsFactory$getSkyViewProvider$1(PlayletTabPageExtensionsFactory playletTabPageExtensionsFactory) {
        this.a = playletTabPageExtensionsFactory;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final Drawable KQ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            C1693260u3V c1693260u3V = C1693260u3V.LIZIZ;
            final PlayletTabPageExtensionsFactory playletTabPageExtensionsFactory = this.a;
            c1693260u3V.LJIILJJIL("playlet_tab", new InterfaceC2332408yF() { // from class: X.1B1N
                @Override // X.InterfaceC2332408yF
                public final void onFailure(String error) {
                    C1009220cGD c1009220cGD;
                    View view;
                    Intrinsics.checkNotNullParameter(error, "error");
                    InterfaceC1659530tB6 interfaceC1659530tB6 = playletTabPageExtensionsFactory.h;
                    if ((interfaceC1659530tB6 instanceof C1009220cGD) && (c1009220cGD = (C1009220cGD) interfaceC1659530tB6) != null && (view = c1009220cGD.x2) != null) {
                        view.setBackground(context.getDrawable(R.drawable.__res_0x7f084c12));
                    }
                }

                @Override // X.InterfaceC2332408yF
                public final void onSuccess(String result) {
                    ImageView imageView;
                    C1009220cGD c1009220cGD;
                    Intrinsics.checkNotNullParameter(result, "result");
                    InterfaceC1659530tB6 interfaceC1659530tB6 = playletTabPageExtensionsFactory.h;
                    View view = null;
                    if ((interfaceC1659530tB6 instanceof C1009220cGD) && (c1009220cGD = (C1009220cGD) interfaceC1659530tB6) != null) {
                        view = c1009220cGD.x2;
                    }
                    if ((view instanceof ImageView) && (imageView = (ImageView) view) != null) {
                        imageView.getLayoutParams().height = MathKt__MathJVMKt.roundToInt((ScreenUtils.getScreenWidth() * 582.0f) / 390);
                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        ImageUtil.LJII(imageView, result);
                    }
                }
            });
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.PlayletTabPageExtensionsFactory$getSkyViewProvider$1", "gtopba", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJJIIJ(View view) {
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("refresh_way", PlayletTabLogger.LJI));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(PlayletTabLogger.LIZ());
        eventMapBuilderNewBuilder.appendParam(mapMutableMapOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_playlet_tab_refresh", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger", "com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger", "logRefreshPlayletTab", "(Ljava/util/Map;)V", ProfileManager.VERSION);
        LJJIIJZLJL();
        PlayletTabPageExtensionsFactory playletTabPageExtensionsFactory = this.a;
        if (playletTabPageExtensionsFactory.e) {
            playletTabPageExtensionsFactory.e = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void Gf(C1ER5 controller, View view) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.a.getClass();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void Ot(View view, List<? extends Aweme> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJJIIJ(view);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void II(Context context, View view) {
        Boolean value;
        Intrinsics.checkNotNullParameter(context, "context");
        MutableLiveData<Boolean> mutableLiveData = PlayletTabLogger.LJ;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        PlayletTabPageExtensionsFactory playletTabPageExtensionsFactory = this.a;
        PlayletXTabSkyLightView playletXTabSkyLightView = playletTabPageExtensionsFactory.g;
        if (playletXTabSkyLightView != null) {
            Map<String, String> mapLJJIIJZLJL = playletTabPageExtensionsFactory.LJJIIJZLJL();
            MutableLiveData<Boolean> mutableLiveData2 = PlayletTabLogger.LIZJ;
            if (mutableLiveData2 != null) {
                value = mutableLiveData2.getValue();
            } else {
                value = null;
            }
            playletXTabSkyLightView.LJ(mapLJJIIJZLJL, value, Boolean.FALSE, null);
        }
        EventBusWrapper.post(new C0UST(false));
    }

    public static void LJJIIZ(InterfaceC1659530tB6 interfaceC1659530tB6, boolean z) {
        BaseListFragmentPanel baseListFragmentPanel;
        Fragment fragmentP;
        C1009230cGE c1009230cGE = null;
        if ((interfaceC1659530tB6 instanceof C1231970i3U) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null && (fragmentP = baseListFragmentPanel.getFragmentP()) != null && !fragmentP.isDetached() && fragmentP.getActivity() != null) {
            c1009230cGE = (C1009230cGE) ViewModelProviders.of(fragmentP).get(C1009230cGE.class);
        }
        MutableLiveData<Boolean> mutableLiveData = PlayletTabLogger.LJ;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Boolean.valueOf(z));
        }
        if (z) {
            if (c1009230cGE != null) {
                MutableLiveData<C963560b4Z> mutableLiveData2 = c1009230cGE.f;
                if (mutableLiveData2 != null) {
                    mutableLiveData2.postValue(new C963560b4Z(2, 2));
                }
                MutableLiveData<Integer> mutableLiveData3 = c1009230cGE.i;
                if (mutableLiveData3 != null) {
                    mutableLiveData3.postValue(3);
                    return;
                }
                return;
            }
            return;
        }
        if (c1009230cGE == null) {
            return;
        }
        MutableLiveData<C963560b4Z> mutableLiveData4 = c1009230cGE.f;
        if (mutableLiveData4 != null) {
            mutableLiveData4.postValue(new C963560b4Z(4, 2));
        }
        MutableLiveData<Integer> mutableLiveData5 = c1009230cGE.i;
        if (mutableLiveData5 == null) {
            return;
        }
        mutableLiveData5.postValue(1);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final View ec(Context context, InterfaceC1659530tB6 feedContext) {
        Fragment fragmentP;
        BaseListFragmentPanel baseListFragmentPanel;
        Fragment fragmentP2;
        Fragment fragmentP3;
        Boolean value;
        BaseListFragmentPanel baseListFragmentPanel2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.a.h = feedContext;
        if (!PlayletTabDefaultStyleExp.LIZ()) {
            return null;
        }
        C2202041B0d c2202041B0d = C2202031B0c.LIZ;
        if (c2202041B0d != null && c2202041B0d.LIZ()) {
            return null;
        }
        Map<String, String> mapLJJIIJZLJL = this.a.LJJIIJZLJL();
        PlayletTabPageExtensionsFactory playletTabPageExtensionsFactory = this.a;
        boolean z = feedContext instanceof C1231970i3U;
        if (z && (baseListFragmentPanel2 = (BaseListFragmentPanel) feedContext) != null) {
            fragmentP = baseListFragmentPanel2.getFragmentP();
        } else {
            fragmentP = null;
        }
        PlayletTabPageExtensionsFactory playletTabPageExtensionsFactory2 = this.a;
        playletTabPageExtensionsFactory.g = new PlayletXTabSkyLightView(context, "homepage_playlet_stream", "homepage_playlet_stream", fragmentP, playletTabPageExtensionsFactory2.b, mapLJJIIJZLJL, true, playletTabPageExtensionsFactory2.c, new ALambdaS121S0400000_46(playletTabPageExtensionsFactory2, (PlayletTabPageExtensionsFactory) this, (PlayletTabPageExtensionsFactory$getSkyViewProvider$1) feedContext, (InterfaceC1659530tB6) mapLJJIIJZLJL, (Map<String, String>) 4), new ALambdaS930S0100000_46(this, 730));
        if (z) {
            BaseListFragmentPanel baseListFragmentPanel3 = (BaseListFragmentPanel) feedContext;
            if (baseListFragmentPanel3 != null && (fragmentP3 = baseListFragmentPanel3.getFragmentP()) != null) {
                PlayletTabPageExtensionsFactory playletTabPageExtensionsFactory3 = this.a;
                MutableLiveData<Integer> mutableLiveData = PlayletTabLogger.LIZLLL;
                if (mutableLiveData != null) {
                    mutableLiveData.observe(fragmentP3, new C03FO(new ALambdaS930S0100000_46(playletTabPageExtensionsFactory3, 731)));
                }
                playletTabPageExtensionsFactory3.LJJIIJ();
                MutableLiveData<Boolean> mutableLiveData2 = PlayletTabLogger.LIZJ;
                if (mutableLiveData2 != null) {
                    mutableLiveData2.observe(fragmentP3, new C03FO(new ALambdaS930S0100000_46(playletTabPageExtensionsFactory3, 732)));
                }
                PlayletXTabSkyLightView playletXTabSkyLightView = playletTabPageExtensionsFactory3.g;
                if (playletXTabSkyLightView != null) {
                    MutableLiveData<Boolean> mutableLiveData3 = PlayletTabLogger.LJFF;
                    if (mutableLiveData3 != null) {
                        value = mutableLiveData3.getValue();
                    } else {
                        value = null;
                    }
                    playletXTabSkyLightView.LJ(null, null, null, value);
                }
                MutableLiveData<Boolean> mutableLiveData4 = PlayletTabLogger.LJFF;
                if (mutableLiveData4 != null) {
                    mutableLiveData4.observe(fragmentP3, new C03FO(new ALambdaS930S0100000_46(playletTabPageExtensionsFactory3, 733)));
                }
            }
            if (z && (baseListFragmentPanel = (BaseListFragmentPanel) feedContext) != null && (fragmentP2 = baseListFragmentPanel.getFragmentP()) != null) {
                PlayletTabLogger.LJII.observe(fragmentP2, new C03FO(new ALambdaS518S0200000_46(this, feedContext, 156)));
            }
        }
        return this.a.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
    public final void CO(Context context, String str, View view) {
        Boolean value;
        Intrinsics.checkNotNullParameter(context, "context");
        MutableLiveData<Boolean> mutableLiveData = PlayletTabLogger.LJ;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        PlayletTabPageExtensionsFactory playletTabPageExtensionsFactory = this.a;
        PlayletXTabSkyLightView playletXTabSkyLightView = playletTabPageExtensionsFactory.g;
        if (playletXTabSkyLightView != null) {
            Map<String, String> mapLJJIIJZLJL = playletTabPageExtensionsFactory.LJJIIJZLJL();
            MutableLiveData<Boolean> mutableLiveData2 = PlayletTabLogger.LIZJ;
            if (mutableLiveData2 != null) {
                value = mutableLiveData2.getValue();
            } else {
                value = null;
            }
            playletXTabSkyLightView.LJ(mapLJJIIJZLJL, value, Boolean.TRUE, null);
        }
        EventBusWrapper.post(new C0UST(true));
    }
}

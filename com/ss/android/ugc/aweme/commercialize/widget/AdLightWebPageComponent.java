package com.ss.android.ugc.aweme.commercialize.widget;

import X.C05GR;
import X.C146D;
import X.C1549140qJ3;
import X.C1552100qNp;
import X.C1552860qP3;
import X.C1555950qU2;
import X.C1556020qU9;
import X.C1556130qUK;
import X.C1556270qUY;
import X.C1556310qUc;
import X.C1556320qUd;
import X.C1556340qUf;
import X.C1572540qun;
import X.C1673830tYA;
import X.C195J;
import X.C2220521Bol;
import X.C929190aB8;
import X.C951690alQ;
import X.InterfaceC1556170qUO;
import X.InterfaceC1557270qWA;
import X.InterfaceC537170KvI;
import X.InterfaceC675050QTc;
import X.InterfaceC944310aZW;
import X.RunnableC1556260qUX;
import X.RunnableC1556330qUe;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bullet.business.PreRenderWebViewBusiness;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.views.bottomdialog.DatePickerDialog;
import com.ss.android.ugc.aweme.commercialize.views.bottomdialog.OptionListPickerDialog;
import com.ss.android.ugc.aweme.commercialize.widget.AdLightWebPageComponent;
import com.ss.android.ugc.aweme.experiment.AdVideoOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS13S2300000_31;
import kotlin.jvm.internal.ALambdaS156S1100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdLightWebPageComponent extends BaseAdFeedComponent {
    public static final /* synthetic */ int F = 0;
    public C1555950qU2 A;
    public C1572540qun B;
    public C195J C;
    public final RunnableC1556330qUe D;
    public final RunnableC1556260qUX E;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.LIGHT_WEB_PAGE;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C1572540qun c1572540qun;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            C195J c195j = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1572540qun = (C1572540qun) viewModelProviderLIZ.get(C1572540qun.class);
            } else {
                c1572540qun = null;
            }
            this.B = c1572540qun;
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ2 != null) {
                c195j = (C195J) viewModelProviderLIZ2.get(C195J.class);
            }
            this.C = c195j;
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        Fragment fragment;
        FragmentActivity activity;
        super.LJJJJLI();
        EventBusWrapper.unregister(this);
        if (this.A != null && (fragment = this.a.getFragment()) != null && (activity = fragment.getActivity()) != null) {
            ThreadUtils.LIZ(this.D);
            C1552860qP3.LIZLLL(R.id._0d_res_0x7f0a0474, activity);
            this.A = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        AwemeRawAd awemeRawAdLIZIZ;
        String strLIZ;
        super.LJJJJJL();
        EventBusWrapper.register(this);
        Aweme aweme = this.a.getAweme();
        String strLIZ2 = C1556270qUY.LIZ(aweme);
        if (strLIZ2 != null && strLIZ2.length() > 0 && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getWebviewType() == 0) {
            Aweme aweme2 = this.a.getAweme();
            Fragment fragment = this.a.getFragment();
            if (fragment != null && fragment.getActivity() != null && (strLIZ = C1556270qUY.LIZ(aweme2)) != null && strLIZ.length() > 0) {
                if (AdVideoOptAB.LIZJ) {
                    if (aweme2 != null) {
                        String aid = aweme2.getAid();
                        if (aid != null) {
                            WeakReference weakReference = new WeakReference(this.E);
                            C1555950qU2.A = aid;
                            ((HashMap) C1555950qU2.B).put(aid, weakReference);
                        }
                        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                        if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.isPreloadExtraWeb()) {
                            long j = AdVideoOptAB.LIZLLL;
                            if (j > 0) {
                                this.a.LJIIIIZZ(2, null).postDelayed(new Runnable() { // from class: X.0qUa
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.a.D.run();
                                    }
                                }, j);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                LJJLIIIJJIZ(strLIZ);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0qUX] */
    public AdLightWebPageComponent(final C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.D = RunnableC1556330qUe.a;
        this.E = new Runnable() { // from class: X.0qUX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZ = C1556270qUY.LIZ(provider.getAweme());
                if (strLIZ != null) {
                    this.LJJLIIIJJIZ(strLIZ);
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJLIIIJJIZ(String str) {
        FragmentActivity activity;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        String qponLightUrl;
        String lightWebUrl;
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        final Aweme aweme = this.a.getAweme();
        Fragment fragment2 = this.a.getFragment();
        String eventType = this.a.getEventType();
        if (activity == null) {
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        int qponPopupRatio = 0;
        if (aweme != null && (((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (lightWebUrl = awemeRawAdLIZIZ.getLightWebUrl()) == null || lightWebUrl.length() <= 0) && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (qponLightUrl = awemeRawAdLIZIZ2.getQponLightUrl()) != null && qponLightUrl.length() > 0)) {
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null) {
                qponPopupRatio = awemeRawAdLIZIZ3.getQponPopupRatio();
            }
            double d = qponPopupRatio / 1000.0d;
            if (d > 0.1d && d < 10.0d) {
                intRef.element = ScreenUtils.getScreenHeight(activity) - ((int) (ScreenUtils.getScreenWidth(activity) / d));
            }
        }
        C1556130qUK c1556130qUK = new C1556130qUK();
        c1556130qUK.LIZ(new ALambdaS13S2300000_31(str, fragment2, aweme, eventType, intRef, 2));
        C1555950qU2 c1555950qU2LIZJ = C1552860qP3.LIZJ(activity, (C1556020qU9) c1556130qUK.LIZ);
        this.A = c1555950qU2LIZJ;
        c1555950qU2LIZJ.setCallback(new InterfaceC1556170qUO() { // from class: X.0qUq
            @Override // X.InterfaceC1556170qUO
            public final void onHide() {
                QArchLiveData<Boolean> qArchLiveData;
                C1572540qun c1572540qun = this.LIZ.B;
                if (c1572540qun != null && (qArchLiveData = c1572540qun.a) != null) {
                    qArchLiveData.postValue(Boolean.FALSE);
                }
            }

            @Override // X.InterfaceC1556170qUO
            public final void LIZ() {
                C1673830tYA<String> c1673830tYA;
                String aid;
                AdLightWebPageComponent adLightWebPageComponent = this.LIZ;
                AdFeedPlayerVM adFeedPlayerVM = adLightWebPageComponent.d;
                if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.o) != null) {
                    Aweme aweme2 = adLightWebPageComponent.a.getAweme();
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    c1673830tYA.postValue(aid);
                }
            }

            @Override // X.InterfaceC1556170qUO
            public final void onShow() {
                AwemeRawAd awemeRawAdLIZIZ4;
                QArchLiveData<Boolean> qArchLiveData;
                C1572540qun c1572540qun = this.LIZ.B;
                if (c1572540qun != null && (qArchLiveData = c1572540qun.a) != null) {
                    qArchLiveData.postValue(Boolean.TRUE);
                }
                Aweme aweme2 = aweme;
                if (aweme2 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                    AdLogService.LJI().onAdEventWithRefer("draw_ad", "open_url_h5", awemeRawAdLIZIZ4, "light_ad").LJIIIZ();
                }
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onJsBridgeEvent(C1552100qNp c1552100qNp) throws JSONException, NumberFormatException {
        final IESJsBridge iesJsBridge;
        InterfaceC537170KvI interfaceC537170KvI;
        C1555950qU2 c1555950qU2;
        final C1555950qU2 c1555950qU22;
        final C1555950qU2 c1555950qU23;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObject;
        String strOptString;
        C195J c195j;
        C1673830tYA<C1556320qUd> c1673830tYA;
        String strLIZIZ;
        FragmentActivity activity;
        String strLIZIZ2;
        DMTJsBridge dMTJsBridge;
        if (c1552100qNp == null) {
        }
        if ((ActivityStack.getValidTopActivity() instanceof InterfaceC1557270qWA) && TextUtils.equals(c1552100qNp.LIZ, "openLightLandingPage")) {
            return;
        }
        Object obj = c1552100qNp.LIZLLL;
        Object objOpt = null;
        String strOptString2 = null;
        if (!(obj instanceof DMTJsBridge) || (dMTJsBridge = (DMTJsBridge) obj) == null || (iesJsBridge = dMTJsBridge.getIesJsBridge()) == null) {
            Object obj2 = c1552100qNp.LIZLLL;
            if (obj2 instanceof IESJsBridge) {
                iesJsBridge = (IESJsBridge) obj2;
            } else {
                iesJsBridge = null;
            }
        }
        Object obj3 = c1552100qNp.LJ;
        if (obj3 instanceof InterfaceC537170KvI) {
            interfaceC537170KvI = (InterfaceC537170KvI) obj3;
        } else {
            interfaceC537170KvI = null;
        }
        String str = c1552100qNp.LIZ;
        String str2 = "";
        switch (str.hashCode()) {
            case 898583738:
                if (str.equals("openLightLandingPage")) {
                    JSONObject jSONObject2 = c1552100qNp.LIZIZ;
                    if (jSONObject2 != null) {
                        strOptString = jSONObject2.optString("lightWebUrl");
                    } else {
                        strOptString = null;
                    }
                    if (!TextUtils.isEmpty(strOptString)) {
                        Intrinsics.checkNotNull(strOptString);
                        Fragment fragment = this.a.getFragment();
                        if (fragment != null && (activity = fragment.getActivity()) != null) {
                            C1556130qUK c1556130qUK = new C1556130qUK();
                            c1556130qUK.LIZ(new ALambdaS156S1100000_31(strOptString, this, 12));
                            C1555950qU2 c1555950qU2LIZJ = C1552860qP3.LIZJ(activity, (C1556020qU9) c1556130qUK.LIZ);
                            if (c1555950qU2LIZJ != null && !c1555950qU2LIZJ.LIZJ()) {
                                JSONObject jSONObject3 = c1552100qNp.LIZIZ;
                                if (jSONObject3 == null || (strLIZIZ2 = jSONObject3.optString("clickFrom")) == null) {
                                    Map<Integer, String> map = PreRenderWebViewBusiness.LIZLLL;
                                    strLIZIZ2 = C1549140qJ3.LIZIZ(25);
                                }
                                c1555950qU2LIZJ.show(strLIZIZ2);
                                if (iesJsBridge != null) {
                                    iesJsBridge.invokeJsCallback(c1552100qNp.LIZJ, new JSONObject(MapsKt__MapsJVMKt.mapOf(new Pair("code", 1))));
                                }
                                if (interfaceC537170KvI != null) {
                                    interfaceC537170KvI.onSuccess(new JSONObject().put("code", 1));
                                }
                                c1552100qNp.LJ = null;
                                break;
                            }
                        }
                        if (interfaceC537170KvI != null) {
                            interfaceC537170KvI.onFailed(0, "page is showing", new JSONObject().put("code", 0));
                        }
                        if (iesJsBridge != null) {
                            iesJsBridge.invokeJsCallback(c1552100qNp.LIZJ, new JSONObject(MapsKt__MapsJVMKt.mapOf(new Pair("code", 0))));
                        }
                        c1552100qNp.LJ = null;
                        break;
                    } else {
                        RunnableC1556330qUe runnableC1556330qUe = this.D;
                        if (runnableC1556330qUe != null) {
                            runnableC1556330qUe.run();
                        }
                        C1555950qU2 c1555950qU24 = this.A;
                        if (c1555950qU24 != null && !c1555950qU24.LIZJ()) {
                            JSONObject jSONObject4 = c1552100qNp.LIZIZ;
                            if (jSONObject4 != null) {
                                strOptString2 = jSONObject4.optString("clickFrom");
                            }
                            C1555950qU2 c1555950qU25 = this.A;
                            if (c1555950qU25 != null) {
                                if (strOptString2 == null) {
                                    Map<Integer, String> map2 = PreRenderWebViewBusiness.LIZLLL;
                                    strLIZIZ = C1549140qJ3.LIZIZ(25);
                                } else {
                                    strLIZIZ = strOptString2;
                                }
                                c1555950qU25.show(strLIZIZ);
                            }
                            if (iesJsBridge != null) {
                                iesJsBridge.invokeJsCallback(c1552100qNp.LIZJ, new JSONObject(MapsKt__MapsJVMKt.mapOf(new Pair("code", 1))));
                            }
                            if (interfaceC537170KvI != null) {
                                interfaceC537170KvI.onSuccess(new JSONObject().put("code", 1));
                            }
                            JSONObject jSONObject5 = c1552100qNp.LIZIZ;
                            if ((jSONObject5 == null || !jSONObject5.optBoolean("should_hold_card", false)) && (c195j = this.C) != null && (c1673830tYA = c195j.c) != null) {
                                C1556310qUc c1556310qUc = new C1556310qUc();
                                if (strOptString2 != null) {
                                    str2 = strOptString2;
                                }
                                c1556310qUc.LIZ = str2;
                                c1556310qUc.LIZIZ = false;
                                c1673830tYA.setValue(c1556310qUc.LIZ());
                                break;
                            }
                        } else {
                            if (interfaceC537170KvI != null) {
                                interfaceC537170KvI.onFailed(0, "page is showing", new JSONObject().put("code", 0));
                            }
                            if (iesJsBridge != null) {
                                iesJsBridge.invokeJsCallback(c1552100qNp.LIZJ, new JSONObject(MapsKt__MapsJVMKt.mapOf(new Pair("code", 0))));
                            }
                            c1552100qNp.LJ = null;
                            break;
                        }
                    }
                }
                break;
            case 1518137890:
                if (str.equals("openAdUrl") && (jSONObject = c1552100qNp.LIZIZ) != null && jSONObject.optBoolean("close_current_page")) {
                    C1555950qU2 c1555950qU26 = this.A;
                    if (c1555950qU26 != null) {
                        c1555950qU26.setShouldSendCloseLog(false);
                    }
                    C1555950qU2 c1555950qU27 = this.A;
                    if (c1555950qU27 != null) {
                        c1555950qU27.LIZ();
                        break;
                    }
                }
                break;
            case 1531924954:
                if (str.equals("openPanel")) {
                    JSONObject jSONObject6 = c1552100qNp.LIZIZ;
                    if (jSONObject6 != null) {
                        objOpt = jSONObject6.opt("type");
                    }
                    if (Intrinsics.areEqual(objOpt, "menu")) {
                        Gson gson = GsonHolder.LIZIZ().getGson();
                        JSONObject jSONObject7 = c1552100qNp.LIZIZ;
                        if (jSONObject7 != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject7)) != null) {
                            str2 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        }
                        C2220521Bol c2220521Bol = (C2220521Bol) GsonProtectorUtils.fromJson(gson, str2, C2220521Bol.class);
                        if (c2220521Bol != null && (c1555950qU23 = this.A) != null) {
                            final String str3 = c1552100qNp.LIZJ;
                            OptionListPickerDialog optionListPickerDialog = new OptionListPickerDialog(c1555950qU23.getContext(), c2220521Bol);
                            optionListPickerDialog.setCallback(new C05GR() { // from class: X.0om5
                                @Override // X.C05GR
                                public final void onCanceled() throws JSONException {
                                    C1555950qU2 c1555950qU28 = c1555950qU23;
                                    IESJsBridge iESJsBridge = iesJsBridge;
                                    String str4 = str3;
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    c1555950qU28.getClass();
                                    C1555950qU2.LIZIZ(iESJsBridge, str4, false, linkedHashMap);
                                }

                                @Override // X.C05GR
                                public final void LIZ(List<Integer> selected) throws JSONException {
                                    Intrinsics.checkNotNullParameter(selected, "selected");
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("selected ");
                                    sb.append(selected);
                                    StringBuilderCache.release(sb);
                                    C1555950qU2 c1555950qU28 = c1555950qU23;
                                    IESJsBridge iESJsBridge = iesJsBridge;
                                    String str4 = str3;
                                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(new Pair("selected", selected));
                                    c1555950qU28.getClass();
                                    C1555950qU2.LIZIZ(iESJsBridge, str4, true, mapMutableMapOf);
                                }
                            });
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(optionListPickerDialog);
                            break;
                        }
                    } else if (Intrinsics.areEqual(objOpt, "datePicker") && (c1555950qU22 = this.A) != null) {
                        C929190aB8<C1556340qUf> c929190aB8 = new C929190aB8<C1556340qUf>() { // from class: X.0qUb
                            {
                                new C1556340qUf();
                            }
                        };
                        c929190aB8.LIZ(new ALambdaS915S0100000_31(c1552100qNp, 164));
                        C1556340qUf params = c929190aB8.LIZ;
                        final String str4 = c1552100qNp.LIZJ;
                        Intrinsics.checkNotNullParameter(params, "params");
                        DatePickerDialog datePickerDialog = new DatePickerDialog(c1555950qU22.getContext(), params);
                        datePickerDialog.setCallback(new InterfaceC675050QTc() { // from class: X.0om6
                            @Override // X.InterfaceC675050QTc
                            public final void onCanceled() throws JSONException {
                                C1555950qU2 c1555950qU28 = c1555950qU22;
                                IESJsBridge iESJsBridge = iesJsBridge;
                                String str5 = str4;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                c1555950qU28.getClass();
                                C1555950qU2.LIZIZ(iESJsBridge, str5, false, linkedHashMap);
                            }

                            @Override // X.InterfaceC675050QTc
                            public final void LIZ(String pickedDate) throws JSONException {
                                Intrinsics.checkNotNullParameter(pickedDate, "pickedDate");
                                C1555950qU2 c1555950qU28 = c1555950qU22;
                                IESJsBridge iESJsBridge = iesJsBridge;
                                String str5 = str4;
                                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(new Pair("selected", pickedDate));
                                c1555950qU28.getClass();
                                C1555950qU2.LIZIZ(iESJsBridge, str5, true, mapMutableMapOf);
                            }
                        });
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(datePickerDialog);
                        break;
                    }
                }
                break;
            case 2049435752:
                if (str.equals("closeLightLandingPage")) {
                    C1555950qU2 c1555950qU28 = this.A;
                    if (c1555950qU28 != null && c1555950qU28.LIZJ() && (c1555950qU2 = this.A) != null) {
                        c1555950qU2.LIZ();
                    }
                    if (interfaceC537170KvI != null) {
                        interfaceC537170KvI.onSuccess(new JSONObject().put("code", 1));
                    }
                    if (iesJsBridge != null) {
                        iesJsBridge.invokeJsCallback(c1552100qNp.LIZJ, new JSONObject(MapsKt__MapsJVMKt.mapOf(new Pair("code", 1))));
                    }
                    c1552100qNp.LJ = null;
                    break;
                }
                break;
        }
    }
}

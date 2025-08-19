package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC197420125v;
import X.AnonymousClass1208;
import X.AnonymousClass1258;
import X.AnonymousClass1263;
import X.AnonymousClass1283;
import X.C028H;
import X.C0PI6;
import X.C0UXV;
import X.C0X5B;
import X.C11S5;
import X.C122J;
import X.C124W;
import X.C126C;
import X.C129D;
import X.C129J;
import X.C12BW;
import X.C1478570oTE;
import X.C1791230wbW;
import X.C1920350zxm;
import X.C192183100k;
import X.C19548911To;
import X.C19599911fW;
import X.C19662011pX;
import X.C19686811tX;
import X.C197347123a;
import X.C197349123c;
import X.C197367123u;
import X.C197371123y;
import X.C197379124g;
import X.C197402125d;
import X.C197475127y;
import X.C19758012Bz;
import X.C1EWE;
import X.C318940CVl;
import X.C406810FqW;
import X.C774200UIl;
import X.C826900WPd;
import X.C914850Zo0;
import X.InterfaceC197421125w;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.android.gamecp.common.setting.LiveConfigSettingKeys;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.utils.Sp;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.desktop.SingleIconShortcutHolder;
import com.bytedance.gamecp.cloudgame_impl.float_view.CloudGameLynxDialog;
import com.bytedance.gamecp.cloudgame_impl.float_view.FloatViewAdsorbState;
import com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.provider.LiveEnvProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLynxProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.view.CloudGameNetworkView;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS148S1200000_19;
import kotlin.jvm.internal.ALambdaS165S1200000_39;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CloudGameFloatViewHelper extends AbstractC197420125v implements ILiveFloatViewStatusObserver, C12BW {
    public static final /* synthetic */ KProperty<Object>[] z;
    public final /* synthetic */ C0X5B c;
    public final String d;
    public Function1<? super Boolean, Unit> e;
    public C129J f;
    public C197475127y g;
    public Function0<Unit> h;
    public boolean i;
    public final AnonymousClass1283 j;
    public final AnonymousClass1283 k;
    public final Function1<FloatViewAdsorbState, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public Function2<? super Boolean, ? super Boolean, Unit> f7536m;
    public final Lazy n;
    public final Function0<String> o;
    public C126C p;
    public ICloudGameFloatLayout q;
    public final Lazy r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final BehaviorSubject<Boolean> f7537t;
    public Boolean u;
    public CloudGameLynxDialog v;
    public final Map<C0PI6, Function0<Unit>> w;
    public final Lazy x;
    public String y;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.c.autoDispose(disposable);
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
    public final void onShow() {
    }

    @Override // X.AbstractC197420125v
    public final void LJ() {
        LJIJI();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
    public final void onClick() {
        Function0<Unit> function0 = this.h;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
    public final void onReturnClick() {
        Function0<Unit> function0 = this.h;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void LJIIL() {
        CloudGameLynxDialog cloudGameLynxDialog = this.v;
        if (cloudGameLynxDialog != null) {
            cloudGameLynxDialog.dismissAllowingStateLoss();
        }
        this.v = null;
    }

    public final ILiveFloatViewService LJIILLIIL() {
        return (ILiveFloatViewService) this.n.getValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CloudGameFloatViewHelper.class, "liveVideoOpen", "getLiveVideoOpen()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(CloudGameFloatViewHelper.class, "liveAudioOpen", "getLiveAudioOpen()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        z = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        try {
            LJIIL();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo7", "ocle", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ILiveFloatViewService iLiveFloatViewServiceLJIILLIIL = LJIILLIIL();
        if (iLiveFloatViewServiceLJIILLIIL != null) {
            iLiveFloatViewServiceLJIILLIIL.removeFloatViewStatusObserver(this);
        }
        ((ConcurrentLinkedQueue) this.g.LIZ).clear();
        this.s = false;
        this.f7537t.onComplete();
        this.c.LIZ();
    }

    public final String LJIILL() {
        Object objCreateFailure;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        IXPlayApiForLive.IResolutionInfo currentResolutionInfo;
        Object obj = null;
        try {
            InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
            if (interfaceC197421125w != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null && (currentResolutionInfo = iXPlayApiForLiveLJFF.getCurrentResolutionInfo()) != null) {
                objCreateFailure = currentResolutionInfo.getName();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo7", "gdef3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        String str = (String) obj;
        if (str == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Object] */
    public final boolean LJIIZILJ() {
        AnonymousClass1283 anonymousClass1283 = this.k;
        KProperty<Object> property = z[1];
        anonymousClass1283.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        if (anonymousClass1283.LIZIZ == 0) {
            anonymousClass1283.LIZIZ = anonymousClass1283.LIZ.invoke();
        }
        return ((Boolean) anonymousClass1283.LIZIZ).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Object] */
    public final boolean LJIJ() {
        AnonymousClass1283 anonymousClass1283 = this.j;
        KProperty<Object> property = z[0];
        anonymousClass1283.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        if (anonymousClass1283.LIZIZ == 0) {
            anonymousClass1283.LIZIZ = anonymousClass1283.LIZ.invoke();
        }
        return ((Boolean) anonymousClass1283.LIZIZ).booleanValue();
    }

    public final void LJIJI() {
        if (C406810FqW.LIZ.getValue().booleanValue() && this.u == null) {
            BulletEnv.Companion companion = BulletEnv.Companion;
            this.u = Boolean.valueOf(companion.getInstance().LIZIZ);
            companion.getInstance().LIZIZ = false;
        }
    }

    public final void LJIL() {
        Boolean bool;
        if (C406810FqW.LIZ.getValue().booleanValue() && (bool = this.u) != null) {
            BulletEnv.Companion.getInstance().LIZIZ = bool.booleanValue();
            this.u = null;
        }
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        ((ConcurrentLinkedQueue) this.g.LIZ).clear();
        this.g = new C197475127y();
        this.s = false;
        this.f7537t.onNext(Boolean.FALSE);
        if (C19686811tX.LIZ.getValue().LIZ()) {
            try {
                LJIIL();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo7", "ores12", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void LJIJJLI() {
        String curResolution;
        String str;
        ILiveFloatViewService iLiveFloatViewServiceLJIILLIIL;
        if (!C914850Zo0.LIZ.getValue().booleanValue()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetResolutionIfNeed curRes ");
        ILiveFloatViewService iLiveFloatViewServiceLJIILLIIL2 = LJIILLIIL();
        if (iLiveFloatViewServiceLJIILLIIL2 != null) {
            curResolution = iLiveFloatViewServiceLJIILLIIL2.getCurResolution();
        } else {
            curResolution = null;
        }
        sb.append(curResolution);
        sb.append(" lastRes:");
        sb.append(this.y);
        sb.append(' ');
        C197347123a.LIZJ(StringBuilderCache.release(sb));
        if (this.y != null && (!StringsKt__StringsKt.isBlank(r0)) && (str = this.y) != null && (iLiveFloatViewServiceLJIILLIIL = LJIILLIIL()) != null) {
            iLiveFloatViewServiceLJIILLIIL.setResolution(str);
        }
    }

    public final void LJJ() {
        StringBuilder sb = new StringBuilder("");
        Iterator it = ((ArrayList) this.x.getValue()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = (String) next;
            if (sb.length() > 0) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str2 = this.d;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("savePauseTipsSP: ");
        sb2.append(string);
        C1EWE.LIZIZ(4, str2, StringBuilderCache.release(sb2));
        C1791230wbW.LJII(Sp.LIZIZ(), "key_show_pause_tips_games", string);
    }

    public final void LJIIJ() {
        Context context;
        Context context2;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (context = interfaceC197421125w.context()) != null) {
            AnonymousClass1258 anonymousClass1258 = this.a;
            Boolean boolLIZIZ = C197367123u.LIZIZ(context, anonymousClass1258.LJJII, anonymousClass1258.LJJIIJ);
            String str = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addSingleIconShortcut, checkIconExistence = ");
            sb.append(boolLIZIZ);
            C1EWE.LIZIZ(4, str, StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(boolLIZIZ, Boolean.FALSE)) {
                SingleIconShortcutHolder singleIconShortcutHolder = this.a.LJIIJ.e;
                if (singleIconShortcutHolder != null) {
                    Bitmap bitmap = singleIconShortcutHolder.LIZJ;
                    if (bitmap != null && !bitmap.isRecycled()) {
                        if (bitmap != null) {
                            InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
                            if (interfaceC197421125w2 != null && (context2 = interfaceC197421125w2.context()) != null) {
                                C197367123u.LIZ(context2, bitmap, this.a, new ALambdaS870S0100000_39(this, 212), new ALambdaS870S0100000_39(this, 213));
                                return;
                            }
                            return;
                        }
                    } else {
                        singleIconShortcutHolder.LIZJ = null;
                        singleIconShortcutHolder.LJ.postValue(null);
                        singleIconShortcutHolder.LIZ();
                    }
                }
                CloudGameToastController.LJIILIIL(this.a.LJIJJLI, R.string.__res_0x7f113487);
                return;
            }
            CloudGameToastController.LJIILIIL(this.a.LJIJJLI, R.string.__res_0x7f113489);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
    public final void onClose(boolean z2) {
        C124W c124wLIZJ;
        C124W c124wLIZJ2;
        if (z2) {
            Function2<? super Boolean, ? super Boolean, Unit> function2 = this.f7536m;
            if (function2 != null) {
                Boolean bool = Boolean.FALSE;
                function2.invoke(bool, bool);
            }
            LJJIIJ(false, false);
            C1791230wbW.LJIIIIZZ(Sp.LIZIZ(), "key_cloud_game_live_window_open", false);
            C1791230wbW.LJIIIIZZ(Sp.LIZIZ(), "key_cloud_game_live_voice_open", false);
            InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
            if (interfaceC197421125w != null && (c124wLIZJ2 = C197349123c.LIZJ(interfaceC197421125w)) != null) {
                c124wLIZJ2.LJLIIL("floating_window_close", LJIILL());
            }
            InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
            if (interfaceC197421125w2 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w2)) != null) {
                c124wLIZJ.LJLJJI(LJIJ(), LJIIZILJ());
            }
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver
    public final void onMuteButtonClick(boolean z2) {
        C124W c124wLIZJ;
        C124W c124wLIZJ2;
        String str;
        Function2<? super Boolean, ? super Boolean, Unit> function2 = this.f7536m;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(LJIJ()), Boolean.valueOf(!z2));
        }
        C1791230wbW.LJIIIIZZ(Sp.LIZIZ(), "key_cloud_game_live_voice_open", !z2);
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ2 = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            if (!z2) {
                str = "floating_window_sound_on";
            } else {
                str = "floating_window_sound_off";
            }
            c124wLIZJ2.LJLIIL(str, LJIILL());
        }
        InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
        if (interfaceC197421125w2 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w2)) != null) {
            c124wLIZJ.LJLJJI(LJIJ(), LJIIZILJ());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudGameFloatViewHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = new C0X5B();
        this.d = "CloudGameFloatViewHelper";
        this.g = new C197475127y();
        this.j = new AnonymousClass1283(new ALambdaS870S0100000_39(middleWire, 219));
        this.k = new AnonymousClass1283(new ALambdaS870S0100000_39(middleWire, 218));
        this.l = new ALambdaS903S0100000_19(this, 55);
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(236));
        this.o = new ALambdaS870S0100000_39(middleWire, 216);
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(235));
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.f7537t = behaviorSubjectCreateDefault;
        ILiveFloatViewService iLiveFloatViewServiceLJIILLIIL = LJIILLIIL();
        if (iLiveFloatViewServiceLJIILLIIL != null) {
            iLiveFloatViewServiceLJIILLIIL.addFloatViewStatusObserver(this);
        }
        Disposable disposableSubscribe = C1478570oTE.LIZ().LIZJ(C19599911fW.class).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS923S0100000_39(this, 397), 25));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
        Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("xplayPanelLoaded").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableLIZJ = AnonymousClass1208.LIZJ(observableObserveOn, new ALambdaS923S0100000_39(this, 395));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ);
        Observable<GamecpSubscriberJsEvent> observableObserveOn2 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("xplayDownloadComplianceControlEvent").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
        Disposable disposableLIZJ2 = AnonymousClass1208.LIZJ(observableObserveOn2, new ALambdaS923S0100000_39(this, 396));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ2, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLIZJ2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.w = linkedHashMap;
        linkedHashMap.put(new C0PI6(true, true), new ALambdaS870S0100000_39(this, 208));
        linkedHashMap.put(new C0PI6(false, false), new ALambdaS870S0100000_39(this, 209));
        linkedHashMap.put(new C0PI6(true, false), new ALambdaS870S0100000_39(this, 210));
        linkedHashMap.put(new C0PI6(false, true), new ALambdaS870S0100000_39(this, 211));
        Observable observableLIZJ = C1478570oTE.LIZ().LIZJ(C11S5.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZJ, "register(...)");
        Disposable disposableSubscribe2 = AnonymousClass1208.LIZIZ(observableLIZJ).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS923S0100000_39(this, 394), 25));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        autoDispose(disposableSubscribe2);
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(218));
    }

    public final void LJJII(String str) {
        Context context;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        String strLIZ;
        ViewGroup.LayoutParams floatViewLayoutParam;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iIntValue;
        int i;
        boolean loadSuccess;
        C124W c124wLIZJ;
        DialogFragment dialogFragment;
        Integer floatViewHeight;
        String str2 = ProfileManager.VERSION;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        FloatViewAdsorbState floatViewAdsorbState = null;
        if (interfaceC197421125w != null) {
            context = interfaceC197421125w.context();
        } else {
            context = null;
        }
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
            return;
        }
        String strLJIILJJIL = LJIILJJIL(str);
        if (strLJIILJJIL == null || (strLIZ = C028H.LIZ(strLJIILJJIL, true)) == null) {
            strLIZ = "";
        }
        ICloudGameFloatLayout iCloudGameFloatLayout = this.q;
        if (iCloudGameFloatLayout != null) {
            floatViewLayoutParam = iCloudGameFloatLayout.getFloatViewLayoutParam();
        } else {
            floatViewLayoutParam = null;
        }
        if (floatViewLayoutParam instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) floatViewLayoutParam;
        } else {
            marginLayoutParams = null;
        }
        ICloudGameFloatLayout iCloudGameFloatLayout2 = this.q;
        if (iCloudGameFloatLayout2 != null && (floatViewHeight = iCloudGameFloatLayout2.getFloatViewHeight()) != null) {
            iIntValue = floatViewHeight.intValue();
        } else {
            iIntValue = 0;
        }
        if (marginLayoutParams != null) {
            i = marginLayoutParams.topMargin + (iIntValue / 2);
        } else {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            fragmentActivity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            i = displayMetrics.heightPixels / 2;
        }
        CloudGameLynxDialog cloudGameLynxDialog = new CloudGameLynxDialog();
        cloudGameLynxDialog.setLynxSchema(strLJIILJJIL);
        cloudGameLynxDialog.setUseCache(C19686811tX.LIZ.getValue().LIZ());
        cloudGameLynxDialog.setCloudGameHybridHelper(this.a.LJIILJJIL);
        cloudGameLynxDialog.setPanelConfig((C318940CVl) this.r.getValue());
        ICloudGameFloatLayout iCloudGameFloatLayout3 = this.q;
        if (iCloudGameFloatLayout3 != null) {
            floatViewAdsorbState = iCloudGameFloatLayout3.getFloatViewAdsorbState();
        }
        cloudGameLynxDialog.setFloatViewAdsorbState(floatViewAdsorbState);
        cloudGameLynxDialog.setPanelShowAnchor(Integer.valueOf(i));
        cloudGameLynxDialog.setOnDismissListener(new ALambdaS870S0100000_39(this, 224));
        this.v = cloudGameLynxDialog;
        try {
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(strLIZ);
            if ((fragmentFindFragmentByTag instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
                dialogFragment.dismissAllowingStateLoss();
            }
            cloudGameLynxDialog.show(supportFragmentManager, strLIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.ut.dia19", "ssin2btag", "java/lang/Exception", ProfileManager.VERSION);
            C197347123a.LIZJ("DialogFragment.show() error, " + e);
        }
        ICloudGameFloatLayout iCloudGameFloatLayout4 = this.q;
        if (iCloudGameFloatLayout4 != null) {
            iCloudGameFloatLayout4.LJI(true);
        }
        IBrowserService browserService = HostProxy.getHostService().getBrowserService();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("visible", true);
        browserService.sendEventToAllJsBridges("xplayPanelVisiblity", jSONObject);
        if (!this.s) {
            this.s = true;
            HybridCard hybridCardLJIIL = this.a.LJIILJJIL.LJIIL(strLJIILJJIL);
            if (hybridCardLJIIL != null) {
                loadSuccess = hybridCardLJIIL.getLoadSuccess();
            } else {
                loadSuccess = false;
            }
            InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
            if (interfaceC197421125w2 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w2)) != null) {
                C197379124g c197379124g = c124wLIZJ.g;
                c197379124g.getClass();
                Pair[] pairArr = new Pair[1];
                if (!loadSuccess) {
                    str2 = "0";
                }
                pairArr[0] = TuplesKt.to("hit_preload", str2);
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                if (strLJIILJJIL != null) {
                    mapMutableMapOf.put("panel_lynx_url", C028H.LIZ(strLJIILJJIL, false));
                }
                c197379124g.LIZ.LJL("ttlive_cg_lynx_panel_first_show", mapMutableMapOf);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJIILJJIL(String str) {
        CloudGameStartParam cloudGameStartParamLJIJJ;
        boolean z2;
        LiveStatusType liveStatusType;
        CloudGameInternalDataProvider cloudGameInternalDataProvider;
        Object obj;
        String str2;
        String str3;
        String str4;
        String strLJIIIZ;
        String strLJII;
        String string;
        String strLJIILL;
        String strLJJ;
        String strLIZIZ;
        String strLIZJ;
        String string2;
        String string3;
        String string4;
        String string5;
        String strLJIILIIL;
        Object obj2;
        C197402125d c197402125d;
        GameOrientation gameOrientation;
        String str5;
        CloudGameNetworkView cloudGameNetworkViewLJIJI;
        Object obj3;
        String str6;
        Integer numLJIIJJI;
        Integer numLJIIL;
        Integer numLJIJ;
        Integer numLIZLLL;
        Integer numLJIL;
        String strLIZJ2 = C19686811tX.LIZ.getValue().LIZJ();
        HashMap map = new HashMap();
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null) {
            cloudGameStartParamLJIJJ = interfaceC197421125w.LJIJJ();
        } else {
            cloudGameStartParamLJIJJ = null;
        }
        LiveEnvProvider liveEnvProvider = (LiveEnvProvider) AnonymousClass1263.LIZ(this.a, LiveEnvProvider.class);
        int i = 1;
        if (liveEnvProvider != null && liveEnvProvider.LIZJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            Pair pair = new Pair(Boolean.valueOf(LJIJ()), Boolean.valueOf(LJIIZILJ()));
            Boolean bool = Boolean.FALSE;
            if (Intrinsics.areEqual(pair, new Pair(bool, bool))) {
                liveStatusType = LiveStatusType.VIDEO_CLOSE_AUDIO_CLOSE;
            } else {
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(pair, new Pair(bool, bool2))) {
                    liveStatusType = LiveStatusType.VIDEO_CLOSE_AUDIO_OPEN;
                } else if (Intrinsics.areEqual(pair, new Pair(bool2, bool))) {
                    liveStatusType = LiveStatusType.VIDEO_OPEN_AUDIO_CLOSE;
                } else if (Intrinsics.areEqual(pair, new Pair(bool2, bool2))) {
                    liveStatusType = LiveStatusType.VIDEO_OPEN_AUDIO_OPEN;
                } else {
                    liveStatusType = LiveStatusType.NO_LIVE_ROOM;
                }
            }
        } else {
            liveStatusType = LiveStatusType.NO_LIVE_ROOM;
        }
        int type = liveStatusType.getType();
        InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
        if (interfaceC197421125w2 != null) {
            cloudGameInternalDataProvider = (CloudGameInternalDataProvider) interfaceC197421125w2.LJIJ(CloudGameInternalDataProvider.class);
        } else {
            cloudGameInternalDataProvider = null;
        }
        map.put("cloud_game_id", this.a.LJJII);
        map.put(Scene.SCENE_SERVICE, String.valueOf(this.a.LJJIJ));
        map.put("live_status", String.valueOf(type));
        String str7 = "0";
        if (!this.a.LJJIJIL) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_play_the_same_game", obj);
        int i2 = this.a.LJJIJ;
        if (i2 != 3) {
            if (i2 != 4 && i2 == 5) {
                i = 0;
            } else {
                i = 2;
            }
        }
        map.put("promote_scene", String.valueOf(i));
        String str8 = "";
        if (cloudGameStartParamLJIJJ == null || (str2 = cloudGameStartParamLJIJJ.LJIILIIL) == null) {
            str2 = "";
        }
        map.put("room_id", str2);
        if (cloudGameStartParamLJIJJ == null || (str3 = cloudGameStartParamLJIJJ.LJIILL) == null) {
            str3 = "";
        }
        map.put("video_id", str3);
        if (cloudGameStartParamLJIJJ == null || (str4 = cloudGameStartParamLJIJJ.LJIILJJIL) == null) {
            str4 = "";
        }
        map.put("author_id", str4);
        map.put("enable_reserve", ProfileManager.VERSION);
        map.put("use_retain_dialog", ProfileManager.VERSION);
        map.put("game_name", this.a.LJJIIJ);
        map.put("game_icon", this.a.LJJIIJZLJL);
        if (cloudGameInternalDataProvider == null || (strLJIIIZ = cloudGameInternalDataProvider.LJIIIZ()) == null) {
            strLJIIIZ = "";
        }
        map.put("traffic_source", strLJIIIZ);
        map.put("enter_method", this.a.LJJJ);
        if (cloudGameInternalDataProvider == null || (strLJII = cloudGameInternalDataProvider.LJII()) == null) {
            strLJII = "";
        }
        map.put("creative_id", strLJII);
        if (cloudGameInternalDataProvider == null || (numLJIL = cloudGameInternalDataProvider.LJIL()) == null || (string = numLJIL.toString()) == null) {
            string = "0";
        }
        map.put("is_ads", string);
        if (cloudGameInternalDataProvider == null || (strLJIILL = cloudGameInternalDataProvider.LJIILL()) == null) {
            strLJIILL = "";
        }
        map.put("request_id", strLJIILL);
        if (cloudGameInternalDataProvider == null || (strLJJ = cloudGameInternalDataProvider.LJJ()) == null) {
            strLJJ = "";
        }
        map.put("is_other_channel", strLJJ);
        if (cloudGameInternalDataProvider == null || (strLIZIZ = cloudGameInternalDataProvider.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        map.put("ad_id", strLIZIZ);
        if (cloudGameInternalDataProvider == null || (strLIZJ = cloudGameInternalDataProvider.LIZJ()) == null) {
            strLIZJ = "";
        }
        map.put("ad_log_extra", strLIZJ);
        if (cloudGameInternalDataProvider == null || (numLIZLLL = cloudGameInternalDataProvider.LIZLLL()) == null || (string2 = numLIZLLL.toString()) == null) {
            string2 = "0";
        }
        map.put("ad_source_type", string2);
        if (cloudGameInternalDataProvider == null || (numLJIJ = cloudGameInternalDataProvider.LJIJ()) == null || (string3 = numLJIJ.toString()) == null) {
            string3 = "0";
        }
        map.put("stock_type", string3);
        if (cloudGameInternalDataProvider == null || (numLJIIL = cloudGameInternalDataProvider.LJIIL()) == null || (string4 = numLJIIL.toString()) == null) {
            string4 = "0";
        }
        map.put("original_system_origin", string4);
        if (cloudGameInternalDataProvider == null || (numLJIIJJI = cloudGameInternalDataProvider.LJIIJJI()) == null || (string5 = numLJIIJJI.toString()) == null) {
            string5 = "0";
        }
        map.put("if_dou", string5);
        if (cloudGameInternalDataProvider == null || (strLJIILIIL = cloudGameInternalDataProvider.LJIILIIL()) == null) {
            strLJIILIIL = "";
        }
        map.put("promote_instance_id", strLJIILIIL);
        if (cloudGameStartParamLJIJJ != null && (str6 = cloudGameStartParamLJIJJ.LJIJJ) != null) {
            str8 = str6;
        }
        map.put("start_type", str8);
        if (str != null) {
            if (!UtilsKt.LIZIZ(str)) {
                str = null;
            }
            if (str != null) {
                map.put("default_tab", str);
            }
        }
        if (!LiveConfigSettingKeys.LIVE_GMCP_FEED_DIRECT_PLAY_CLOUD_GAME_CONFIG.getValue().LIZ()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("enable_direct_play", obj2);
        InterfaceC197421125w interfaceC197421125w3 = this.a.LIZ;
        if (interfaceC197421125w3 != null && (cloudGameNetworkViewLJIJI = interfaceC197421125w3.LJIJI()) != null) {
            if (!cloudGameNetworkViewLJIJI.getShowNetWorkState()) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            map.put("enable_network", obj3);
        }
        if (C192183100k.LIZ.getValue().booleanValue()) {
            str7 = ProfileManager.VERSION;
        }
        map.put("enable_lynx_play_layer", str7);
        if (C19662011pX.LIZ()) {
            map.put("container_orientation", String.valueOf(GameOrientation.LANDSCAPE.getType()));
        } else {
            InterfaceC197421125w interfaceC197421125w4 = this.a.LIZ;
            if (interfaceC197421125w4 != null && (c197402125d = (C197402125d) interfaceC197421125w4.LJIJ(C197402125d.class)) != null && (gameOrientation = c197402125d.b) != null) {
                map.put("container_orientation", String.valueOf(gameOrientation.getType()));
            }
        }
        try {
            String strLIZLLL = C19548911To.LIZLLL(strLIZJ2, map);
            Result.m1866constructorimpl(strLIZLLL);
            str5 = strLIZLLL;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo7", "geclo2gacon10sc", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            str5 = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(str5)) {
            strLIZJ2 = str5;
        }
        return strLIZJ2;
    }

    public static void LJJIFFI(Integer num, Integer num2) {
        IBrowserService browserService = HostProxy.getHostService().getBrowserService();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("quality", num);
            Result.m1866constructorimpl(jSONObject.put("rtt", num2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo7", "sendNetStateUpdateEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        browserService.sendEventToAllJsBridges("xplayNetWorkStateUpdate", jSONObject);
    }

    public final void LJIILIIL(Function0<Unit> onSuccess, Function0<Unit> onFailed) {
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        ALambdaS262S0300000_39 aLambdaS262S0300000_39 = new ALambdaS262S0300000_39((Function0) onFailed, (Function0<Unit>) this, (CloudGameFloatViewHelper) onSuccess, (Function0<Unit>) 17);
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null) {
            iXPlayApiForLiveLJFF.isCollected(new C0UXV(this, aLambdaS262S0300000_39));
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, io.reactivex.disposables.Disposable] */
    public final void LJJI(String str, JSONObject jSONObject) {
        ALambdaS165S1200000_39 aLambdaS165S1200000_39 = new ALambdaS165S1200000_39(this, str, jSONObject, 18);
        ALambdaS148S1200000_19 aLambdaS148S1200000_19 = new ALambdaS148S1200000_19(this, str, jSONObject, 0);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.f7537t.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS242S0300000_19(this, (CloudGameFloatViewHelper) aLambdaS165S1200000_39, (Function0<Unit>) objectRef, (Ref.ObjectRef<Disposable>) 3), 25), new AConsumerS106S0100000_19((Function1) new ALambdaS242S0300000_19(this, (CloudGameFloatViewHelper) aLambdaS148S1200000_19, (Function0<Unit>) objectRef, (Ref.ObjectRef<Disposable>) 4), 25));
    }

    public final void LJJIIJ(boolean z2, boolean z3) {
        LiveEnvProvider liveEnvProvider;
        if (C197371123y.LIZ(this.a.LJJIJ) || ((liveEnvProvider = (LiveEnvProvider) AnonymousClass1263.LIZ(this.a, LiveEnvProvider.class)) != null && liveEnvProvider.LIZJ())) {
            Function2<? super Boolean, ? super Boolean, Unit> function2 = this.f7536m;
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(z2), Boolean.valueOf(z3));
            }
            Function0 function0 = (Function0) ((LinkedHashMap) this.w).get(new C0PI6(z2, z3));
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void LJIJJ(Integer num, boolean z2) throws JSONException {
        IXPlayApiForLive.IResolutionInfo currentResolutionInfo;
        Integer numValueOf;
        int iIntValue;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        List<IXPlayApiForLive.IResolutionInfo> supportResolutionInfos;
        String name;
        String name2;
        IXPlayApiForLive iXPlayApiForLiveLJFF2;
        if (this.i) {
            if (num != null && num.intValue() == 0) {
                if (z2) {
                    CloudGameToastController cloudGameToastController = this.a.LJIJJLI;
                    String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f113504);
                    Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
                    cloudGameToastController.LJIIL(PageSessionHandleDelay.DEFAULT, strLJIIJ);
                }
                Function1<? super Boolean, Unit> function1 = this.e;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
            } else {
                if (z2) {
                    CloudGameToastController cloudGameToastController2 = this.a.LJIJJLI;
                    String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f113503);
                    Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "getString(...)");
                    cloudGameToastController2.LJIIL(PageSessionHandleDelay.DEFAULT, strLJIIJ2);
                }
                Function1<? super Boolean, Unit> function12 = this.e;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
            }
        } else if (num != null && num.intValue() == 0) {
            InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
            String name3 = null;
            if (interfaceC197421125w != null && (iXPlayApiForLiveLJFF2 = interfaceC197421125w.LJFF()) != null) {
                currentResolutionInfo = iXPlayApiForLiveLJFF2.getCurrentResolutionInfo();
            } else {
                currentResolutionInfo = null;
            }
            InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
            if (interfaceC197421125w2 != null && (iXPlayApiForLiveLJFF = interfaceC197421125w2.LJFF()) != null && (supportResolutionInfos = iXPlayApiForLiveLJFF.getSupportResolutionInfos()) != null) {
                Iterator<IXPlayApiForLive.IResolutionInfo> it = supportResolutionInfos.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        IXPlayApiForLive.IResolutionInfo next = it.next();
                        if (next != null) {
                            name = next.getName();
                        } else {
                            name = null;
                        }
                        if (currentResolutionInfo != null) {
                            name2 = currentResolutionInfo.getName();
                        } else {
                            name2 = null;
                        }
                        if (TextUtils.equals(name, name2)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                numValueOf = Integer.valueOf(i);
            } else {
                numValueOf = null;
            }
            IBrowserService browserService = HostProxy.getHostService().getBrowserService();
            JSONObject jSONObject = new JSONObject();
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
            jSONObject.put("index", iIntValue);
            if (currentResolutionInfo != null) {
                name3 = currentResolutionInfo.getName();
            }
            jSONObject.put("name", String.valueOf(name3));
            browserService.sendEventToAllJsBridges("xplaySwitchToResolution", jSONObject);
        }
        this.i = false;
    }

    public final void LJJIII(boolean z2, boolean z3) {
        Context context;
        Activity activity;
        ILiveFloatViewService iLiveFloatViewServiceLJIILLIIL;
        Context context2;
        Activity activity2;
        RelativeLayout.LayoutParams layoutParams;
        FloatViewAdsorbState floatViewAdsorbState;
        int i;
        LiveEnvProvider liveEnvProvider;
        boolean z4 = false;
        if (C197371123y.LIZ(this.a.LJJIJ) || ((liveEnvProvider = (LiveEnvProvider) AnonymousClass1263.LIZ(this.a, LiveEnvProvider.class)) != null && liveEnvProvider.LIZJ())) {
            if (z2) {
                InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
                if (interfaceC197421125w != null) {
                    context = interfaceC197421125w.context();
                } else {
                    context = null;
                }
                if ((context instanceof Activity) && (activity = (Activity) context) != null && !activity.isFinishing() && (iLiveFloatViewServiceLJIILLIIL = LJIILLIIL()) != null) {
                    long j = this.a.LJJIIZI;
                    Boolean value = new SettingKey<Boolean>() { // from class: X.0Fqi
                        {
                            Boolean bool = Boolean.FALSE;
                        }
                    }.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    boolean zBooleanValue = value.booleanValue();
                    boolean z5 = !C914850Zo0.LIZ.getValue().booleanValue();
                    InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
                    if (interfaceC197421125w2 != null) {
                        context2 = interfaceC197421125w2.context();
                    } else {
                        context2 = null;
                    }
                    if (context2 instanceof Activity) {
                        activity2 = (Activity) context2;
                    } else {
                        activity2 = null;
                    }
                    boolean z6 = !C122J.LIZ(activity2);
                    ICloudGameFloatLayout iCloudGameFloatLayout = this.q;
                    if (iCloudGameFloatLayout == null || (floatViewAdsorbState = iCloudGameFloatLayout.getFloatViewAdsorbState()) == null || (i = C774200UIl.LIZ[floatViewAdsorbState.ordinal()]) == 1 || i != 2) {
                        z4 = true;
                    }
                    if (!C19662011pX.LIZ() && z6) {
                        layoutParams = new RelativeLayout.LayoutParams(1, 1);
                        layoutParams.addRule(10);
                        layoutParams.addRule(11);
                        layoutParams.topMargin = UtilityKotlinExtentionsKt.LIZJ(80);
                    } else if (z4) {
                        layoutParams = new RelativeLayout.LayoutParams(1, 1);
                        layoutParams.addRule(12);
                        layoutParams.addRule(11);
                        layoutParams.bottomMargin = UtilityKotlinExtentionsKt.LIZJ(86);
                    } else {
                        layoutParams = new RelativeLayout.LayoutParams(1, 1);
                        layoutParams.addRule(12);
                        layoutParams.addRule(9);
                        layoutParams.bottomMargin = UtilityKotlinExtentionsKt.LIZJ(86);
                    }
                    iLiveFloatViewServiceLJIILLIIL.LIZJ(activity, j, zBooleanValue, z5, z3, layoutParams);
                    return;
                }
                return;
            }
            ILiveFloatViewService iLiveFloatViewServiceLJIILLIIL2 = LJIILLIIL();
            if (iLiveFloatViewServiceLJIILLIIL2 == null) {
                return;
            }
            iLiveFloatViewServiceLJIILLIIL2.stopFloatView();
        }
    }

    @Override // X.AbstractC197420125v
    public final void LJII(Integer num, String str, boolean z2) throws JSONException {
        String businessExtra;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        IXPlayApiForLive.CloudGameState cloudGameState;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w == null || (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) == null || (cloudGameState = iXPlayApiForLiveLJFF.getCloudGameState()) == null || (businessExtra = cloudGameState.getBusinessExtra()) == null) {
            businessExtra = "";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("initResult", z2);
        jSONObject.put("businessExtra", businessExtra);
        LJJI("xplayInitFinished", jSONObject);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, io.reactivex.disposables.Disposable] */
    public final void LJIIJJI(CGRuntimeProvider cGRuntimeProvider, FrameLayout rootView, GameOrientation gameOrientation) {
        BehaviorSubject<C1920350zxm> behaviorSubject;
        Disposable disposableSubscribe;
        C19758012Bz c19758012BzLJJJJLI;
        CGLynxProvider cGLynxProvider;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(gameOrientation, "gameOrientation");
        if (cGRuntimeProvider == null) {
            return;
        }
        LJIJI();
        ALambdaS564S0200000_39 aLambdaS564S0200000_39 = new ALambdaS564S0200000_39(this, cGRuntimeProvider, 56);
        if (C129D.LIZ.getValue().LJ()) {
            InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
            if (interfaceC197421125w != null && (c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI()) != null && (cGLynxProvider = (CGLynxProvider) c19758012BzLJJJJLI.LIZ(Reflection.getOrCreateKotlinClass(CGLynxProvider.class))) != null) {
                cGLynxProvider.LJJJLIIL(aLambdaS564S0200000_39);
            }
        } else {
            CloudGameHybridHelper cloudGameHybridHelper = this.a.LJIILJJIL;
            cloudGameHybridHelper.getClass();
            if (Intrinsics.areEqual(cloudGameHybridHelper.e.getValue(), Boolean.TRUE)) {
                C197347123a.LIZLLL("CloudGameHybridHelper", "jsb is already registered");
                aLambdaS564S0200000_39.invoke();
            } else {
                C197347123a.LIZLLL("CloudGameHybridHelper", "jsb is not registered, wait for registration");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = AnonymousClass1208.LIZJ(cloudGameHybridHelper.e, new ALambdaS492S0200000_19(aLambdaS564S0200000_39, (Function0<Unit>) objectRef, (Ref.ObjectRef<Disposable>) 8));
            }
        }
        DownloadProvider downloadProviderLIZ = this.a.LIZ();
        if (downloadProviderLIZ != null && (behaviorSubject = downloadProviderLIZ.l) != null && (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS922S0100000_38(this, 10), 25), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 56), 25))) != null) {
            autoDispose(disposableSubscribe);
        }
        this.h = new ALambdaS870S0100000_39(this, 217);
        this.f7536m = new ALambdaS976S0100000_39(this, 40);
    }
}

package kotlin.jvm.internal;

import X.C1329580kav;
import X.C1752906my;
import X.C18485075s;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C415120G9j;
import X.C415130G9k;
import X.C910250Zga;
import X.C911390ZiQ;
import X.C926000a5z;
import X.C932530aGW;
import X.C933030aHK;
import X.C933040aHL;
import X.C933100aHR;
import X.C933440aHz;
import X.C950360ajH;
import X.C955810as4;
import X.InterfaceC920470Zx4;
import X.InterfaceC920480Zx5;
import Y.ATListenerS628S0100000_22;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.impl.recognition.vision.reporter.ImageFeatureReporter;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.v2.StrategyTracker;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.dux.gestureguide.GestureType;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.DescWidget;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.widget.entertip.LivePreviewAutoEnterTrigger;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveChannelFrequencyControlSetting;
import com.ss.android.ugc.aweme.xtab.newtab.util.GuideType;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS147S1100000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1100000_22(C1329580kav c1329580kav, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1329580kav;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1100000_22(ImageFeatureReporter imageFeatureReporter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageFeatureReporter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1100000_22(TabLayout tabLayout, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = tabLayout;
        this.s0 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        C18485075s c18485075s = (C18485075s) obj;
        if (c18485075s != null) {
            String str = aLambdaS147S1100000_22.s0;
            Function1 function1 = (Function1) aLambdaS147S1100000_22.l1;
            if (Intrinsics.areEqual(c18485075s.LIZ, str)) {
                function1.invoke(c18485075s);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        C18485075s c18485075s = (C18485075s) obj;
        if (c18485075s != null) {
            String str = aLambdaS147S1100000_22.s0;
            Function1 function1 = (Function1) aLambdaS147S1100000_22.l1;
            if (Intrinsics.areEqual(c18485075s.LIZ, str)) {
                function1.invoke(c18485075s);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        C18485075s c18485075s = (C18485075s) obj;
        if (c18485075s != null) {
            String str = aLambdaS147S1100000_22.s0;
            Function1 function1 = (Function1) aLambdaS147S1100000_22.l1;
            if (Intrinsics.areEqual(c18485075s.LIZ, str)) {
                function1.invoke(c18485075s);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        PTYTaskData pTYTaskData;
        Continuation continuation = (Continuation) obj;
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        String str = aLambdaS147S1100000_22.s0;
        JSONObject jSONObject = (JSONObject) aLambdaS147S1100000_22.l1;
        final ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(continuation, (Continuation<? super C415120G9j>) 23);
        IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        if (jSONObject != null) {
            pTYTaskData = new PTYTaskData(jSONObject);
        } else {
            pTYTaskData = null;
        }
        IPitayaCore.DefaultImpls.runTask$default(core, str, pTYTaskData, null, new PTYTaskResultCallback() { // from class: com.bytedance.ies.ugc.aweme.category.utils.PitayaUtils$makeTaskResultCallback$1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData2, PTYPackageInfo pTYPackageInfo) {
                C415130G9k c415130G9k;
                Function1<C415120G9j, Unit> function1 = aLambdaS893S0100000_9;
                JSONObject params = null;
                if (pTYError != null) {
                    c415130G9k = new C415130G9k(pTYError.getDomain(), pTYError.getCode(), pTYError.getSubCode(), pTYError.getSummary());
                } else {
                    c415130G9k = null;
                }
                if (pTYTaskData2 != null) {
                    params = pTYTaskData2.getParams();
                }
                function1.invoke(new C415120G9j(z, c415130G9k, params));
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        boolean z;
        C926000a5z it = (C926000a5z) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.equals(aLambdaS147S1100000_22.s0) && Intrinsics.areEqual(it.LIZIZ, (OnMessageListener) aLambdaS147S1100000_22.l1)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        LivePreviewAutoEnterTrigger livePreviewAutoEnterTrigger = (LivePreviewAutoEnterTrigger) aLambdaS147S1100000_22.l1;
        livePreviewAutoEnterTrigger.LJII = aLambdaS147S1100000_22.s0;
        Disposable disposable = livePreviewAutoEnterTrigger.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        InterfaceC920470Zx4 interfaceC920470Zx4 = ((LivePreviewAutoEnterTrigger) aLambdaS147S1100000_22.l1).LIZJ;
        if (interfaceC920470Zx4 != null) {
            interfaceC920470Zx4.LIZLLL();
        }
        LivePreviewAutoEnterTrigger livePreviewAutoEnterTrigger2 = (LivePreviewAutoEnterTrigger) aLambdaS147S1100000_22.l1;
        livePreviewAutoEnterTrigger2.LJFF = null;
        InterfaceC920480Zx5 interfaceC920480Zx5 = livePreviewAutoEnterTrigger2.LIZLLL;
        if (interfaceC920480Zx5 != null) {
            interfaceC920480Zx5.LIZ(0L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        C955810as4 it = (C955810as4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(((TabLayout) aLambdaS147S1100000_22.l1).getContext(), aLambdaS147S1100000_22.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        Throwable th = (Throwable) obj;
        boolean z = C911390ZiQ.LIZ;
        String str = ((ImageFeatureReporter) aLambdaS147S1100000_22.l1).LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadBussinessFeatures, fail, ");
        sb.append(th.getMessage());
        C911390ZiQ.LIZIZ(str, StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        linkedHashMap.put("message", message);
        linkedHashMap.put("error_code", "-2");
        linkedHashMap.put("type", aLambdaS147S1100000_22.s0);
        C2359291HGy.LIZLLL().sendLog("livesdk_security_feature_record", linkedHashMap, Room.class, C274780Aj3.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        String keyword = (String) obj;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        DescWidget descWidget = (DescWidget) aLambdaS147S1100000_22.l1;
        if (!descWidget.f8871m) {
            String str = aLambdaS147S1100000_22.s0;
            descWidget.getClass();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("long_press_search_show", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("search_position", "introduction"), TuplesKt.to("enter_from", "challenge"), TuplesKt.to("enter_group_id", str), TuplesKt.to("words_content", keyword)), "com.ss.android.ugc.aweme.challenge.ui.header.widget.DescWidget", "com.ss.android.ugc.aweme.challenge.ui.header.widget.DescWidget", "mobSearchShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            ((DescWidget) aLambdaS147S1100000_22.l1).f8871m = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        String keyword = (String) obj;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C1329580kav c1329580kav = (C1329580kav) aLambdaS147S1100000_22.l1;
        if (!c1329580kav.LIZLLL) {
            String str = aLambdaS147S1100000_22.s0;
            c1329580kav.getClass();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("long_press_search_show", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("search_position", "introduction"), TuplesKt.to("enter_from", "challenge"), TuplesKt.to("enter_group_id", str), TuplesKt.to("words_content", keyword)), "com.ss.android.ugc.aweme.topic.ui.viewholder.TopicDetailDescViewHolder", "com.ss.android.ugc.aweme.topic.ui.viewholder.TopicDetailDescViewHolder", "mobSearchShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            ((C1329580kav) aLambdaS147S1100000_22.l1).LIZLLL = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        ((Boolean) obj).booleanValue();
        Long l = ((StrategyTracker) aLambdaS147S1100000_22.l1).LIZJ.get(aLambdaS147S1100000_22.s0);
        if (l == null) {
            C950360ajH.LJ(((StrategyTracker) aLambdaS147S1100000_22.l1).LIZJ, aLambdaS147S1100000_22.s0, 1L);
            ((StrategyTracker) aLambdaS147S1100000_22.l1).LJI++;
        } else {
            C950360ajH.LJ(((StrategyTracker) aLambdaS147S1100000_22.l1).LIZJ, aLambdaS147S1100000_22.s0, Long.valueOf(l.longValue() + 1));
        }
        StrategyTracker strategyTracker = (StrategyTracker) aLambdaS147S1100000_22.l1;
        if (strategyTracker.LJI > strategyTracker.LJIIIIZZ) {
            strategyTracker.LIZ();
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        ((Boolean) obj).booleanValue();
        Long l = ((StrategyTracker) aLambdaS147S1100000_22.l1).LIZIZ.get(aLambdaS147S1100000_22.s0);
        if (l == null) {
            C950360ajH.LJ(((StrategyTracker) aLambdaS147S1100000_22.l1).LIZIZ, aLambdaS147S1100000_22.s0, 1L);
            ((StrategyTracker) aLambdaS147S1100000_22.l1).LJI++;
            return null;
        }
        C950360ajH.LJ(((StrategyTracker) aLambdaS147S1100000_22.l1).LIZIZ, aLambdaS147S1100000_22.s0, Long.valueOf(l.longValue() + 1));
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        ((Boolean) obj).booleanValue();
        Long l = ((StrategyTracker) aLambdaS147S1100000_22.l1).LIZLLL.get(aLambdaS147S1100000_22.s0);
        if (l == null) {
            C950360ajH.LJ(((StrategyTracker) aLambdaS147S1100000_22.l1).LIZLLL, aLambdaS147S1100000_22.s0, 1L);
            ((StrategyTracker) aLambdaS147S1100000_22.l1).LJI++;
            return null;
        }
        C950360ajH.LJ(((StrategyTracker) aLambdaS147S1100000_22.l1).LIZLLL, aLambdaS147S1100000_22.s0, Long.valueOf(l.longValue() + 1));
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        ((Boolean) obj).booleanValue();
        Long l = ((StrategyTracker) aLambdaS147S1100000_22.l1).LJ.get(aLambdaS147S1100000_22.s0);
        if (l == null) {
            C950360ajH.LJ(((StrategyTracker) aLambdaS147S1100000_22.l1).LJ, aLambdaS147S1100000_22.s0, 1L);
            ((StrategyTracker) aLambdaS147S1100000_22.l1).LJI++;
            return null;
        }
        C950360ajH.LJ(((StrategyTracker) aLambdaS147S1100000_22.l1).LJ, aLambdaS147S1100000_22.s0, Long.valueOf(l.longValue() + 1));
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        C910250Zga c910250Zga = (C910250Zga) obj;
        if (c910250Zga.LIZLLL()) {
            boolean z = C911390ZiQ.LIZ;
            C911390ZiQ.LIZ(((ImageFeatureReporter) aLambdaS147S1100000_22.l1).LIZ, "uploadBussinessFeatures, success");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("error_code", "0");
            linkedHashMap.put("message", "upload_success");
            linkedHashMap.put("type", aLambdaS147S1100000_22.s0);
            C2359291HGy.LIZLLL().sendLog("livesdk_security_feature_record", linkedHashMap, Room.class, C274780Aj3.class);
        } else {
            boolean z2 = C911390ZiQ.LIZ;
            String str = ((ImageFeatureReporter) aLambdaS147S1100000_22.l1).LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uploadBussinessFeatures, fail, ");
            sb.append(c910250Zga.LIZIZ());
            C911390ZiQ.LIZIZ(str, StringBuilderCache.release(sb));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("message", c910250Zga.LIZIZ());
            linkedHashMap2.put("error_code", GeckoXAdapter.INVALID_BUCKET_ID);
            linkedHashMap2.put("type", aLambdaS147S1100000_22.s0);
            C2359291HGy.LIZLLL().sendLog("livesdk_security_feature_record", linkedHashMap2, Room.class, C274780Aj3.class);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        ViewGroup.LayoutParams layoutParams;
        if (((C933040aHL) aLambdaS147S1100000_22.l1).LJIJ()) {
            C933440aHz c933440aHzLIZJ = ((C933040aHL) aLambdaS147S1100000_22.l1).LIZJ();
            if (c933440aHzLIZJ != null) {
                c933440aHzLIZJ.wM(C933100aHR.LIZ);
            }
            ((C933040aHL) aLambdaS147S1100000_22.l1).g.LIZLLL(aLambdaS147S1100000_22.s0);
            final C933040aHL c933040aHL = (C933040aHL) aLambdaS147S1100000_22.l1;
            DuxTextView duxTextView = c933040aHL.e;
            if (duxTextView != null) {
                duxTextView.setText(LiveChannelFrequencyControlSetting.LIZ().LIZJ());
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = c933040aHL.d;
            if (duxGuestureGuideLottieAnimationView != null) {
                duxGuestureGuideLottieAnimationView.LIZJ(GestureType.Tap, DuxGuestureGuideLottieAnimationView.FromMode.Code);
            }
            LinearLayout linearLayout = c933040aHL.c;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            C932530aGW.LIZIZ("KMPGuideGestureComponent", "show click gesture");
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView2 = c933040aHL.d;
            if (duxGuestureGuideLottieAnimationView2 != null && (layoutParams = duxGuestureGuideLottieAnimationView2.getLayoutParams()) != null) {
                int iLIZ = (int) C1752906my.LIZ(c933040aHL.LIZIZ(), 100.0f);
                layoutParams.height = iLIZ;
                layoutParams.width = iLIZ;
            } else {
                layoutParams = null;
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView3 = c933040aHL.d;
            if (duxGuestureGuideLottieAnimationView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxGuestureGuideLottieAnimationView3, layoutParams);
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView4 = c933040aHL.d;
            if (duxGuestureGuideLottieAnimationView4 != null) {
                duxGuestureGuideLottieAnimationView4.setRepeatCount(2);
                duxGuestureGuideLottieAnimationView4.setRepeatMode(1);
                duxGuestureGuideLottieAnimationView4.removeAllAnimatorListeners();
                duxGuestureGuideLottieAnimationView4.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0aHM
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c933040aHL.LJIJJ(false);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c933040aHL.LJIJJ(false);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation, boolean z) {
                        MutableLiveData<Boolean> mutableLiveData;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = c933040aHL.LIZLLL();
                        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.v) != null) {
                            Boolean value = mutableLiveData.getValue();
                            Boolean bool = Boolean.TRUE;
                            if (!Intrinsics.areEqual(value, bool)) {
                                mutableLiveData.setValue(bool);
                            }
                        }
                    }
                });
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView5 = c933040aHL.d;
            if (duxGuestureGuideLottieAnimationView5 != null) {
                duxGuestureGuideLottieAnimationView5.playAnimation();
            }
            LinearLayout linearLayout2 = c933040aHL.c;
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout2, new ATListenerS628S0100000_22(c933040aHL, 6));
            }
            c933040aHL.p = SystemClock.elapsedRealtime();
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            LiveChannelLogger.LJFF(GuideType.DISCOVER_UNFOLD, -1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        boolean zAreEqual;
        ViewGroup.LayoutParams layoutParams;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        MutableLiveData<Boolean> mutableLiveData2;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = ((C933040aHL) aLambdaS147S1100000_22.l1).LIZLLL();
        int iIntValue = 0;
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL.f13754t) != null) {
            zAreEqual = Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            ((C933040aHL) aLambdaS147S1100000_22.l1).getClass();
            C932530aGW.LIZIZ("KMPGuideGestureComponent", "10s内有复访区操作，不展示引导手势");
        } else if (((C933040aHL) aLambdaS147S1100000_22.l1).LJIJI()) {
            ((C933040aHL) aLambdaS147S1100000_22.l1).f.LIZLLL(aLambdaS147S1100000_22.s0);
            final C933040aHL c933040aHL = (C933040aHL) aLambdaS147S1100000_22.l1;
            LinearLayout linearLayout = c933040aHL.c;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            DuxTextView duxTextView = c933040aHL.e;
            if (duxTextView != null) {
                duxTextView.setText(LiveChannelFrequencyControlSetting.LIZ().LJIIJ());
            }
            C932530aGW.LIZIZ("KMPGuideGestureComponent", "show slide up gesture");
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = c933040aHL.LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL2.f) != null && (value = mutableLiveData.getValue()) != null) {
                iIntValue = value.intValue();
            }
            LinearLayout linearLayout2 = c933040aHL.c;
            if (linearLayout2 != null) {
                linearLayout2.setTranslationY(linearLayout2.getTranslationY() + iIntValue);
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = c933040aHL.d;
            if (duxGuestureGuideLottieAnimationView != null && (layoutParams = duxGuestureGuideLottieAnimationView.getLayoutParams()) != null) {
                int iLIZ = (int) C1752906my.LIZ(c933040aHL.LIZIZ(), 160.0f);
                layoutParams.height = iLIZ;
                layoutParams.width = iLIZ;
            } else {
                layoutParams = null;
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView2 = c933040aHL.d;
            if (duxGuestureGuideLottieAnimationView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxGuestureGuideLottieAnimationView2, layoutParams);
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView3 = c933040aHL.d;
            if (duxGuestureGuideLottieAnimationView3 != null) {
                duxGuestureGuideLottieAnimationView3.LIZJ(GestureType.SwipeUp, DuxGuestureGuideLottieAnimationView.FromMode.Code);
                duxGuestureGuideLottieAnimationView3.setRepeatCount(2);
                duxGuestureGuideLottieAnimationView3.setRepeatMode(1);
                duxGuestureGuideLottieAnimationView3.removeAllAnimatorListeners();
                duxGuestureGuideLottieAnimationView3.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0aHN
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c933040aHL.LJIJJ(true);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c933040aHL.LJIJJ(true);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation, boolean z) {
                        MutableLiveData<Boolean> mutableLiveData3;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = c933040aHL.LIZLLL();
                        if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL3.u) != null) {
                            Boolean value2 = mutableLiveData3.getValue();
                            Boolean bool = Boolean.TRUE;
                            if (!Intrinsics.areEqual(value2, bool)) {
                                mutableLiveData3.setValue(bool);
                            }
                        }
                    }
                });
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView4 = c933040aHL.d;
            if (duxGuestureGuideLottieAnimationView4 != null) {
                duxGuestureGuideLottieAnimationView4.playAnimation();
            }
            LinearLayout linearLayout3 = c933040aHL.c;
            if (linearLayout3 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout3, new ATListenerS628S0100000_22(c933040aHL, 7));
            }
            c933040aHL.p = SystemClock.elapsedRealtime();
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            LiveChannelLogger.LJFF(GuideType.SLIDE_MORE_LIVE, -1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        ViewGroup.LayoutParams layoutParams;
        if (((C933030aHK) aLambdaS147S1100000_22.l1).LJIJ()) {
            C933440aHz c933440aHzLIZJ = ((C933030aHK) aLambdaS147S1100000_22.l1).LIZJ();
            if (c933440aHzLIZJ != null) {
                c933440aHzLIZJ.wM(C933100aHR.LIZ);
            }
            ((C933030aHK) aLambdaS147S1100000_22.l1).g.LIZLLL(aLambdaS147S1100000_22.s0);
            final C933030aHK c933030aHK = (C933030aHK) aLambdaS147S1100000_22.l1;
            DuxTextView duxTextView = c933030aHK.e;
            if (duxTextView != null) {
                duxTextView.setText(LiveChannelFrequencyControlSetting.LIZ().LIZJ());
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = c933030aHK.d;
            if (duxGuestureGuideLottieAnimationView != null) {
                duxGuestureGuideLottieAnimationView.LIZJ(GestureType.Tap, DuxGuestureGuideLottieAnimationView.FromMode.Code);
            }
            LinearLayout linearLayout = c933030aHK.c;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            C932530aGW.LIZIZ("LiveChannelGuideGestureComponent", "show click gesture");
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView2 = c933030aHK.d;
            if (duxGuestureGuideLottieAnimationView2 != null && (layoutParams = duxGuestureGuideLottieAnimationView2.getLayoutParams()) != null) {
                int iLIZ = (int) C1752906my.LIZ(c933030aHK.LIZIZ(), 100.0f);
                layoutParams.height = iLIZ;
                layoutParams.width = iLIZ;
            } else {
                layoutParams = null;
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView3 = c933030aHK.d;
            if (duxGuestureGuideLottieAnimationView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxGuestureGuideLottieAnimationView3, layoutParams);
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView4 = c933030aHK.d;
            if (duxGuestureGuideLottieAnimationView4 != null) {
                duxGuestureGuideLottieAnimationView4.setRepeatCount(2);
                duxGuestureGuideLottieAnimationView4.setRepeatMode(1);
                duxGuestureGuideLottieAnimationView4.removeAllAnimatorListeners();
                duxGuestureGuideLottieAnimationView4.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0aHO
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c933030aHK.LJIJJ(false);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c933030aHK.LJIJJ(false);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation, boolean z) {
                        MutableLiveData<Boolean> mutableLiveData;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = c933030aHK.LIZLLL();
                        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.v) != null) {
                            Boolean value = mutableLiveData.getValue();
                            Boolean bool = Boolean.TRUE;
                            if (!Intrinsics.areEqual(value, bool)) {
                                mutableLiveData.setValue(bool);
                            }
                        }
                    }
                });
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView5 = c933030aHK.d;
            if (duxGuestureGuideLottieAnimationView5 != null) {
                duxGuestureGuideLottieAnimationView5.playAnimation();
            }
            LinearLayout linearLayout2 = c933030aHK.c;
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout2, new ATListenerS628S0100000_22(c933030aHK, 8));
            }
            c933030aHK.p = SystemClock.elapsedRealtime();
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            LiveChannelLogger.LJFF(GuideType.DISCOVER_UNFOLD, -1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS147S1100000_22 aLambdaS147S1100000_22, Object obj) {
        boolean zAreEqual;
        ViewGroup.LayoutParams layoutParams;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        MutableLiveData<Boolean> mutableLiveData2;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = ((C933030aHK) aLambdaS147S1100000_22.l1).LIZLLL();
        int iIntValue = 0;
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL.f13754t) != null) {
            zAreEqual = Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            ((C933030aHK) aLambdaS147S1100000_22.l1).getClass();
            C932530aGW.LIZIZ("LiveChannelGuideGestureComponent", "10s内有复访区操作，不展示引导手势");
        } else if (((C933030aHK) aLambdaS147S1100000_22.l1).LJIJI()) {
            ((C933030aHK) aLambdaS147S1100000_22.l1).f.LIZLLL(aLambdaS147S1100000_22.s0);
            final C933030aHK c933030aHK = (C933030aHK) aLambdaS147S1100000_22.l1;
            LinearLayout linearLayout = c933030aHK.c;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            DuxTextView duxTextView = c933030aHK.e;
            if (duxTextView != null) {
                duxTextView.setText(LiveChannelFrequencyControlSetting.LIZ().LJIIJ());
            }
            C932530aGW.LIZIZ("LiveChannelGuideGestureComponent", "show slide up gesture");
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = c933030aHK.LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL2.f) != null && (value = mutableLiveData.getValue()) != null) {
                iIntValue = value.intValue();
            }
            LinearLayout linearLayout2 = c933030aHK.c;
            if (linearLayout2 != null) {
                linearLayout2.setTranslationY(linearLayout2.getTranslationY() + iIntValue);
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = c933030aHK.d;
            if (duxGuestureGuideLottieAnimationView != null && (layoutParams = duxGuestureGuideLottieAnimationView.getLayoutParams()) != null) {
                int iLIZ = (int) C1752906my.LIZ(c933030aHK.LIZIZ(), 160.0f);
                layoutParams.height = iLIZ;
                layoutParams.width = iLIZ;
            } else {
                layoutParams = null;
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView2 = c933030aHK.d;
            if (duxGuestureGuideLottieAnimationView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxGuestureGuideLottieAnimationView2, layoutParams);
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView3 = c933030aHK.d;
            if (duxGuestureGuideLottieAnimationView3 != null) {
                duxGuestureGuideLottieAnimationView3.LIZJ(GestureType.SwipeUp, DuxGuestureGuideLottieAnimationView.FromMode.Code);
                duxGuestureGuideLottieAnimationView3.setRepeatCount(2);
                duxGuestureGuideLottieAnimationView3.setRepeatMode(1);
                duxGuestureGuideLottieAnimationView3.removeAllAnimatorListeners();
                duxGuestureGuideLottieAnimationView3.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0aHP
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c933030aHK.LJIJJ(true);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c933030aHK.LJIJJ(true);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation, boolean z) {
                        MutableLiveData<Boolean> mutableLiveData3;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = c933030aHK.LIZLLL();
                        if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL3.u) != null) {
                            Boolean value2 = mutableLiveData3.getValue();
                            Boolean bool = Boolean.TRUE;
                            if (!Intrinsics.areEqual(value2, bool)) {
                                mutableLiveData3.setValue(bool);
                            }
                        }
                    }
                });
            }
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView4 = c933030aHK.d;
            if (duxGuestureGuideLottieAnimationView4 != null) {
                duxGuestureGuideLottieAnimationView4.playAnimation();
            }
            LinearLayout linearLayout3 = c933030aHK.c;
            if (linearLayout3 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout3, new ATListenerS628S0100000_22(c933030aHK, 9));
            }
            c933030aHK.p = SystemClock.elapsedRealtime();
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            LiveChannelLogger.LJFF(GuideType.SLIDE_MORE_LIVE, -1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1100000_22(String str, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS147S1100000_22(String str, String str2, Function1<? super C18485075s, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1100000_22(String str, OnMessageListener onMessageListener, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = onMessageListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1100000_22(LivePreviewAutoEnterTrigger livePreviewAutoEnterTrigger, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = livePreviewAutoEnterTrigger;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1100000_22(StrategyTracker strategyTracker, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = strategyTracker;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1100000_22(DescWidget descWidget, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = descWidget;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1100000_22(C933030aHK c933030aHK, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c933030aHK;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1100000_22(C933040aHL c933040aHL, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c933040aHL;
        this.s0 = str;
    }
}

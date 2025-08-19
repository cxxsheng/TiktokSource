package com.ss.android.ugc.campaign.coin.newpendant;

import X.AbstractC1107270eoM;
import X.C0UKK;
import X.C1025390cgI;
import X.C1039703vE;
import X.C1103130ehg;
import X.C1103140ehh;
import X.C1104270ejW;
import X.C1104410ejk;
import X.C1104420ejl;
import X.C1104440ejn;
import X.C1104450ejo;
import X.C1107230eoI;
import X.C1107240eoJ;
import X.C1107600eot;
import X.C1107990epW;
import X.C1ILL;
import X.C966090b8e;
import X.C980540bVx;
import X.InterfaceC1101920efj;
import X.InterfaceC1102640egt;
import X.InterfaceC1103330ei0;
import X.InterfaceC1107040enz;
import X.InterfaceC1107250eoK;
import Y.AConsumerS112S0100000_25;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.LivePreviewRule;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.VideoTimeRule;
import com.ss.android.ugc.campaign.coin.exp.DouyinPendantUpdatePeriodOptExp;
import com.ss.android.ugc.campaign.coin.manager.CoinChecker;
import com.ss.android.ugc.campaign.coin.newpendant.CoinCountdownComponent;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.campaign.timer.CountDownTimerV2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public final class CoinCountdownComponent extends AbstractC1107270eoM {
    public CountDownTimerV2 c;
    public boolean f;
    public Disposable g;
    public C980540bVx h;
    public C1103140ehh i;
    public C1103140ehh j;
    public CoinChecker k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13761m;
    public final InterfaceC1102640egt n;
    public final InterfaceC1107040enz o;
    public String p;
    public C1104270ejW q;
    public final Function1<? super Boolean, Unit> r;
    public final Function1<? super Boolean, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final C1107230eoI f13762t;
    public LivePreviewRule u;
    public final C1107240eoJ v;
    public VideoTimeRule w;
    public boolean x;
    public boolean y;
    public final CopyOnWriteArraySet<InterfaceC1107250eoK> b = new CopyOnWriteArraySet<>();
    public long d = 1;
    public boolean e = true;

    @Override // X.AbstractC1107270eoM
    public final void LJIIIZ() {
        CountDownTimerV2 countDownTimerV2 = this.c;
        if (countDownTimerV2 != null) {
            countDownTimerV2.LJ();
        }
    }

    @Override // X.AbstractC1107270eoM
    public final void LJIIJJI() {
        CountDownTimerV2 countDownTimerV2 = this.c;
        if (countDownTimerV2 != null) {
            countDownTimerV2.LJFF();
        }
    }

    @Override // X.AbstractC1107270eoM
    public final void LIZJ() {
        Iterator<InterfaceC1107250eoK> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    @Override // X.AbstractC1107270eoM
    public final boolean LJI() {
        C1103140ehh c1103140ehh = this.j;
        if (c1103140ehh != null && c1103140ehh.LIZ() && this.l) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1107270eoM
    public final void LIZ() {
        CountDownTimerV2 countDownTimerV2 = this.c;
        if (countDownTimerV2 != null) {
            countDownTimerV2.stop();
        }
        this.c = null;
        this.a = false;
        Iterator<InterfaceC1107250eoK> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onCancel();
        }
    }

    @Override // X.AbstractC1107270eoM
    public final boolean LIZLLL() {
        C1103140ehh c1103140ehh;
        CoinChecker coinChecker;
        C1103140ehh c1103140ehh2 = this.i;
        if (c1103140ehh2 != null && !c1103140ehh2.LIZ() && (c1103140ehh = this.j) != null && c1103140ehh.LIZ() && this.e && (coinChecker = this.k) != null && !coinChecker.k) {
            return true;
        }
        return false;
    }

    public final void LJIJJLI() {
        Boolean bool;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkTimer:");
        sb.append(this.f13761m);
        sb.append(',');
        sb.append(this.l);
        sb.append(',');
        sb.append(false);
        sb.append(',');
        if (this.k != null) {
            bool = Boolean.FALSE;
        } else {
            bool = null;
        }
        sb.append(bool);
        StringBuilderCache.release(sb);
        if (this.f13761m && this.l) {
            LJIIJJI();
        } else {
            LJIIIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIL() {
        C1104420ejl c1104420ejlLJIJJ;
        C966090b8e c966090b8eLJIILL;
        String string;
        String string2;
        C980540bVx c980540bVx;
        List<String> listLIZJ;
        final ArrayList arrayList;
        List<String> listArrayListOf;
        C1104410ejk c1104410ejkLIZIZ;
        List<String> listLIZIZ;
        C1104450ejo c1104450ejoLIZ;
        int iIntValue;
        C1104410ejk c1104410ejkLIZ;
        Map<String, Integer> mapLIZLLL;
        Integer num;
        Map<String, Integer> mapLIZLLL2;
        Integer num2;
        C1104410ejk c1104410ejkLIZIZ2;
        C1104410ejk c1104410ejkLIZJ;
        C1104410ejk c1104410ejkLIZIZ3;
        C1107600eot c1107600eot;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        List<String> listLIZJ2 = null;
        if (!(obj instanceof C0UKK)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null && (c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue()) != null) {
            c1104420ejlLJIJJ = c1107600eot.LJIJJ();
            c966090b8eLJIILL = c1107600eot.LJIILL();
        } else {
            c1104420ejlLJIJJ = null;
            c966090b8eLJIILL = null;
        }
        C1103140ehh c1103140ehh = this.i;
        if (c1103140ehh != null) {
            Function1<? super Boolean, Unit> listener = this.s;
            Intrinsics.checkNotNullParameter(listener, "listener");
            c1103140ehh.LIZLLL.remove(listener);
        }
        C1103140ehh c1103140ehh2 = this.j;
        if (c1103140ehh2 != null) {
            Function1<? super Boolean, Unit> listener2 = this.r;
            Intrinsics.checkNotNullParameter(listener2, "listener");
            c1103140ehh2.LIZLLL.remove(listener2);
        }
        C1103140ehh c1103140ehh3 = this.i;
        if (c1103140ehh3 != null) {
            c1103140ehh3.LIZJ();
        }
        C1103140ehh c1103140ehh4 = this.j;
        if (c1103140ehh4 != null) {
            c1103140ehh4.LIZJ();
        }
        LivePreviewRule livePreviewRule = this.u;
        if (livePreviewRule != null) {
            livePreviewRule.LIZJ(this.f13762t);
        }
        VideoTimeRule videoTimeRule = this.w;
        if (videoTimeRule != null) {
            videoTimeRule.LIZJ(this.v);
        }
        final ICommercializeFeedService iCommercializeFeedServiceLJJJJZI = CommercializeFeedServiceImpl.LJJJJZI();
        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onConfigChange rule: ");
        if (c1104420ejlLJIJJ != null) {
            string = c1104420ejlLJIJJ.toString();
        } else {
            string = null;
        }
        sb2.append(string);
        sb2.append(" taskProgress: ");
        if (c966090b8eLJIILL != null) {
            string2 = c966090b8eLJIILL.toString();
        } else {
            string2 = null;
        }
        sb2.append(string2);
        campaignLogger2.i("CoinCountdownComponent", StringBuilderCache.release(sb2));
        if (c966090b8eLJIILL != null) {
            c980540bVx = new C980540bVx(c966090b8eLJIILL);
        } else {
            c980540bVx = null;
        }
        this.h = c980540bVx;
        if (c1104420ejlLJIJJ != null && (c1104410ejkLIZIZ3 = c1104420ejlLJIJJ.LIZIZ()) != null) {
            listLIZJ = c1104410ejkLIZIZ3.LIZJ();
        } else {
            listLIZJ = null;
        }
        if (listLIZJ == null) {
            arrayList = CollectionsKt__CollectionsKt.arrayListOf("non_block_opening", "ad_brand_opening");
        } else {
            if (c1104420ejlLJIJJ == null || (c1104410ejkLIZIZ = c1104420ejlLJIJJ.LIZIZ()) == null || (listArrayListOf = c1104410ejkLIZIZ.LIZJ()) == null) {
                listArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("non_block_opening", "ad_brand_opening");
            }
            arrayList = new ArrayList(listArrayListOf);
            arrayList.add("non_block_opening");
            arrayList.add("ad_brand_opening");
        }
        if (c1104420ejlLJIJJ != null && (c1104410ejkLIZJ = c1104420ejlLJIJJ.LIZJ()) != null) {
            listLIZIZ = c1104410ejkLIZJ.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        if (c1104420ejlLJIJJ != null && (c1104410ejkLIZIZ2 = c1104420ejlLJIJJ.LIZIZ()) != null) {
            c1104450ejoLIZ = c1104410ejkLIZIZ2.LIZ();
        } else {
            c1104450ejoLIZ = null;
        }
        C1103130ehg c1103130ehg = new C1103130ehg(arrayList, listLIZIZ, null, C1104440ejn.LIZ(c1104450ejoLIZ));
        campaignLogger2.i("CoinCountdownComponent", "videoType=" + arrayList + " showRule=" + c1103130ehg);
        this.i = new C1103140ehh(c1103130ehg, new Function5<Boolean, Boolean, Boolean, Boolean, Boolean, Boolean>() { // from class: com.ss.android.ugc.campaign.coin.newpendant.CoinCountdownComponent$onConfigChangeInner$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(5);
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:20:0x006c A[Catch: all -> 0x00c0, TryCatch #0 {all -> 0x00c0, blocks: (B:3:0x002e, B:5:0x0032, B:7:0x003a, B:8:0x003c, B:10:0x0042, B:12:0x004c, B:14:0x0050, B:16:0x0058, B:20:0x006c, B:22:0x007f, B:23:0x009c, B:26:0x00a1, B:28:0x00a5, B:31:0x00ad, B:33:0x00b3, B:36:0x00bb), top: B:97:0x002e }] */
            /* JADX WARN: Removed duplicated region for block: B:82:0x01a3  */
            @Override // kotlin.jvm.functions.Function5
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.Boolean invoke(java.lang.Boolean r14, java.lang.Boolean r15, java.lang.Boolean r16, java.lang.Boolean r17, java.lang.Boolean r18) {
                /*
                    Method dump skipped, instructions count: 500
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.newpendant.CoinCountdownComponent$onConfigChangeInner$2.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
        if (c1104420ejlLJIJJ != null && (mapLIZLLL2 = c1104420ejlLJIJJ.LIZLLL()) != null && (num2 = mapLIZLLL2.get("live")) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 180;
        }
        this.u = new LivePreviewRule(iIntValue * 1000);
        if (c1104420ejlLJIJJ != null && (mapLIZLLL = c1104420ejlLJIJJ.LIZLLL()) != null && (num = mapLIZLLL.get("all")) != null) {
            this.w = new VideoTimeRule(num.intValue() * 1000);
        }
        if (c1104420ejlLJIJJ != null && (c1104410ejkLIZ = c1104420ejlLJIJJ.LIZ()) != null) {
            listLIZJ2 = c1104410ejkLIZ.LIZJ();
        }
        this.j = new C1103140ehh(true, new C1103130ehg(listLIZJ2, null, null, null), new Function5<Boolean, Boolean, Boolean, Boolean, Boolean, Boolean>() { // from class: com.ss.android.ugc.campaign.coin.newpendant.CoinCountdownComponent$onConfigChangeInner$4
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
                boolean z;
                bool.booleanValue();
                boolean zBooleanValue = bool2.booleanValue();
                bool3.booleanValue();
                boolean zBooleanValue2 = bool4.booleanValue();
                bool5.booleanValue();
                CoinCountdownComponent coinCountdownComponent = this.this$0;
                if ((((coinCountdownComponent.x || (zBooleanValue && coinCountdownComponent.y)) && zBooleanValue2) || (coinCountdownComponent.f && coinCountdownComponent.l)) && coinCountdownComponent.e) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }, true);
        C1103140ehh c1103140ehh5 = this.i;
        if (c1103140ehh5 != null) {
            Function1<? super Boolean, Unit> listener3 = this.s;
            Intrinsics.checkNotNullParameter(listener3, "listener");
            c1103140ehh5.LIZLLL.add(listener3);
        }
        C1103140ehh c1103140ehh6 = this.j;
        if (c1103140ehh6 != null) {
            Function1<? super Boolean, Unit> listener4 = this.r;
            Intrinsics.checkNotNullParameter(listener4, "listener");
            c1103140ehh6.LIZLLL.add(listener4);
        }
    }

    @Override // X.AbstractC1107270eoM
    public final void LJIILIIL(boolean z) {
        this.f = z;
    }

    @Override // X.AbstractC1107270eoM
    public final void LJIILL(boolean z) {
        this.e = z;
        LJI();
    }

    public final void LJJI(CoinChecker coinChecker) {
        this.k = coinChecker;
        C1103140ehh c1103140ehh = this.i;
        if (c1103140ehh != null) {
            c1103140ehh.LIZ();
        }
    }

    @Override // X.AbstractC1107270eoM
    public final synchronized void LJFF(long j) {
        C1025390cgI value;
        float fLIZ;
        C980540bVx c980540bVx;
        LIZ();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoTimerGroup newTimer: ");
        sb.append(j);
        campaignLogger.i("CoinCountdownComponent", StringBuilderCache.release(sb));
        if (j <= 0) {
            return;
        }
        InterfaceC1102640egt interfaceC1102640egt = this.n;
        C1104270ejW value2 = null;
        if (interfaceC1102640egt != null) {
            value = interfaceC1102640egt.getValue();
        } else {
            value = null;
        }
        InterfaceC1107040enz interfaceC1107040enz = this.o;
        if (interfaceC1107040enz != null) {
            value2 = interfaceC1107040enz.getValue();
        }
        if (value == null || value2 == null || (c980540bVx = this.h) == null) {
            fLIZ = 1.0f;
        } else {
            fLIZ = c980540bVx.LIZ(value, value2);
        }
        this.d = j;
        CountDownTimerV2 countDownTimerV2 = new CountDownTimerV2(fLIZ, j, ((Number) DouyinPendantUpdatePeriodOptExp.LIZ.getValue()).intValue(), new C1ILL() { // from class: X.0eoG
            @Override // X.C1ILL
            public final void onPause() {
            }

            @Override // X.C1ILL
            public final void onStopped() {
            }

            @Override // X.C1ILL
            public final void onStart() {
                CoinCountdownComponent coinCountdownComponent = this.LIZ;
                coinCountdownComponent.a = true;
                Iterator<InterfaceC1107250eoK> it = coinCountdownComponent.b.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(coinCountdownComponent.d);
                }
            }

            @Override // X.C1ILL
            public final void onFinish() {
                CoinCountdownComponent coinCountdownComponent = this.LIZ;
                coinCountdownComponent.getClass();
                CampaignLogger.INSTANCE.i("CoinCountdownComponent", "VideoTimerGroup onFinish");
                coinCountdownComponent.a = false;
                coinCountdownComponent.c = null;
                Iterator<InterfaceC1107250eoK> it = coinCountdownComponent.b.iterator();
                while (it.hasNext()) {
                    it.next().onFinish();
                }
            }

            @Override // X.C1ILL
            public final void onTick(long j2) {
                Iterator<InterfaceC1107250eoK> it = this.LIZ.b.iterator();
                while (it.hasNext()) {
                    it.next().onTick(j2);
                }
            }
        });
        this.c = countDownTimerV2;
        countDownTimerV2.LJII();
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0eoI] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0eoJ] */
    public CoinCountdownComponent(int i) {
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        this.n = (InterfaceC1102640egt) (obj instanceof InterfaceC1102640egt ? obj : null);
        Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
        if (obj2 == null) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
            campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        this.o = (InterfaceC1107040enz) (obj2 instanceof InterfaceC1107040enz ? obj2 : null);
        this.r = new ALambdaS909S0100000_25(this, 244);
        this.s = new ALambdaS909S0100000_25(this, 245);
        this.y = true;
        CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("taskType=");
        sb3.append(0);
        campaignLogger3.i("CoinCountdownComponent", StringBuilderCache.release(sb3));
        LJIL();
        this.f13762t = new InterfaceC1101920efj<Boolean>() { // from class: X.0eoI
            @Override // X.InterfaceC1101920efj
            public final void onChange(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                CoinCountdownComponent coinCountdownComponent = this.LIZ;
                coinCountdownComponent.x = zBooleanValue;
                C1103140ehh c1103140ehh = coinCountdownComponent.j;
                if (c1103140ehh != null) {
                    c1103140ehh.LIZ();
                }
            }
        };
        this.v = new InterfaceC1101920efj<Boolean>() { // from class: X.0eoJ
            @Override // X.InterfaceC1101920efj
            public final void onChange(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                CoinCountdownComponent coinCountdownComponent = this.LIZ;
                coinCountdownComponent.y = zBooleanValue;
                C1103140ehh c1103140ehh = coinCountdownComponent.j;
                if (c1103140ehh != null) {
                    c1103140ehh.LIZ();
                }
            }
        };
        try {
            C1107990epW.LIZIZ();
            this.g = C1107990epW.LIZJ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 243), 138), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(606), 138));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.new91.CoinCountdownComponent", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("register live room avoide: ");
            sb4.append(th);
            campaignLogger4.e("CoinCountdownComponent", StringBuilderCache.release(sb4));
        }
    }

    public final void LJIJI(LifecycleOwner lifecycleOwner, final CoinPendantManager videoTimerListener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(videoTimerListener, "videoTimerListener");
        this.b.add(videoTimerListener);
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0eoH
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.b.remove(videoTimerListener);
            }
        });
    }
}

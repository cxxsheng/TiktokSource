package kotlin.jvm.internal;

import X.AbstractC20274714Es;
import X.C13Q2;
import X.C13WO;
import X.C19926612r7;
import X.C20134013jT;
import X.C20145313lI;
import X.C535900KtF;
import X.InterfaceC20134313jW;
import X.InterfaceC20148213ll;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGift;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECVideoBoxForGiftList;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.ECVideoBoxForLynx;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.SimVideoBoxForLynx;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.SimVideoBoxForNative;
import com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox;
import com.ss.android.ugc.aweme.experiment.WeakNetAbility;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.BlockType;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.BufferingMonitor;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.monitor.OfflineModeBlockMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.BlockMonitor;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.ability.TabLandGuideTriggerEventConsumer;
import com.ss.android.ugc.aweme.homepage.land.IHomePageTabsChangeService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.openplatform.auth.AuthInfoRequester;
import com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.music_legacy.DownloadException;
import io.reactivex.disposables.Disposable;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes36.dex */
public class ALambdaS165S1100000_40 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS165S1100000_40(AbstractC20274714Es abstractC20274714Es, AbstractC20274714Es<Object, Object> abstractC20274714Es2, String str) {
        super(1);
        this.$t = str;
        this.l1 = abstractC20274714Es;
        this.s0 = abstractC20274714Es2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(ECVideoBoxForGiftList eCVideoBoxForGiftList, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCVideoBoxForGiftList;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(ECVideoBoxForLynx eCVideoBoxForLynx, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCVideoBoxForLynx;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(String str, InterfaceC20134313jW interfaceC20134313jW, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = interfaceC20134313jW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(String str, ECVideoBoxForGift eCVideoBoxForGift, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = eCVideoBoxForGift;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(String str, ECVideoBoxForGiftList eCVideoBoxForGiftList, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = eCVideoBoxForGiftList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(String str, ECVideoBoxForLynx eCVideoBoxForLynx, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = eCVideoBoxForLynx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(String str, SimVideoBoxForLynx simVideoBoxForLynx, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = simVideoBoxForLynx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(String str, SimVideoBoxForNative simVideoBoxForNative, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = simVideoBoxForNative;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(String str, DeclarativeVideoPlayBox declarativeVideoPlayBox, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = declarativeVideoPlayBox;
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
            case 19:
                return invoke$19(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        ((AbstractC20274714Es) aLambdaS165S1100000_40.l1).LIZIZ.put(aLambdaS165S1100000_40.s0, obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECVideoBoxForGift eCVideoBoxForGift = (ECVideoBoxForGift) aLambdaS165S1100000_40.l1;
        boolean z = !Intrinsics.areEqual(aLambdaS165S1100000_40.s0, eCVideoBoxForGift.f9067m);
        if (z) {
            eCVideoBoxForGift.l = true;
        } else {
            eCVideoBoxForGift.getClass();
        }
        eCVideoBoxForGift.a = z;
        ECVideoBoxForGift eCVideoBoxForGift2 = (ECVideoBoxForGift) aLambdaS165S1100000_40.l1;
        eCVideoBoxForGift2.f9067m = aLambdaS165S1100000_40.s0;
        eCVideoBoxForGift2.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DeclarativeVideoPlayBox declarativeVideoPlayBox = (DeclarativeVideoPlayBox) aLambdaS165S1100000_40.l1;
        boolean z = !Intrinsics.areEqual(aLambdaS165S1100000_40.s0, declarativeVideoPlayBox.s);
        if (z) {
            declarativeVideoPlayBox.r = true;
        } else {
            declarativeVideoPlayBox.getClass();
        }
        declarativeVideoPlayBox.b = z;
        DeclarativeVideoPlayBox declarativeVideoPlayBox2 = (DeclarativeVideoPlayBox) aLambdaS165S1100000_40.l1;
        declarativeVideoPlayBox2.s = aLambdaS165S1100000_40.s0;
        declarativeVideoPlayBox2.LJIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        Disposable disposable;
        int i = OfflineModeBlockMonitor.LIZIZ;
        OfflineModeBlockMonitor.LIZIZ(aLambdaS165S1100000_40.s0, PageSessionHandleDelay.DEFAULT, (InterfaceC20134313jW) aLambdaS165S1100000_40.l1);
        int i2 = OfflineModeBlockMonitor.LIZIZ + 1;
        OfflineModeBlockMonitor.LIZIZ = i2;
        if (i2 >= 30 && (disposable = OfflineModeBlockMonitor.LIZLLL) != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        Disposable disposable;
        int i = BlockMonitor.LIZIZ;
        BlockMonitor.LIZIZ(2000L, (InterfaceC20134313jW) aLambdaS165S1100000_40.l1);
        int i2 = BlockMonitor.LIZIZ + 1;
        BlockMonitor.LIZIZ = i2;
        if (i2 >= 30 && (disposable = BlockMonitor.LIZLLL) != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        String strSubstring;
        InterfaceC20148213ll it = (InterfaceC20148213ll) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = ((C20145313lI) aLambdaS165S1100000_40.l1).LIZ;
        if (aLambdaS165S1100000_40.s0.length() > 1500) {
            String str = aLambdaS165S1100000_40.s0;
            Intrinsics.checkNotNull(str);
            strSubstring = str.substring(0, 1500);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = aLambdaS165S1100000_40.s0;
        }
        it.LIZIZ(new DownloadException(i, strSubstring));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECVideoBoxForGiftList eCVideoBoxForGiftList = (ECVideoBoxForGiftList) aLambdaS165S1100000_40.l1;
        boolean z = !Intrinsics.areEqual(aLambdaS165S1100000_40.s0, eCVideoBoxForGiftList.o);
        if (z) {
            eCVideoBoxForGiftList.n = true;
        } else {
            eCVideoBoxForGiftList.getClass();
        }
        eCVideoBoxForGiftList.a = z;
        ECVideoBoxForGiftList eCVideoBoxForGiftList2 = (ECVideoBoxForGiftList) aLambdaS165S1100000_40.l1;
        eCVideoBoxForGiftList2.o = aLambdaS165S1100000_40.s0;
        eCVideoBoxForGiftList2.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECVideoBoxForLynx eCVideoBoxForLynx = (ECVideoBoxForLynx) aLambdaS165S1100000_40.l1;
        boolean z = !Intrinsics.areEqual(aLambdaS165S1100000_40.s0, eCVideoBoxForLynx.u);
        if (z) {
            eCVideoBoxForLynx.f9076t = true;
        } else {
            eCVideoBoxForLynx.getClass();
        }
        eCVideoBoxForLynx.a = z;
        ECVideoBoxForLynx eCVideoBoxForLynx2 = (ECVideoBoxForLynx) aLambdaS165S1100000_40.l1;
        eCVideoBoxForLynx2.u = aLambdaS165S1100000_40.s0;
        eCVideoBoxForLynx2.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SimVideoBoxForLynx simVideoBoxForLynx = (SimVideoBoxForLynx) aLambdaS165S1100000_40.l1;
        boolean z = !Intrinsics.areEqual(aLambdaS165S1100000_40.s0, simVideoBoxForLynx.n);
        if (z) {
            simVideoBoxForLynx.f9079m = true;
        } else {
            simVideoBoxForLynx.getClass();
        }
        simVideoBoxForLynx.a = z;
        SimVideoBoxForLynx simVideoBoxForLynx2 = (SimVideoBoxForLynx) aLambdaS165S1100000_40.l1;
        simVideoBoxForLynx2.n = aLambdaS165S1100000_40.s0;
        simVideoBoxForLynx2.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SimVideoBoxForNative simVideoBoxForNative = (SimVideoBoxForNative) aLambdaS165S1100000_40.l1;
        boolean z = !Intrinsics.areEqual(aLambdaS165S1100000_40.s0, simVideoBoxForNative.n);
        if (z) {
            simVideoBoxForNative.f9081m = true;
        }
        simVideoBoxForNative.b = z;
        SimVideoBoxForNative simVideoBoxForNative2 = (SimVideoBoxForNative) aLambdaS165S1100000_40.l1;
        simVideoBoxForNative2.n = aLambdaS165S1100000_40.s0;
        simVideoBoxForNative2.LJIIL(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        String strRelease;
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getFilePath() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file:/");
            sb.append(it.getFilePath());
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = aLambdaS165S1100000_40.s0;
        }
        ECVideoBoxForGift eCVideoBoxForGift = (ECVideoBoxForGift) aLambdaS165S1100000_40.l1;
        boolean z = !Intrinsics.areEqual(strRelease, eCVideoBoxForGift.f9067m);
        if (z) {
            eCVideoBoxForGift.l = true;
        } else {
            eCVideoBoxForGift.getClass();
        }
        eCVideoBoxForGift.a = z;
        ECVideoBoxForGift eCVideoBoxForGift2 = (ECVideoBoxForGift) aLambdaS165S1100000_40.l1;
        eCVideoBoxForGift2.f9067m = strRelease;
        eCVideoBoxForGift2.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        String strRelease;
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getFilePath() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file:/");
            sb.append(it.getFilePath());
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = aLambdaS165S1100000_40.s0;
        }
        DeclarativeVideoPlayBox declarativeVideoPlayBox = (DeclarativeVideoPlayBox) aLambdaS165S1100000_40.l1;
        boolean z = !Intrinsics.areEqual(strRelease, declarativeVideoPlayBox.s);
        if (z) {
            declarativeVideoPlayBox.r = true;
        } else {
            declarativeVideoPlayBox.getClass();
        }
        declarativeVideoPlayBox.b = z;
        DeclarativeVideoPlayBox declarativeVideoPlayBox2 = (DeclarativeVideoPlayBox) aLambdaS165S1100000_40.l1;
        declarativeVideoPlayBox2.s = strRelease;
        declarativeVideoPlayBox2.LJIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        String str = (String) obj;
        if (str != null) {
            TabLandGuideTriggerEventConsumer tabLandGuideTriggerEventConsumer = (TabLandGuideTriggerEventConsumer) aLambdaS165S1100000_40.l1;
            String str2 = aLambdaS165S1100000_40.s0;
            tabLandGuideTriggerEventConsumer.LIZJ("monitor tab click after land,and filter some thing", false);
            if (str.length() != 0 && !Intrinsics.areEqual(str, str2)) {
                String str3 = tabLandGuideTriggerEventConsumer.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tab change to ");
                sb.append(str);
                ALog.i(str3, StringBuilderCache.release(sb));
                Lazy lazy = TabLandGuideStrategy.LIZ;
                TabLandGuideStrategy.LIZIZ = null;
                TabLandGuideStrategy.LJIIIZ().storeString("tab_land_guide_land_from_hot_to_other_key", null);
                IHomePageTabsChangeService iHomePageTabsChangeService = tabLandGuideTriggerEventConsumer.LJ;
                if (iHomePageTabsChangeService != null) {
                    iHomePageTabsChangeService.removeAllHomePageTabsChangeListener();
                }
                tabLandGuideTriggerEventConsumer.LJ = null;
            } else {
                tabLandGuideTriggerEventConsumer.LIZJ("don't need clear back hot tablandguide falg", false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        String strRelease;
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getFilePath() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file:/");
            sb.append(it.getFilePath());
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = aLambdaS165S1100000_40.s0;
        }
        ECVideoBoxForGiftList eCVideoBoxForGiftList = (ECVideoBoxForGiftList) aLambdaS165S1100000_40.l1;
        boolean z = !Intrinsics.areEqual(strRelease, eCVideoBoxForGiftList.o);
        if (z) {
            eCVideoBoxForGiftList.n = true;
        } else {
            eCVideoBoxForGiftList.getClass();
        }
        eCVideoBoxForGiftList.a = z;
        ECVideoBoxForGiftList eCVideoBoxForGiftList2 = (ECVideoBoxForGiftList) aLambdaS165S1100000_40.l1;
        eCVideoBoxForGiftList2.o = strRelease;
        eCVideoBoxForGiftList2.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        String strRelease;
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getFilePath() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file:/");
            sb.append(it.getFilePath());
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = aLambdaS165S1100000_40.s0;
        }
        ECVideoBoxForLynx eCVideoBoxForLynx = (ECVideoBoxForLynx) aLambdaS165S1100000_40.l1;
        boolean z = !Intrinsics.areEqual(strRelease, eCVideoBoxForLynx.u);
        if (z) {
            eCVideoBoxForLynx.f9076t = true;
        } else {
            eCVideoBoxForLynx.getClass();
        }
        eCVideoBoxForLynx.a = z;
        ECVideoBoxForLynx eCVideoBoxForLynx2 = (ECVideoBoxForLynx) aLambdaS165S1100000_40.l1;
        eCVideoBoxForLynx2.u = strRelease;
        eCVideoBoxForLynx2.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        String strRelease;
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getFilePath() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file:/");
            sb.append(it.getFilePath());
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = aLambdaS165S1100000_40.s0;
        }
        SimVideoBoxForLynx simVideoBoxForLynx = (SimVideoBoxForLynx) aLambdaS165S1100000_40.l1;
        boolean z = !Intrinsics.areEqual(strRelease, simVideoBoxForLynx.n);
        if (z) {
            simVideoBoxForLynx.f9079m = true;
        } else {
            simVideoBoxForLynx.getClass();
        }
        simVideoBoxForLynx.a = z;
        SimVideoBoxForLynx simVideoBoxForLynx2 = (SimVideoBoxForLynx) aLambdaS165S1100000_40.l1;
        simVideoBoxForLynx2.n = strRelease;
        simVideoBoxForLynx2.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        String strRelease;
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getFilePath() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file:/");
            sb.append(it.getFilePath());
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = aLambdaS165S1100000_40.s0;
        }
        SimVideoBoxForNative simVideoBoxForNative = (SimVideoBoxForNative) aLambdaS165S1100000_40.l1;
        boolean z = !Intrinsics.areEqual(strRelease, simVideoBoxForNative.n);
        if (z) {
            simVideoBoxForNative.f9081m = true;
        }
        simVideoBoxForNative.b = z;
        SimVideoBoxForNative simVideoBoxForNative2 = (SimVideoBoxForNative) aLambdaS165S1100000_40.l1;
        simVideoBoxForNative2.n = strRelease;
        simVideoBoxForNative2.LJIIL(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        AuthInfoV4Response it = (AuthInfoV4Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS165S1100000_40.l1).invoke(it);
        Lazy<ConcurrentHashMap<String, C19926612r7>> lazy = AuthInfoRequester.LJI;
        String str = aLambdaS165S1100000_40.s0;
        C19926612r7 c19926612r7 = new C19926612r7(str, System.currentTimeMillis(), it);
        if (!c19926612r7.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveAuthInfo fail. requestKey=");
            sb.append(str);
            sb.append(" authInfoV4Response=");
            sb.append(it);
            C535900KtF.LJ("AuthInfoManager", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saveAuthInfo success. requestKey=");
            sb2.append(str);
            sb2.append(" authInfoV4Response=");
            sb2.append(it);
            C535900KtF.LJ("AuthInfoManager", StringBuilderCache.release(sb2));
            AuthInfoRequester.LJI.getValue().put(str, c19926612r7);
            AtomicBoolean atomicBoolean = AuthInfoRequester.LJII;
            if (!atomicBoolean.get()) {
                atomicBoolean.set(true);
                AccountProxyService.userService().addUserChangeListener(AuthInfoRequester.LJIIIIZZ.getValue());
            }
            ThreadUtils.LIZJ(70000L, new Runnable() { // from class: X.12r6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lazy<ConcurrentHashMap<String, C19926612r7>> lazy2 = AuthInfoRequester.LJI;
                    C535900KtF.LJ("AuthInfoManager", "checkAuthInfoValid");
                    for (Map.Entry<String, C19926612r7> entry : AuthInfoRequester.LJI.getValue().entrySet()) {
                        if (entry.getValue().LIZIZ + entry.getValue().LIZJ < System.currentTimeMillis()) {
                            AuthInfoRequester.LJI.getValue().remove(entry.getKey());
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("remove requestKey=");
                            sb3.append(entry.getKey());
                            C535900KtF.LJ("AuthInfoManager", StringBuilderCache.release(sb3));
                        }
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS165S1100000_40 aLambdaS165S1100000_40, Object obj) {
        Disposable disposable;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bufferingTimeOut:");
        sb.append(BufferingMonitor.LIZLLL);
        C13WO.LIZ(StringBuilderCache.release(sb));
        String str = aLambdaS165S1100000_40.s0;
        ABConfig.LIZ.getClass();
        long jLongValue = ((Number) ABConfig.LJIIL.getValue()).longValue() * 1000;
        InterfaceC20134313jW longBlockListener = (InterfaceC20134313jW) aLambdaS165S1100000_40.l1;
        Intrinsics.checkNotNullParameter(longBlockListener, "longBlockListener");
        BufferingMonitor.LIZ += jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis() - BufferingMonitor.LIZIZ;
        long j = BufferingMonitor.LIZ;
        float f = j / jCurrentTimeMillis;
        if (j >= ((Number) ABConfig.LJIILIIL.getValue()).longValue() && f >= ((Number) ABConfig.LJIIJJI.getValue()).floatValue()) {
            String str2 = BufferingMonitor.LJI;
            if (str2 != null && str != null && StringsKt__StringsJVMKt.equals$default(str2, str, false, 2, null)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onBufferingTimeout, but same sourceId, not trigger, blockDuration:");
                sb2.append(jLongValue);
                sb2.append(", totalBlockDuration:");
                sb2.append(BufferingMonitor.LIZ);
                sb2.append(", source_id:");
                sb2.append(str);
                C13WO.LIZ(StringBuilderCache.release(sb2));
                Disposable disposable2 = BufferingMonitor.LJFF;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onBufferingTimeout: blockRate:");
                DecimalFormat decimalFormat = C20134013jT.LIZIZ;
                decimalFormat.setRoundingMode(RoundingMode.FLOOR);
                sb3.append(decimalFormat.format(Float.valueOf(f)));
                sb3.append(", triggered:");
                sb3.append(true);
                sb3.append(", source_id:\t");
                sb3.append(str);
                sb3.append(",total:");
                sb3.append(jCurrentTimeMillis);
                sb3.append(",,blockDuration:");
                sb3.append(BufferingMonitor.LIZ);
                C13WO.LIZ(StringBuilderCache.release(sb3));
                Disposable disposable3 = BufferingMonitor.LJFF;
                if (disposable3 != null) {
                    disposable3.dispose();
                }
                longBlockListener.LJFF(BlockType.BufferingTimeOut, true);
                if (WeakNetAbility.LIZ()) {
                    C13Q2 c13q2LIZ = C13Q2.LIZ();
                    double d = C13Q2.LIZ().LIZ;
                    c13q2LIZ.getClass();
                    C13Q2.LIZIZ(d, 4);
                }
            }
        }
        int i = BufferingMonitor.LIZLLL + 1;
        BufferingMonitor.LIZLLL = i;
        if (i >= 30 && (disposable = BufferingMonitor.LJFF) != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012f  */
    /* JADX WARN: Type inference failed for: r2v10, types: [X.13SJ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$13(kotlin.jvm.internal.ALambdaS165S1100000_40 r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS165S1100000_40.invoke$13(kotlin.jvm.internal.ALambdaS165S1100000_40, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(Aweme aweme, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aweme;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(C20145313lI c20145313lI, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c20145313lI;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(ECVideoBoxForGift eCVideoBoxForGift, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCVideoBoxForGift;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS165S1100000_40(Function1 function1, Function1<? super AuthInfoV4Response, Unit> function12, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.s0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(SimVideoBoxForLynx simVideoBoxForLynx, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = simVideoBoxForLynx;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(SimVideoBoxForNative simVideoBoxForNative, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = simVideoBoxForNative;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(TabLandGuideTriggerEventConsumer tabLandGuideTriggerEventConsumer, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = tabLandGuideTriggerEventConsumer;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S1100000_40(DeclarativeVideoPlayBox declarativeVideoPlayBox, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = declarativeVideoPlayBox;
        this.s0 = str;
    }
}

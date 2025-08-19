package com.bytedance.bdp.app.miniapp.reader.domain.compose;

import X.AbstractC2222311Bre;
import X.AbstractC2222631BsA;
import X.AbstractC2222941Bsf;
import X.C0JSL;
import X.C1919130zvo;
import X.C2222321Brf;
import X.C2222491Brw;
import X.C2222501Brx;
import X.C2222511Bry;
import X.C2222641BsB;
import X.C2222651BsC;
import X.C2222661BsD;
import X.C2222751BsM;
import X.C2222801BsR;
import X.C2222881BsZ;
import X.C2222911Bsc;
import X.C2223141Bsz;
import X.InterfaceC2222531Bs0;
import X.InterfaceC2222581Bs5;
import X.InterfaceC2222961Bsh;
import X.InterfaceC2222981Bsj;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.bdp.app.miniapp.reader.ReaderEventListener;
import com.bytedance.bdp.app.miniapp.reader.domain.compose.PageFactory;
import com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter;
import com.bytedance.bdp.app.miniapp.reader.domain.storage.IDataStorage;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderSettingsHelper;
import com.bytedance.bdp.app.miniapp.reader.ui.page.v2.LoadingReaderPage;
import com.bytedance.bdp.app.miniapp.reader.util.PerformanceMonitor;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.ad.callback.BdpGetFlowAdResult;
import com.tt.miniapp.ad.model.AbsFlowAdResult;
import com.tt.miniapp.ad.service.BdpFlowAdService;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.reader.BdpReader;
import com.tt.miniapp.reader.model.custom_view.general.GeneralElement;
import com.tt.miniapp.reader.model.custom_view.page.ChapterRepeatPageElement;
import com.tt.miniapp.reader.model.custom_view.page.PageElement;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS104S1300000_47;
import kotlin.jvm.internal.ALambdaS127S1200000_47;
import kotlin.jvm.internal.ALambdaS164S0400000_47;
import kotlin.jvm.internal.ALambdaS221S1100000_47;
import kotlin.jvm.internal.ALambdaS269S0300000_47;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class PageFactory implements InterfaceC2222581Bs5 {
    public static final /* synthetic */ int LJJIFFI = 0;
    public final BdpAppContext LIZ;
    public final IDataStorage LIZIZ;
    public C2223141Bsz LIZJ;
    public Composer LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public Integer LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public InterfaceC2222961Bsh LJIIJ;
    public final List<PageElement> LJIIJJI;
    public final List<GeneralElement> LJIIL;
    public final ConcurrentHashMap<String, AbstractC2222941Bsf<View>> LJIILIIL;
    public final ConcurrentHashMap<String, AbstractC2222941Bsf<AbsFlowAdResult>> LJIILJJIL;
    public long LJIILL;
    public boolean LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public final ConcurrentHashMap<String, Integer> LJIJI;
    public final ConcurrentHashMap<String, List<AbstractC2222311Bre>> LJIJJ;
    public final ArrayDeque<String> LJIJJLI;
    public final ConcurrentHashMap<String, Integer> LJIL;
    public final ConcurrentHashMap<String, Integer> LJJ;
    public final Lazy LJJI;

    @Override // X.InterfaceC2222581Bs5
    public final C2223141Bsz LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2222581Bs5
    public final Rect LJ() {
        return (Rect) this.LJJI.getValue();
    }

    public final void LJIIZILJ() {
        Composer composer = this.LIZLLL;
        if (composer != null) {
            ((ConcurrentLinkedQueue) composer.LJ).clear();
            Integer num = composer.LIZLLL;
            if (num != null) {
                BdpPool.cancelTask(num.intValue());
            }
            composer.LIZLLL = null;
            composer.LIZJ = false;
        }
        InterfaceC2222961Bsh interfaceC2222961Bsh = this.LJIIJ;
        if (interfaceC2222961Bsh != null) {
            interfaceC2222961Bsh.LIZIZ(null, "onPagePause", null);
        } else {
            BdpLogger.e("PageFactory", "pageFactoryEventlistener is null, onPagePause event fail");
        }
        C2222751BsM.LIZ.clear();
        this.LJIL.clear();
        this.LJJ.clear();
        Iterator<Map.Entry<String, List<AbstractC2222311Bre>>> it = this.LJIJJ.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                ((AbstractC2222311Bre) it2.next()).LJIIIZ();
            }
        }
        this.LJIJJ.clear();
        this.LJIJJLI.clear();
    }

    public final C2222881BsZ LJIIJJI(String contentId) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        String str = this.LJ;
        if (str == null) {
            return null;
        }
        IDataStorage iDataStorage = this.LIZIZ;
        Intrinsics.checkNotNull(str);
        return iDataStorage.getNextChapterMetaById(str, contentId);
    }

    public final C2222881BsZ LJIILIIL(String contentId) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        String str = this.LJ;
        if (str == null) {
            return null;
        }
        IDataStorage iDataStorage = this.LIZIZ;
        Intrinsics.checkNotNull(str);
        return iDataStorage.getPreviousChapterMetaById(str, contentId);
    }

    public final int LJIILL(String contentId) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Integer num = this.LJIL.get(contentId);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public final boolean LJIJJLI(C2223141Bsz config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, this.LIZJ)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLayoutConfig: width=");
        sb.append(config.LIZ);
        sb.append(", height=");
        sb.append(config.LIZIZ);
        BdpLogger.i("ReaderSize", StringBuilderCache.release(sb));
        BdpLogger.i("PageFactory", "onInvalidate, reason: layoutConfig changed");
        LJIIZILJ();
        this.LIZJ = config;
        this.LIZLLL = new Composer(this.LIZ, config);
        return true;
    }

    public final void LJIJ(int i, String contentId) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        this.LJIL.put(contentId, Integer.valueOf(i));
    }

    public final int LJIILLIIL(int i, String str) {
        ConcurrentHashMap<String, Integer> concurrentHashMap = this.LJJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(i);
        Integer num = concurrentHashMap.get(StringBuilderCache.release(sb));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public PageFactory(BdpAppContext appContext, ReaderDataStorageService dataStorage) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(dataStorage, "dataStorage");
        this.LIZ = appContext;
        this.LIZIZ = dataStorage;
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new ArrayList();
        this.LJIILIIL = new ConcurrentHashMap<>();
        this.LJIILJJIL = new ConcurrentHashMap<>();
        this.LJIILL = 40000L;
        this.LJIJI = new ConcurrentHashMap<>();
        this.LJIJJ = new ConcurrentHashMap<>();
        this.LJIJJLI = new ArrayDeque<>();
        this.LJIL = new ConcurrentHashMap<>();
        this.LJJ = new ConcurrentHashMap<>();
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 37));
    }

    public final synchronized boolean LJIL(String reason, Function1<? super C2223141Bsz, C2223141Bsz> callback) {
        boolean zLJIJJLI;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2223141Bsz c2223141BszInvoke = callback.invoke(this.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLayoutConfig, reason: ");
        sb.append(reason);
        sb.append(", newConfig=");
        sb.append(c2223141BszInvoke);
        zLJIJJLI = false;
        BdpLogger.i("PageFactory", StringBuilderCache.release(sb));
        if (c2223141BszInvoke != null) {
            zLJIJJLI = LJIJJLI(c2223141BszInvoke);
        }
        return zLJIJJLI;
    }

    public final void LJI(String chapterId, C1919130zvo options, InterfaceC2222981Bsj listener) {
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BdpPool.postLogicQuickly(new ALambdaS104S1300000_47(chapterId, this, listener, options, 0));
    }

    public final void LJIJI(int i, int i2, String str) {
        Integer numValueOf = Integer.valueOf(i2);
        ConcurrentHashMap<String, Integer> concurrentHashMap = this.LJJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(i);
        concurrentHashMap.put(StringBuilderCache.release(sb), numValueOf);
    }

    @Override // X.InterfaceC2222581Bs5
    public final List<AbstractC2222311Bre> LIZ(Context context, boolean z, final InterfaceC2222531Bs0 listener) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getInitialReaderPage: initialContentId: ");
        sb.append(this.LJI);
        sb.append(", initialOpenAtOffset: ");
        sb.append(this.LJII);
        BdpLogger.i("PageFactory", StringBuilderCache.release(sb));
        if (this.LIZJ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (this.LJI != null && (!StringsKt__StringsKt.isBlank(r0)) && this.LJII != null) {
            String str = this.LJI;
            Intrinsics.checkNotNull(str);
            LJIJ(0, str);
            String str2 = this.LJI;
            Intrinsics.checkNotNull(str2);
            C2222501Brx c2222501BrxLIZ = C2222751BsM.LIZ(str2);
            if (c2222501BrxLIZ != null) {
                Iterator<T> it = c2222501BrxLIZ.LIZIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        IntRange intRange = ((C2222511Bry) next).LIZIZ;
                        Integer num = this.LJII;
                        Intrinsics.checkNotNull(num);
                        if (intRange.contains(num.intValue())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C2222511Bry c2222511Bry = (C2222511Bry) next;
                if (c2222511Bry == null && (c2222511Bry = (C2222511Bry) CollectionsKt___CollectionsKt.lastOrNull((List) c2222501BrxLIZ.LIZIZ)) == null) {
                    BdpLogger.e("PageFactory", "getInitialReaderPage: composedPage is null");
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                LJIJI(c2222511Bry.LJ, 0, c2222501BrxLIZ.LIZ.LIZ);
                InterfaceC2222961Bsh interfaceC2222961Bsh = this.LJIIJ;
                if (interfaceC2222961Bsh != null) {
                    interfaceC2222961Bsh.LIZLLL(c2222501BrxLIZ, c2222511Bry);
                }
                return LJII(context, c2222501BrxLIZ, c2222511Bry, z, listener, true);
            }
            this.LJIIIZ = true;
            String str3 = this.LJI;
            Intrinsics.checkNotNull(str3);
            Integer num2 = this.LJII;
            Intrinsics.checkNotNull(num2);
            LJI(str3, new C1919130zvo(num2, 2), new InterfaceC2222981Bsj() { // from class: X.1BsO
                @Override // X.InterfaceC2222981Bsj
                public final C2222991Bsk LIZJ(InterfaceC2222981Bsj interfaceC2222981Bsj) {
                    return C2223041Bsp.LIZ(this, interfaceC2222981Bsj);
                }

                @Override // X.InterfaceC2222981Bsj
                public final void onFailed(int i) {
                    this.LIZIZ.LJIIIZ = false;
                    if (i == 2) {
                        BdpLogger.e("PageFactory", "getInitialReaderPage: invalid chapterId");
                        Lazy<PerformanceMonitor> lazy = PerformanceMonitor.LJ;
                        PerformanceMonitor performanceMonitorLIZ = C0JSL.LIZ();
                        String str4 = this.LIZIZ.LJI;
                        Intrinsics.checkNotNull(str4);
                        performanceMonitorLIZ.LIZJ(str4);
                        InterfaceC2222531Bs0 interfaceC2222531Bs0 = listener;
                        String str5 = this.LIZIZ.LJI;
                        Intrinsics.checkNotNull(str5);
                        interfaceC2222531Bs0.LJII(str5, MiPushMessage.KEY_CONTENT, ReaderEventListener.ViewState.WaitingForContentDetail, null, null, null, false, null, null, null);
                    }
                }

                @Override // X.InterfaceC2222981Bsj
                public final void LIZIZ(C2222501Brx composedResult, boolean z2) {
                    int lastIndex;
                    Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                    if (z2 && (!composedResult.LIZIZ.isEmpty())) {
                        PageFactory pageFactory = this.LIZIZ;
                        C2222511Bry c2222511Bry2 = (C2222511Bry) CollectionsKt___CollectionsKt.lastOrNull((List) composedResult.LIZIZ);
                        if (c2222511Bry2 != null) {
                            lastIndex = c2222511Bry2.LJ;
                        } else {
                            lastIndex = CollectionsKt__CollectionsKt.getLastIndex(composedResult.LIZIZ);
                        }
                        pageFactory.LJIIIIZZ = lastIndex;
                        InterfaceC2222961Bsh interfaceC2222961Bsh2 = this.LIZIZ.LJIIJ;
                        if (interfaceC2222961Bsh2 != null) {
                            interfaceC2222961Bsh2.LIZLLL(composedResult, (C2222511Bry) CollectionsKt___CollectionsKt.last((List) composedResult.LIZIZ));
                        }
                    }
                    PageFactory pageFactory2 = this.LIZIZ;
                    pageFactory2.LJIIIZ = false;
                    InterfaceC2222961Bsh interfaceC2222961Bsh3 = pageFactory2.LJIIJ;
                    if (interfaceC2222961Bsh3 != null) {
                        interfaceC2222961Bsh3.LIZ(composedResult.LIZ.LIZ);
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                    BdpLogger.e("PageFactory", "pageFactoryEventlistener is null");
                }

                @Override // X.InterfaceC2222981Bsj
                public final void LIZ(int i, int i2, C2222501Brx composedResult) {
                    Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                    Lazy<PerformanceMonitor> lazy = PerformanceMonitor.LJ;
                    PerformanceMonitor performanceMonitorLIZ = C0JSL.LIZ();
                    String str4 = this.LIZIZ.LJI;
                    Intrinsics.checkNotNull(str4);
                    performanceMonitorLIZ.LIZIZ(str4);
                    this.LIZIZ.LJIIIIZZ = i2;
                    if (CollectionsKt__CollectionsKt.listOf((Object[]) new Chapter.LockState[]{Chapter.LockState.LOCKED, Chapter.LockState.UNKNOWN}).contains(composedResult.LIZ.LJ)) {
                        this.LIZIZ.LJIIIZ = false;
                    }
                    InterfaceC2222961Bsh interfaceC2222961Bsh2 = this.LIZIZ.LJIIJ;
                    if (interfaceC2222961Bsh2 != null) {
                        C2222511Bry c2222511Bry2 = (C2222511Bry) CollectionsKt___CollectionsKt.getOrNull(composedResult.LIZIZ, i2);
                        if (c2222511Bry2 == null) {
                            c2222511Bry2 = (C2222511Bry) CollectionsKt___CollectionsKt.last((List) composedResult.LIZIZ);
                        }
                        interfaceC2222961Bsh2.LIZLLL(composedResult, c2222511Bry2);
                    }
                    InterfaceC2222961Bsh interfaceC2222961Bsh3 = this.LIZIZ.LJIIJ;
                    if (interfaceC2222961Bsh3 != null) {
                        interfaceC2222961Bsh3.LIZ(composedResult.LIZ.LIZ);
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                    BdpLogger.e("PageFactory", "pageFactoryEventlistener is null");
                }
            });
            String str4 = this.LJI;
            Intrinsics.checkNotNull(str4);
            C2222651BsC c2222651BsC = C2222651BsC.LIZIZ;
            C2223141Bsz c2223141Bsz = this.LIZJ;
            Intrinsics.checkNotNull(c2223141Bsz);
            return CollectionsKt__CollectionsJVMKt.listOf(new LoadingReaderPage(context, str4, c2222651BsC, c2223141Bsz, z, listener));
        }
        BdpLogger.e("PageFactory", "getInitialReaderPage: initialChapterId or initialOpenAtOffset is null");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIIJ(Context context, PageElement pageElement, String str) {
        String strOptString;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageElement, "pageElement");
        final UUID uuid = UUID.randomUUID();
        int i = C2222491Brw.LIZ[pageElement.getContentType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    String lynxName = pageElement.getViewParam().optString("lynxName");
                    if (lynxName != null && !StringsKt__StringsKt.isBlank(lynxName)) {
                        if (this.LJIILIIL.get(pageElement.getElementId()) == null) {
                            ConcurrentHashMap<String, AbstractC2222941Bsf<View>> concurrentHashMap = this.LJIILIIL;
                            String elementId = pageElement.getElementId();
                            Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
                            concurrentHashMap.put(elementId, new AbstractC2222941Bsf<T>(uuid) { // from class: X.1Bsg
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(uuid, null);
                                    Intrinsics.checkNotNullParameter(uuid, "uuid");
                                }
                            });
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (this.LJ != null && (!StringsKt__StringsKt.isBlank(r0))) {
                                String str2 = this.LJ;
                                Intrinsics.checkNotNull(str2);
                                linkedHashMap.put("bookId", str2);
                            }
                            if (str != null) {
                                linkedHashMap.put("contentId", str);
                            }
                            linkedHashMap.put("pageElement", pageElement.getRaw());
                            C2223141Bsz c2223141Bsz = this.LIZJ;
                            if (c2223141Bsz != null) {
                                Intrinsics.checkNotNull(c2223141Bsz);
                                linkedHashMap.put("renderConfig", c2223141Bsz.LJIILJJIL);
                            }
                            Intrinsics.checkNotNullExpressionValue(lynxName, "lynxName");
                            LJIIIZ(context, uuid, lynxName, linkedHashMap, MapsKt__MapsKt.emptyMap(), new ALambdaS269S0300000_47(this, pageElement, uuid, 5), new ALambdaS572S0200000_47(this, pageElement, 10));
                            return true;
                        }
                        return false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("generatePageElementView failed, lynxName is empty, conditionId=");
                    sb.append(pageElement.getConditionId());
                    BdpLogger.e("PageFactory", StringBuilderCache.release(sb));
                    return false;
                }
                return false;
            }
            if (this.LJIILIIL.get(pageElement.getElementId()) == null) {
                ConcurrentHashMap<String, AbstractC2222941Bsf<View>> concurrentHashMap2 = this.LJIILIIL;
                String elementId2 = pageElement.getElementId();
                Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
                concurrentHashMap2.put(elementId2, new AbstractC2222941Bsf<T>(uuid) { // from class: X.1Bsg
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(uuid, null);
                        Intrinsics.checkNotNullParameter(uuid, "uuid");
                    }
                });
                BdpPool.postLogic(10L, new ALambdaS526S0200000_1(context, (Context) new ALambdaS269S0300000_47(this, pageElement, uuid, 4), (Function1<? super View, Unit>) 8));
                return true;
            }
            return false;
        }
        Integer numRemove = this.LJIJI.remove(pageElement.getElementId());
        if (numRemove != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cancel preloadWhenEnter task, taskId=");
            sb2.append(numRemove.intValue());
            BdpLogger.i("PageFactory", StringBuilderCache.release(sb2));
            BdpPool.cancelTask(numRemove.intValue());
        }
        try {
            JSONObject jSONObjectOptJSONObject = pageElement.getViewParam().optJSONObject("adParam");
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("unitId")) != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                if ((this.LJIJ + this.LJIILL) - this.LJIIZILJ > System.currentTimeMillis()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("generate flowAd pageElementView failed, should be insert after ");
                    sb3.append(this.LJIJ);
                    sb3.append(" + ");
                    sb3.append(this.LJIILL);
                    sb3.append(" - ");
                    sb3.append(this.LJIIZILJ);
                    sb3.append(" = ");
                    sb3.append((this.LJIJ + this.LJIILL) - this.LJIIZILJ);
                    sb3.append(", but current time is ");
                    sb3.append(System.currentTimeMillis());
                    BdpLogger.e("PageFactory", StringBuilderCache.release(sb3));
                    return false;
                }
                if (this.LJIILJJIL.get(strOptString) == null) {
                    ConcurrentHashMap<String, AbstractC2222941Bsf<AbsFlowAdResult>> concurrentHashMap3 = this.LJIILJJIL;
                    Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
                    concurrentHashMap3.put(strOptString, new AbstractC2222941Bsf<T>(uuid) { // from class: X.1Bsg
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(uuid, null);
                            Intrinsics.checkNotNullParameter(uuid, "uuid");
                        }
                    });
                    LJIIIIZZ(context, uuid, strOptString, pageElement, new ALambdaS127S1200000_47(strOptString, this, uuid, 0), new ALambdaS221S1100000_47(this, strOptString, 6));
                    return true;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("flowAd view for adUnitId=");
                sb4.append(strOptString);
                sb4.append(" has generated before");
                BdpLogger.i("PageFactory", StringBuilderCache.release(sb4));
                return false;
            }
            InterfaceC2222961Bsh interfaceC2222961Bsh = this.LJIIJ;
            if (interfaceC2222961Bsh != null) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("generate flowAd pageElementView failed, adUnitId is empty, conditionId=");
                sb5.append(pageElement.getConditionId());
                interfaceC2222961Bsh.LIZJ(pageElement, 2, StringBuilderCache.release(sb5));
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("generate flowAd pageElementView failed, adUnitId is empty, conditionId=");
            sb6.append(pageElement.getConditionId());
            BdpLogger.e("PageFactory", StringBuilderCache.release(sb6));
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.dom.com28.PageFactory", "generatePageElementView", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("generate flowAd pageElementView failed, e=");
            sb7.append(e);
            BdpLogger.e("PageFactory", StringBuilderCache.release(sb7));
            return false;
        }
    }

    public final C2222911Bsc LJIIL(int i, int i2, int i3, int i4, String str) {
        C2222501Brx c2222501BrxLIZ = C2222751BsM.LIZ(str);
        if (c2222501BrxLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getNextXComposedPageOrCompose: currentPageIndex=");
            sb.append(i);
            sb.append(", x=");
            sb.append(i2);
            sb.append(", currentChapterLastIndex=");
            sb.append(CollectionsKt__CollectionsKt.getLastIndex(c2222501BrxLIZ.LIZIZ));
            sb.append(", relatedContentIndex=");
            sb.append(i3);
            sb.append(", relatedPageIndex=");
            sb.append(i4);
            BdpLogger.d("PageFactory", StringBuilderCache.release(sb));
            int i5 = i + i2;
            if (i5 <= CollectionsKt__CollectionsKt.getLastIndex(c2222501BrxLIZ.LIZIZ)) {
                return new C2222911Bsc(c2222501BrxLIZ, c2222501BrxLIZ.LIZIZ.get(i5), i3, i2 + i4);
            }
            C2222881BsZ c2222881BsZLJIIJJI = LJIIJJI(str);
            if (c2222881BsZLJIIJJI != null) {
                return LJIIL(0, (i2 - (CollectionsKt__CollectionsKt.getLastIndex(c2222501BrxLIZ.LIZIZ) - i)) - 1, i3 + 1, i4 + (CollectionsKt__CollectionsKt.getLastIndex(c2222501BrxLIZ.LIZIZ) - i) + 1, c2222881BsZLJIIJJI.LIZ);
            }
            BdpLogger.d("PageFactory", "getNextXComposedPageOrCompose: nextContentMeta is null");
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getNextXComposedPageOrCompose: composedChapter is null, start compose for ");
        sb2.append(str);
        BdpLogger.d("PageFactory", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("setRelatedContentIndex nextX: ");
        sb3.append(str);
        sb3.append(", ");
        sb3.append(i3);
        BdpLogger.d("PageFactory", StringBuilderCache.release(sb3));
        LJIJ(i3, str);
        LJI(str, new C1919130zvo((Integer) null, 3), InterfaceC2222981Bsj.LIZ);
        return null;
    }

    public final C2222911Bsc LJIILJJIL(int i, int i2, int i3, int i4, String str) {
        C2222501Brx c2222501BrxLIZ = C2222751BsM.LIZ(str);
        if (c2222501BrxLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPreviousComposedPageOrCompose: currentPageIndex=");
            sb.append(i);
            sb.append(", x=");
            sb.append(i2);
            sb.append(", relatedContentIndex=");
            sb.append(i3);
            sb.append(", relatedPageIndex=");
            sb.append(i4);
            BdpLogger.d("PageFactory", StringBuilderCache.release(sb));
            int i5 = i - i2;
            if (i5 >= 0) {
                return new C2222911Bsc(c2222501BrxLIZ, c2222501BrxLIZ.LIZIZ.get(i5), i3, i4 - i2);
            }
            C2222881BsZ c2222881BsZLJIILIIL = LJIILIIL(str);
            if (c2222881BsZLJIILIIL != null) {
                C2222501Brx c2222501BrxLIZ2 = C2222751BsM.LIZ(c2222881BsZLJIILIIL.LIZ);
                if (c2222501BrxLIZ2 != null) {
                    return LJIILJJIL(CollectionsKt__CollectionsKt.getLastIndex(c2222501BrxLIZ2.LIZIZ), (i2 - i) - 1, i3 - 1, (i4 - i) - 1, c2222881BsZLJIILIIL.LIZ);
                }
                BdpLogger.d("PageFactory", "getPreviousComposedPageOrCompose: previous composedChapter is null");
                LJI(c2222881BsZLJIILIIL.LIZ, new C1919130zvo((Integer) null, 3), InterfaceC2222981Bsj.LIZ);
                return null;
            }
            BdpLogger.d("PageFactory", "getPreviousComposedPageOrCompose: previousContentMeta is null");
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getPreviousComposedPageOrCompose: composedChapter is null, start compose for ");
        sb2.append(str);
        BdpLogger.d("PageFactory", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("setRelatedContentIndex previousX: ");
        sb3.append(str);
        sb3.append(", ");
        sb3.append(i3);
        BdpLogger.d("PageFactory", StringBuilderCache.release(sb3));
        LJIJ(i3, str);
        LJI(str, new C1919130zvo((Integer) null, 3), InterfaceC2222981Bsj.LIZ);
        return null;
    }

    public final void LJIIIIZZ(Context context, final UUID uuid, String adUnitId, final PageElement pageElement, final Function1<? super AbsFlowAdResult, Unit> onResult, final Function0<Unit> onFail) {
        Map<String, String> mapEmptyMap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(pageElement, "pageElement");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        String str = this.LJ;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            mapEmptyMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bookId", str));
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generateFlowAdView, adUnitId=");
        sb.append(adUnitId);
        sb.append(", mpParams=");
        sb.append(mapEmptyMap);
        BdpLogger.d("PageFactory", StringBuilderCache.release(sb));
        ((BdpFlowAdService) BdpManager.getInst().getService(BdpFlowAdService.class)).getFlowAd(this.LIZ, adUnitId, mapEmptyMap, "reader", new BdpGetFlowAdResult() { // from class: X.1BsU
            @Override // com.tt.miniapp.ad.callback.BdpGetFlowAdResult
            public final void onSuccess(AbsFlowAdResult res) {
                Intrinsics.checkNotNullParameter(res, "res");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("flowAd view for conditionId=");
                sb2.append(pageElement.getConditionId());
                sb2.append(" generated");
                BdpLogger.i("PageFactory", StringBuilderCache.release(sb2));
                onResult.invoke(res);
            }

            @Override // com.tt.miniapp.ad.callback.BdpGetFlowAdResult
            public void onEvent(String event, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(event, "event");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("flowAd view for conditionId=");
                sb2.append(pageElement.getConditionId());
                sb2.append(" event, event=");
                sb2.append(event);
                sb2.append(", params=");
                sb2.append(jSONObject);
                BdpLogger.i("PageFactory", StringBuilderCache.release(sb2));
                InterfaceC2222961Bsh interfaceC2222961Bsh = this.LJIIJ;
                if (interfaceC2222961Bsh != null) {
                    interfaceC2222961Bsh.LIZIZ(uuid, event, jSONObject);
                } else {
                    BdpLogger.e("PageFactory", "pageFactoryEventListener is null, send flowAd event fail");
                }
            }

            @Override // com.tt.miniapp.ad.callback.BdpGetFlowAdResult
            public final void onFail(Integer num, String str2) {
                InterfaceC2222961Bsh interfaceC2222961Bsh = this.LJIIJ;
                if (interfaceC2222961Bsh != null) {
                    interfaceC2222961Bsh.LIZJ(pageElement, num, str2);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("flowAd view for conditionId=");
                sb2.append(pageElement.getConditionId());
                sb2.append(" generate failed, errorCode=");
                sb2.append(num);
                sb2.append(", errorMsg=");
                sb2.append(str2);
                BdpLogger.e("PageFactory", StringBuilderCache.release(sb2));
                onFail.invoke();
            }
        });
    }

    @Override // X.InterfaceC2222581Bs5
    public final List<AbstractC2222311Bre> LIZJ(Context context, String currentContentId, C2222321Brf currentIndexOfContent, boolean z, final InterfaceC2222531Bs0 listener, boolean z2) throws JSONException {
        C2222511Bry c2222511Bry;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentContentId, "currentContentId");
        Intrinsics.checkNotNullParameter(currentIndexOfContent, "currentIndexOfContent");
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPreviousReaderPages: currentContentId=");
        sb.append(currentContentId);
        sb.append(", currentIndexOfContent=");
        sb.append(currentIndexOfContent);
        sb.append(", index=");
        sb.append(currentIndexOfContent.LIZIZ);
        sb.append(", isVertical=");
        sb.append(z);
        BdpLogger.i("PageFactory", StringBuilderCache.release(sb));
        if (this.LIZJ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        C2222501Brx c2222501BrxLIZ = C2222751BsM.LIZ(currentContentId);
        if (c2222501BrxLIZ != null) {
            if (currentIndexOfContent.LIZIZ > 0 && (!c2222501BrxLIZ.LIZIZ.isEmpty())) {
                List<C2222511Bry> list = c2222501BrxLIZ.LIZIZ;
                int i = currentIndexOfContent.LIZIZ - 1;
                if (i >= 0 && i < list.size()) {
                    c2222511Bry = list.get(i);
                } else {
                    c2222511Bry = (C2222511Bry) CollectionsKt___CollectionsKt.last((List) c2222501BrxLIZ.LIZIZ);
                }
                C2222511Bry c2222511Bry2 = c2222511Bry;
                String str = c2222501BrxLIZ.LIZ.LIZ;
                LJIJI(c2222511Bry2.LJ, LJIILLIIL(currentIndexOfContent.LIZIZ, str) - 1, str);
                BdpPool.postLogicQuickly(new ALambdaS164S0400000_47(this, c2222501BrxLIZ, c2222511Bry2, context, 6));
                return LJII(context, c2222501BrxLIZ, c2222511Bry2, z, listener, z2);
            }
            final C2222881BsZ c2222881BsZLJIILIIL = LJIILIIL(currentContentId);
            if (c2222881BsZLJIILIIL != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setRelatedContentIndex: ");
                sb2.append(c2222881BsZLJIILIIL.LIZ);
                sb2.append(", ");
                sb2.append(LJIILL(c2222501BrxLIZ.LIZ.LIZ) - 1);
                BdpLogger.d("PageFactory", StringBuilderCache.release(sb2));
                LJIJ(LJIILL(c2222501BrxLIZ.LIZ.LIZ) - 1, c2222881BsZLJIILIIL.LIZ);
                C2222501Brx c2222501BrxLIZ2 = C2222751BsM.LIZ(c2222881BsZLJIILIIL.LIZ);
                if (c2222501BrxLIZ2 != null) {
                    C2222511Bry c2222511Bry3 = (C2222511Bry) CollectionsKt___CollectionsKt.lastOrNull((List) c2222501BrxLIZ2.LIZIZ);
                    if (c2222511Bry3 != null) {
                        LJIJI(c2222511Bry3.LJ, LJIILLIIL(currentIndexOfContent.LIZIZ, c2222501BrxLIZ.LIZ.LIZ) - 1, c2222501BrxLIZ2.LIZ.LIZ);
                        BdpPool.postLogicQuickly(new ALambdaS164S0400000_47(this, c2222501BrxLIZ2, c2222511Bry3, context, 6));
                        Lazy<PerformanceMonitor> lazy = PerformanceMonitor.LJ;
                        C0JSL.LIZ().LJ(c2222501BrxLIZ2.LIZ.LIZ, c2222511Bry3.LIZIZ);
                        List<AbstractC2222311Bre> listLJII = LJII(context, c2222501BrxLIZ2, c2222511Bry3, z, listener, z2);
                        C0JSL.LIZ().LIZLLL(c2222501BrxLIZ2.LIZ.LIZ);
                        C2222801BsR c2222801BsRLJFF = C0JSL.LIZ().LJFF(c2222501BrxLIZ2.LIZ.LIZ, false);
                        Chapter chapter = c2222501BrxLIZ2.LIZ;
                        listener.LJII(chapter.LIZ, MiPushMessage.KEY_CONTENT, ReaderEventListener.ViewState.Normal, chapter.LIZLLL.LIZIZ, null, c2222801BsRLJFF, false, chapter.LJ, chapter.LIZIZ, Integer.valueOf(chapter.LIZJ.length()));
                        return listLJII;
                    }
                    BdpLogger.e("PageFactory", "getInitialReaderPage: composedPage is null");
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                LJI(c2222881BsZLJIILIIL.LIZ, new C1919130zvo((Integer) null, 3), new InterfaceC2222981Bsj() { // from class: X.1BsQ
                    @Override // X.InterfaceC2222981Bsj
                    public final C2222991Bsk LIZJ(InterfaceC2222981Bsj interfaceC2222981Bsj) {
                        return C2223041Bsp.LIZ(this, interfaceC2222981Bsj);
                    }

                    @Override // X.InterfaceC2222981Bsj
                    public final void onFailed(int i2) {
                        if (i2 == 2) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("getPreviousReaderPages, contentId=");
                            sb3.append(c2222881BsZLJIILIIL.LIZ);
                            sb3.append(": invalid chapterId");
                            BdpLogger.e("PageFactory", StringBuilderCache.release(sb3));
                            Lazy<PerformanceMonitor> lazy2 = PerformanceMonitor.LJ;
                            C0JSL.LIZ().LIZJ(c2222881BsZLJIILIIL.LIZ);
                            listener.LJII(c2222881BsZLJIILIIL.LIZ, MiPushMessage.KEY_CONTENT, ReaderEventListener.ViewState.WaitingForContentDetail, null, null, null, false, null, null, null);
                        }
                    }

                    @Override // X.InterfaceC2222981Bsj
                    public final void LIZIZ(C2222501Brx composedResult, boolean z3) {
                        Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                        Lazy<PerformanceMonitor> lazy2 = PerformanceMonitor.LJ;
                        C0JSL.LIZ().LIZIZ(c2222881BsZLJIILIIL.LIZ);
                        InterfaceC2222961Bsh interfaceC2222961Bsh = this.LJIIJ;
                        if (interfaceC2222961Bsh != null) {
                            interfaceC2222961Bsh.LIZ(composedResult.LIZ.LIZ);
                            if (Unit.INSTANCE != null) {
                                return;
                            }
                        }
                        BdpLogger.e("PageFactory", "pageFactoryEventlistener is null");
                    }

                    @Override // X.InterfaceC2222981Bsj
                    public final void LIZ(int i2, int i3, C2222501Brx composedResult) {
                        Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                    }
                });
                String str2 = c2222881BsZLJIILIIL.LIZ;
                C2222661BsD c2222661BsD = C2222661BsD.LIZIZ;
                C2223141Bsz c2223141Bsz = this.LIZJ;
                Intrinsics.checkNotNull(c2223141Bsz);
                return CollectionsKt__CollectionsJVMKt.listOf(new LoadingReaderPage(context, str2, c2222661BsD, c2223141Bsz, z, listener));
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        LJI(currentContentId, new C1919130zvo((Integer) null, 3), new InterfaceC2222981Bsj() { // from class: X.1Bso
            @Override // X.InterfaceC2222981Bsj
            public final void LIZIZ(C2222501Brx composedResult, boolean z3) {
                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
            }

            @Override // X.InterfaceC2222981Bsj
            public final void onFailed(int i2) {
            }

            @Override // X.InterfaceC2222981Bsj
            public final C2222991Bsk LIZJ(InterfaceC2222981Bsj interfaceC2222981Bsj) {
                return C2223041Bsp.LIZ(this, interfaceC2222981Bsj);
            }

            @Override // X.InterfaceC2222981Bsj
            public final void LIZ(int i2, int i3, C2222501Brx composedResult) {
                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
            }
        });
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC2222581Bs5
    public final List<AbstractC2222311Bre> LIZLLL(Context context, String currentContentId, C2222321Brf currentIndexOfContent, boolean z, final InterfaceC2222531Bs0 listener, boolean z2) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentContentId, "currentContentId");
        Intrinsics.checkNotNullParameter(currentIndexOfContent, "currentIndexOfContent");
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getNextReaderPages: currentContentId=");
        sb.append(currentContentId);
        sb.append(", currentIndexOfContent=");
        sb.append(currentIndexOfContent);
        sb.append(", index=");
        sb.append(currentIndexOfContent.LIZIZ);
        sb.append(", isVertical=");
        sb.append(z);
        BdpLogger.i("PageFactory", StringBuilderCache.release(sb));
        if (this.LIZJ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        C2222501Brx c2222501BrxLIZ = C2222751BsM.LIZ(currentContentId);
        if (c2222501BrxLIZ != null) {
            if (currentIndexOfContent.LIZIZ < CollectionsKt__CollectionsKt.getLastIndex(c2222501BrxLIZ.LIZIZ)) {
                C2222511Bry c2222511Bry = c2222501BrxLIZ.LIZIZ.get(currentIndexOfContent.LIZIZ + 1);
                if (c2222501BrxLIZ.LIZ.LJ == Chapter.LockState.FREE_WORDS_LOCK && c2222511Bry.LIZIZ.getFirst() > c2222501BrxLIZ.LIZ.LJFF) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getNextReaderPages: free words lock, nextComposedPage range start=");
                    sb2.append(c2222511Bry.LIZIZ.getFirst());
                    sb2.append(" is larger than free_words=");
                    sb2.append(c2222501BrxLIZ.LIZ.LJFF);
                    sb2.append(", ignored");
                    BdpLogger.e("PageFactory", StringBuilderCache.release(sb2));
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                String str = c2222501BrxLIZ.LIZ.LIZ;
                LJIJI(c2222511Bry.LJ, LJIILLIIL(currentIndexOfContent.LIZIZ, str) + 1, str);
                BdpPool.postLogicQuickly(new ALambdaS164S0400000_47(this, c2222501BrxLIZ, c2222511Bry, context, 7));
                return LJII(context, c2222501BrxLIZ, c2222511Bry, z, listener, z2);
            }
            if (Intrinsics.areEqual(currentContentId, this.LJI) && this.LJIIIZ) {
                C2222321Brf c2222321Brf = new C2222321Brf(currentIndexOfContent.LIZIZ + 1);
                C2223141Bsz c2223141Bsz = this.LIZJ;
                Intrinsics.checkNotNull(c2223141Bsz);
                return CollectionsKt__CollectionsJVMKt.listOf(new LoadingReaderPage(context, currentContentId, c2222321Brf, c2223141Bsz, z, listener));
            }
            final C2222881BsZ c2222881BsZLJIIJJI = LJIIJJI(currentContentId);
            if (c2222881BsZLJIIJJI != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("setRelatedContentIndex: ");
                sb3.append(c2222881BsZLJIIJJI.LIZ);
                sb3.append(", ");
                sb3.append(LJIILL(c2222501BrxLIZ.LIZ.LIZ) + 1);
                BdpLogger.d("PageFactory", StringBuilderCache.release(sb3));
                LJIJ(LJIILL(c2222501BrxLIZ.LIZ.LIZ) + 1, c2222881BsZLJIIJJI.LIZ);
                C2222501Brx c2222501BrxLIZ2 = C2222751BsM.LIZ(c2222881BsZLJIIJJI.LIZ);
                if (c2222501BrxLIZ2 != null) {
                    C2222511Bry c2222511Bry2 = (C2222511Bry) CollectionsKt___CollectionsKt.firstOrNull((List) c2222501BrxLIZ2.LIZIZ);
                    if (c2222511Bry2 != null) {
                        LJIJI(c2222511Bry2.LJ, LJIILLIIL(currentIndexOfContent.LIZIZ, c2222501BrxLIZ.LIZ.LIZ) + 1, c2222881BsZLJIIJJI.LIZ);
                        BdpPool.postLogicQuickly(new ALambdaS164S0400000_47(this, c2222501BrxLIZ2, c2222511Bry2, context, 7));
                        Lazy<PerformanceMonitor> lazy = PerformanceMonitor.LJ;
                        C0JSL.LIZ().LJ(c2222501BrxLIZ2.LIZ.LIZ, c2222511Bry2.LIZIZ);
                        List<AbstractC2222311Bre> listLJII = LJII(context, c2222501BrxLIZ2, c2222511Bry2, z, listener, z2);
                        C0JSL.LIZ().LIZLLL(c2222501BrxLIZ2.LIZ.LIZ);
                        C2222801BsR c2222801BsRLJFF = C0JSL.LIZ().LJFF(c2222501BrxLIZ2.LIZ.LIZ, false);
                        Chapter chapter = c2222501BrxLIZ2.LIZ;
                        listener.LJII(chapter.LIZ, MiPushMessage.KEY_CONTENT, ReaderEventListener.ViewState.Normal, chapter.LIZLLL.LIZIZ, null, c2222801BsRLJFF, false, chapter.LJ, chapter.LIZIZ, Integer.valueOf(chapter.LIZJ.length()));
                        return listLJII;
                    }
                    BdpLogger.e("PageFactory", "getInitialReaderPage: composedPage is null");
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                LJI(c2222881BsZLJIIJJI.LIZ, new C1919130zvo((Integer) null, 3), new InterfaceC2222981Bsj() { // from class: X.1BsP
                    @Override // X.InterfaceC2222981Bsj
                    public final C2222991Bsk LIZJ(InterfaceC2222981Bsj interfaceC2222981Bsj) {
                        return C2223041Bsp.LIZ(this, interfaceC2222981Bsj);
                    }

                    @Override // X.InterfaceC2222981Bsj
                    public final void onFailed(int i) {
                        if (i == 2) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("getNextReaderPages, contentId=");
                            sb4.append(c2222881BsZLJIIJJI.LIZ);
                            sb4.append(": invalid chapterId");
                            BdpLogger.e("PageFactory", StringBuilderCache.release(sb4));
                            Lazy<PerformanceMonitor> lazy2 = PerformanceMonitor.LJ;
                            C0JSL.LIZ().LIZJ(c2222881BsZLJIIJJI.LIZ);
                            listener.LJII(c2222881BsZLJIIJJI.LIZ, MiPushMessage.KEY_CONTENT, ReaderEventListener.ViewState.WaitingForContentDetail, null, null, null, false, null, null, null);
                        }
                    }

                    @Override // X.InterfaceC2222981Bsj
                    public final void LIZIZ(C2222501Brx composedResult, boolean z3) {
                        Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                        Lazy<PerformanceMonitor> lazy2 = PerformanceMonitor.LJ;
                        C0JSL.LIZ().LIZIZ(c2222881BsZLJIIJJI.LIZ);
                        InterfaceC2222961Bsh interfaceC2222961Bsh = this.LJIIJ;
                        if (interfaceC2222961Bsh != null) {
                            interfaceC2222961Bsh.LIZ(composedResult.LIZ.LIZ);
                            if (Unit.INSTANCE != null) {
                                return;
                            }
                        }
                        BdpLogger.e("PageFactory", "pageFactoryEventlistener is null");
                    }

                    @Override // X.InterfaceC2222981Bsj
                    public final void LIZ(int i, int i2, C2222501Brx composedResult) {
                        Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                    }
                });
                String str2 = c2222881BsZLJIIJJI.LIZ;
                C2222641BsB c2222641BsB = C2222641BsB.LIZIZ;
                C2223141Bsz c2223141Bsz2 = this.LIZJ;
                Intrinsics.checkNotNull(c2223141Bsz2);
                return CollectionsKt__CollectionsJVMKt.listOf(new LoadingReaderPage(context, str2, c2222641BsB, c2223141Bsz2, z, listener));
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        LJI(currentContentId, new C1919130zvo((Integer) null, 3), new InterfaceC2222981Bsj() { // from class: X.1Bsn
            @Override // X.InterfaceC2222981Bsj
            public final void LIZIZ(C2222501Brx composedResult, boolean z3) {
                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
            }

            @Override // X.InterfaceC2222981Bsj
            public final void onFailed(int i) {
            }

            @Override // X.InterfaceC2222981Bsj
            public final C2222991Bsk LIZJ(InterfaceC2222981Bsj interfaceC2222981Bsj) {
                return C2223041Bsp.LIZ(this, interfaceC2222981Bsj);
            }

            @Override // X.InterfaceC2222981Bsj
            public final void LIZ(int i, int i2, C2222501Brx composedResult) {
                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
            }
        });
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LJIJJ(String bookId, int i, int i2, List<? extends PageElement> pageList, List<GeneralElement> generalList, BdpReader.Callback callback) {
        ChapterRepeatPageElement chapterRepeatPageElement;
        boolean z;
        NativeComponentService.RenderType renderType;
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(pageList, "pageList");
        Intrinsics.checkNotNullParameter(generalList, "generalList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LIZIZ.checkSwitch(IDataStorage.SwitchType.CONTENTS_WRITTEN_EVER)) {
            BdpLogger.e("PageFactory", "updateElementConfig failed, no contents written ever");
            callback.onFail(8, "cannot find contents");
            return;
        }
        if ((pageList instanceof Collection) && pageList.isEmpty()) {
            z = false;
        } else {
            for (PageElement pageElement : pageList) {
                if ((pageElement instanceof ChapterRepeatPageElement) && (chapterRepeatPageElement = (ChapterRepeatPageElement) pageElement) != null && this.LIZIZ.getChapterMetaByIndex(bookId, chapterRepeatPageElement.getStartContentIndex()) == null) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (z) {
            BdpLogger.e("PageFactory", "updateElementConfig failed, cannot find startContentIndex in one of the pageElements");
            callback.onFail(7, "cannot find startContentIndex in one of the pageElements");
            return;
        }
        if (!(generalList instanceof Collection) || !generalList.isEmpty()) {
            Iterator<T> it = generalList.iterator();
            while (it.hasNext()) {
                if (this.LIZIZ.getChapterMetaByIndex(bookId, ((GeneralElement) it.next()).getStartContentIndex()) == null) {
                    BdpLogger.e("PageFactory", "updateElementConfig failed, cannot find startContentIndex in one of the generalElements");
                    callback.onFail(7, "cannot find startContentIndex in one of the generalElements");
                    return;
                }
            }
        }
        ((ArrayList) this.LJIIJJI).clear();
        ((ArrayList) this.LJIIL).clear();
        C2223141Bsz c2223141Bsz = this.LIZJ;
        if (c2223141Bsz != null) {
            renderType = c2223141Bsz.LJJIJIL;
        } else {
            renderType = null;
        }
        if (renderType != NativeComponentService.RenderType.DIGGING) {
            BdpLogger.e("PageFactory", "renderType is not DIGGING, no flowAd will be generated");
            List<PageElement> list = this.LJIIJJI;
            ArrayList arrayList = new ArrayList();
            for (Object obj : pageList) {
                if (((PageElement) obj).getContentType() != PageElement.Type.FLOW_AD) {
                    arrayList.add(obj);
                }
            }
            ((ArrayList) list).addAll(arrayList);
            ((ArrayList) this.LJIIL).addAll(generalList);
        } else {
            this.LJIILL = i * 1000;
            if (i2 != 0 && !ReaderSettingsHelper.LIZ()) {
                this.LJIILLIIL = true;
                this.LJIIZILJ = i2 * 1000;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("flowAdIntervalPreloadDuration is 0 (");
                sb.append(i2);
                sb.append(") or disablePreload is true (");
                sb.append(ReaderSettingsHelper.LIZ());
                sb.append("), no flowAd will be preloaded");
                BdpLogger.e("PageFactory", StringBuilderCache.release(sb));
                this.LJIILLIIL = false;
                this.LJIIZILJ = 0L;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : pageList) {
                if (((PageElement) obj2).getContentType() == PageElement.Type.FLOW_AD) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                PageElement pageElement2 = (PageElement) it2.next();
                if (((Boolean) ReaderSettingsHelper.LJIILJJIL.getValue()).booleanValue()) {
                    if (!ReaderSettingsHelper.LIZ()) {
                        Lazy lazy = ReaderSettingsHelper.LJIILL;
                        if (((Number) lazy.getValue()).longValue() > 0) {
                            this.LJIJI.put(pageElement2.getElementId(), Integer.valueOf(BdpPool.postLogic(((Number) lazy.getValue()).longValue(), new ALambdaS572S0200000_47(pageElement2, this, 11))));
                        }
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preloadWhenEnter(old), elementId=");
                    sb2.append(pageElement2.getElementId());
                    BdpLogger.i("PageFactory", StringBuilderCache.release(sb2));
                    LJIIJ(this.LIZ.getApplicationContext(), pageElement2, null);
                }
            }
            ((ArrayList) this.LJIIJJI).addAll(pageList);
            ((ArrayList) this.LJIIL).addAll(generalList);
        }
        BdpLogger.i("PageFactory", "updateElementConfig, bookId=" + bookId + ", pageList=" + pageList + ", generalList=" + generalList + ", flowAdIntervalDurationMills=" + this.LJIILL);
        callback.onSuccess(new JSONObject());
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.AbstractC2222311Bre> LJII(android.content.Context r48, X.C2222501Brx r49, X.C2222511Bry r50, boolean r51, X.InterfaceC2222531Bs0 r52, boolean r53) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2009
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.reader.domain.compose.PageFactory.LJII(android.content.Context, X.1Brx, X.1Bry, boolean, X.1Bs0, boolean):java.util.List");
    }

    @Override // X.InterfaceC2222581Bs5
    public final List<AbstractC2222311Bre> LJFF(Context context, final String currentContentId, AbstractC2222631BsA currentIndexOfContent, boolean z, final InterfaceC2222531Bs0 listener, boolean z2, boolean z3) throws JSONException {
        C2222511Bry c2222511Bry;
        boolean z4;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentContentId, "currentContentId");
        Intrinsics.checkNotNullParameter(currentIndexOfContent, "currentIndexOfContent");
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentReaderPage: currentContentId=");
        sb.append(currentContentId);
        sb.append(", currentIndexOfContent=");
        sb.append(currentIndexOfContent);
        sb.append(", index=");
        sb.append(currentIndexOfContent.LIZIZ());
        sb.append(", isVertical=");
        sb.append(z);
        sb.append(", directRender=");
        sb.append(z3);
        BdpLogger.i("PageFactory", StringBuilderCache.release(sb));
        if (this.LIZJ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        C2222501Brx c2222501BrxLIZ = C2222751BsM.LIZ(currentContentId);
        if (c2222501BrxLIZ != null) {
            if (currentIndexOfContent instanceof C2222321Brf) {
                c2222511Bry = (C2222511Bry) CollectionsKt___CollectionsKt.getOrNull(c2222501BrxLIZ.LIZIZ, currentIndexOfContent.LIZIZ());
                if (c2222511Bry == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getCurrentReaderPage: currentIndexOfContent is IndexOfContent.Specify(");
                    sb2.append(currentIndexOfContent.LIZIZ());
                    sb2.append("), but index is out of range(");
                    sb2.append(c2222501BrxLIZ.LIZIZ.size());
                    sb2.append("), use first page");
                    BdpLogger.e("PageFactory", StringBuilderCache.release(sb2));
                    c2222511Bry = (C2222511Bry) CollectionsKt___CollectionsKt.firstOrNull((List) c2222501BrxLIZ.LIZIZ);
                }
            } else if (currentIndexOfContent instanceof C2222651BsC) {
                if (!Intrinsics.areEqual(currentContentId, this.LJI)) {
                    BdpLogger.e("PageFactory", "currentContentId is not initialContentId");
                    c2222511Bry = (C2222511Bry) CollectionsKt___CollectionsKt.firstOrNull((List) c2222501BrxLIZ.LIZIZ);
                } else {
                    c2222511Bry = (C2222511Bry) CollectionsKt___CollectionsKt.getOrNull(c2222501BrxLIZ.LIZIZ, this.LJIIIIZZ);
                    if (c2222511Bry != null) {
                        InterfaceC2222961Bsh interfaceC2222961Bsh = this.LJIIJ;
                        if (interfaceC2222961Bsh != null) {
                            interfaceC2222961Bsh.LIZLLL(c2222501BrxLIZ, c2222511Bry);
                        }
                    } else {
                        c2222511Bry = (C2222511Bry) CollectionsKt___CollectionsKt.firstOrNull((List) c2222501BrxLIZ.LIZIZ);
                    }
                }
            } else if (currentIndexOfContent instanceof C2222641BsB) {
                c2222511Bry = (C2222511Bry) CollectionsKt___CollectionsKt.firstOrNull((List) c2222501BrxLIZ.LIZIZ);
            } else if (currentIndexOfContent instanceof C2222661BsD) {
                c2222511Bry = (C2222511Bry) CollectionsKt___CollectionsKt.lastOrNull((List) c2222501BrxLIZ.LIZIZ);
            } else {
                throw new NoWhenBranchMatchedException();
            }
            if (c2222511Bry != null) {
                Lazy<PerformanceMonitor> lazy = PerformanceMonitor.LJ;
                C0JSL.LIZ().LJ(currentContentId, c2222511Bry.LIZIZ);
                List<AbstractC2222311Bre> listLJII = LJII(context, c2222501BrxLIZ, c2222511Bry, z, listener, z2);
                C0JSL.LIZ().LIZLLL(currentContentId);
                C2222801BsR c2222801BsRLJFF = C0JSL.LIZ().LJFF(currentContentId, z3);
                ReaderEventListener.ViewState viewState = ReaderEventListener.ViewState.Normal;
                Chapter chapter = c2222501BrxLIZ.LIZ;
                String str = chapter.LIZLLL.LIZIZ;
                if (chapter.LJ == Chapter.LockState.FREE_WORDS_LOCK && c2222511Bry.LIZIZ() && !this.LJIIIZ && ((ArrayList) listLJII).size() == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                Chapter chapter2 = c2222501BrxLIZ.LIZ;
                listener.LJII(currentContentId, MiPushMessage.KEY_CONTENT, viewState, str, null, c2222801BsRLJFF, z4, chapter2.LJ, chapter2.LIZIZ, Integer.valueOf(chapter2.LIZJ.length()));
                return listLJII;
            }
            BdpLogger.e("PageFactory", "getCurrentReaderPage: composedPage is null");
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (z3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("content not composed while direct render called, contentId=");
            sb3.append(currentContentId);
            BdpLogger.e("PageFactory", StringBuilderCache.release(sb3));
        }
        LJI(currentContentId, new C1919130zvo((Integer) null, 3), new InterfaceC2222981Bsj() { // from class: X.1BsT
            @Override // X.InterfaceC2222981Bsj
            public final C2222991Bsk LIZJ(InterfaceC2222981Bsj interfaceC2222981Bsj) {
                return C2223041Bsp.LIZ(this, interfaceC2222981Bsj);
            }

            @Override // X.InterfaceC2222981Bsj
            public final void onFailed(int i) {
                if (i == 2) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("getCurrentReaderPage, contentId=");
                    sb4.append(currentContentId);
                    sb4.append(": invalid chapterId");
                    BdpLogger.e("PageFactory", StringBuilderCache.release(sb4));
                    Lazy<PerformanceMonitor> lazy2 = PerformanceMonitor.LJ;
                    C0JSL.LIZ().LIZJ(currentContentId);
                    listener.LJII(currentContentId, MiPushMessage.KEY_CONTENT, ReaderEventListener.ViewState.WaitingForContentDetail, null, null, null, false, null, null, null);
                }
            }

            @Override // X.InterfaceC2222981Bsj
            public final void LIZIZ(C2222501Brx composedResult, boolean z5) {
                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
                Lazy<PerformanceMonitor> lazy2 = PerformanceMonitor.LJ;
                C0JSL.LIZ().LIZIZ(composedResult.LIZ.LIZ);
                InterfaceC2222961Bsh interfaceC2222961Bsh2 = this.LIZIZ.LJIIJ;
                if (interfaceC2222961Bsh2 != null) {
                    interfaceC2222961Bsh2.LIZ(composedResult.LIZ.LIZ);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                BdpLogger.e("PageFactory", "pageFactoryEventlistener is null");
            }

            @Override // X.InterfaceC2222981Bsj
            public final void LIZ(int i, int i2, C2222501Brx composedResult) {
                Intrinsics.checkNotNullParameter(composedResult, "composedResult");
            }
        });
        C2223141Bsz c2223141Bsz = this.LIZJ;
        Intrinsics.checkNotNull(c2223141Bsz);
        return CollectionsKt__CollectionsJVMKt.listOf(new LoadingReaderPage(context, currentContentId, currentIndexOfContent, c2223141Bsz, z, listener));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(android.content.Context r19, java.util.UUID r20, java.lang.String r21, java.util.Map<java.lang.String, java.lang.String> r22, java.util.Map<java.lang.String, java.lang.String> r23, final kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> r24, final kotlin.jvm.functions.Function0<kotlin.Unit> r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.reader.domain.compose.PageFactory.LJIIIZ(android.content.Context, java.util.UUID, java.lang.String, java.util.Map, java.util.Map, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0):void");
    }
}

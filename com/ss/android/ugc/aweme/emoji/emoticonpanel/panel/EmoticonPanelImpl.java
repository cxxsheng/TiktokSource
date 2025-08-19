package com.ss.android.ugc.aweme.emoji.emoticonpanel.panel;

import X.AbstractC1740950vIQ;
import X.AbstractC1741400vJ9;
import X.C0K63;
import X.C0MDJ;
import X.C1716600uf9;
import X.C1740190vHC;
import X.C1740790vIA;
import X.C1740800vIB;
import X.C1740820vID;
import X.C1740830vIE;
import X.C1741090vIe;
import X.C1741140vIj;
import X.C1741150vIk;
import X.C1741760vJj;
import X.C1741860vJt;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C405800Fot;
import X.C960920b0J;
import X.InterfaceC1740140vH7;
import Y.ACallableS30S1200000_34;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiDataManager;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.indicator.EmoticonIndicator;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonSourceManager;
import com.ss.android.ugc.aweme.emoji.experiment.ABIMDanmuEmojiEntranceFixSetting;
import com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.emoji.utils.EmojiKevaHelper;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMSharePanelEnableBigEmoji;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class EmoticonPanelImpl {
    public static String LJIJI = EmojiKevaHelper.LIZ();
    public final EmojiChooseParams LIZ;
    public final IBaseEmojiView LIZIZ;
    public final ViewGroup LIZJ;
    public boolean LIZLLL;
    public final Lazy LJ;
    public final View LJFF;
    public final CoroutineScope LJI;
    public final EmoticonPanelVM LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public EmoticonPanelImpl$observeOnConfigChanged$2 LJIILIIL;
    public Drawable LJIILJJIL;
    public int LJIILL;
    public final C1741090vIe LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;

    public static final class PageManager {
        public final EmoticonPanelVM LIZ;
        public final EmojiChooseParams LIZIZ;
        public final MutableStateFlow<List<AbsEmoticonPage<?>>> LIZJ;
        public final SparseArray<Map<String, AbsEmoticonPage<?>>> LIZLLL;
        public final C1740820vID LJ;
        public final Lazy LJFF;

        public final List<AbsEmoticonPage<?>> LJFF() {
            return this.LIZJ.getValue();
        }

        /* JADX WARN: Removed duplicated region for block: B:63:0x0166  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.List LIZ() {
            /*
                Method dump skipped, instructions count: 503
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl.PageManager.LIZ():java.util.List");
        }

        public static C1741140vIj LJI(AbsEmoticonPage absEmoticonPage) {
            return new C1741140vIj(1, absEmoticonPage);
        }

        public final AbstractC1740950vIQ LJ(String type) {
            EmoticonSourceManager emoticonSourceManager = (EmoticonSourceManager) this.LJFF.getValue();
            if (emoticonSourceManager != null) {
                Intrinsics.checkNotNullParameter(type, "type");
                return (AbstractC1740950vIQ) ((LinkedHashMap) emoticonSourceManager.LIZJ).get(type);
            }
            return null;
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [X.0vID] */
        public PageManager(EmoticonPanelVM panelVM) {
            Intrinsics.checkNotNullParameter(panelVM, "panelVM");
            this.LIZ = panelVM;
            this.LIZIZ = panelVM.LIZIZ;
            this.LIZJ = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
            this.LIZLLL = new SparseArray<>();
            this.LJ = new InterfaceC1740140vH7() { // from class: X.0vID
                @Override // X.InterfaceC1740140vH7
                public final void LJFF(HashMap<String, LinkedHashMap<Resources, List<Emoji>>> map) {
                    map.size();
                }

                @Override // X.InterfaceC1740140vH7
                public final void LJ(List<String> list, List<String> successTags) {
                    Intrinsics.checkNotNullParameter(successTags, "successTags");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadEmojiData1,requestTags=");
                    sb.append(list);
                    sb.append(",successTags=");
                    sb.append(successTags);
                    IMLog.i(StringBuilderCache.release(sb));
                    ArrayList arrayList = new ArrayList();
                    if (((ArrayList) successTags).contains("STORE")) {
                        arrayList.addAll(this.LIZ.LIZ());
                    }
                    if (!arrayList.isEmpty()) {
                        this.LIZ.LIZIZ("onLoadEmojiData", arrayList);
                    }
                }

                @Override // X.InterfaceC1740140vH7
                public final void LIZ(int i, Resources resources, List<Emoji> list) {
                    if (list != null) {
                        list.isEmpty();
                    }
                }
            };
            this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 26));
        }

        public final boolean LIZJ(int i, long j) {
            AbsEmoticonPage<?> absEmoticonPageLIZLLL = LIZLLL(i, j);
            if (absEmoticonPageLIZLLL != null) {
                LIZIZ("deletePage", CollectionsKt__CollectionsKt.mutableListOf(new C1741140vIj(3, absEmoticonPageLIZLLL)));
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deletePage not found:emojiType=");
            sb.append(i);
            sb.append(",resourceId=");
            sb.append(j);
            IMLog.e("EmoticonPanelImpl", StringBuilderCache.release(sb));
            return false;
        }

        public final AbsEmoticonPage<?> LIZLLL(int i, long j) {
            Map<String, AbsEmoticonPage<?>> map = this.LIZLLL.get(i);
            if (map != null) {
                if (j == -1) {
                    return (AbsEmoticonPage) CollectionsKt___CollectionsKt.firstOrNull(map.values());
                }
                return map.get(C0K63.LIZ(i, Long.valueOf(j)));
            }
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:61:0x0174, code lost:
        
            if (r9.LIZ(r2) == false) goto L62;
         */
        /* JADX WARN: Removed duplicated region for block: B:72:0x01a9  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x01ef  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZIZ(java.lang.String r14, java.util.List r15) {
            /*
                Method dump skipped, instructions count: 614
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl.PageManager.LIZIZ(java.lang.String, java.util.List):void");
        }
    }

    public final Context LIZ() {
        Object value = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Context) value;
    }

    public final PageManager LIZIZ() {
        return (PageManager) this.LJIIIIZZ.getValue();
    }

    static {
        EmojiKevaHelper.LIZIZ().getBoolean("landing_clone_panel_key", false);
    }

    @Subscribe
    public final void updateEmojiExtParamsEvent(C1716600uf9 event) {
        String convId;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ;
        EmojiExtParams emojiExtParams = this.LIZ.extParams;
        if (emojiExtParams != null) {
            convId = emojiExtParams.getConvId();
        } else {
            convId = null;
        }
        if (Intrinsics.areEqual(str, convId)) {
            LJFF(event.LIZ);
        }
    }

    public final void LJFF(boolean z) {
        Boolean boolIsFollowEachOther;
        EmojiExtParams emojiExtParams = this.LIZ.extParams;
        String convId = null;
        if (emojiExtParams != null) {
            boolIsFollowEachOther = emojiExtParams.isFollowEachOther();
        } else {
            boolIsFollowEachOther = null;
        }
        EmojiExtParams emojiExtParams2 = this.LIZ.extParams;
        if (emojiExtParams2 != null) {
            emojiExtParams2.setFollowEachOther(Boolean.valueOf(z));
        }
        if (!Intrinsics.areEqual(Boolean.valueOf(z), boolIsFollowEachOther) && this.LIZ.isIMScene()) {
            boolean z2 = !z;
            EmojiExtParams emojiExtParams3 = this.LIZ.extParams;
            if (emojiExtParams3 != null) {
                convId = emojiExtParams3.getConvId();
            }
            ElfEmojiDataManager.LJIIIZ(convId, z2);
        }
    }

    @Subscribe
    public final void onStoreEmojiChange(C1741860vJt c1741860vJt) {
        PageManager pageManagerLIZIZ;
        if (c1741860vJt != null && c1741860vJt.LIZIZ == 2) {
            PageManager pageManagerLIZIZ2 = LIZIZ();
            if ((pageManagerLIZIZ2 == null || !pageManagerLIZIZ2.LIZJ(10, c1741860vJt.LIZ)) && (pageManagerLIZIZ = LIZIZ()) != null) {
                pageManagerLIZIZ.LIZJ(25, c1741860vJt.LIZ);
                return;
            }
            return;
        }
        PageManager pageManagerLIZIZ3 = LIZIZ();
        if (pageManagerLIZIZ3 == null) {
            return;
        }
        pageManagerLIZIZ3.LIZIZ("onStoreEmojiChange", pageManagerLIZIZ3.LIZ());
    }

    public final void LIZLLL(String str) {
        List<AbsEmoticonPage<?>> listLJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigChanged() called with: source = ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        EmoticonPanelVM emoticonPanelVM = this.LJII;
        if (emoticonPanelVM != null) {
            emoticonPanelVM.LJIJI = null;
        }
        EmoticonPanelVM emoticonPanelVM2 = this.LJII;
        if (emoticonPanelVM2 != null) {
            emoticonPanelVM2.LJIJJ = this.LIZJ.getMeasuredWidth();
        }
        EmojiColumnsHelper.LIZJ = null;
        EmojiColumnsHelper.LIZLLL = null;
        EmojiColumnsHelper.LJ = null;
        PageManager pageManagerLIZIZ = LIZIZ();
        if (pageManagerLIZIZ != null && (listLJFF = pageManagerLIZIZ.LJFF()) != null) {
            Iterator<T> it = listLJFF.iterator();
            while (it.hasNext()) {
                ((AbsEmoticonPage) it.next()).LJIL();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(C1740830vIE landingTabInfo) {
        List<AbsEmoticonPage<?>> listLJFF;
        Intrinsics.checkNotNullParameter(landingTabInfo, "landingTabInfo");
        Integer num = landingTabInfo.LIZ;
        String str = landingTabInfo.LIZIZ;
        String str2 = landingTabInfo.LIZJ;
        PageManager pageManagerLIZIZ = LIZIZ();
        AbsEmoticonPage<?> absEmoticonPage = null;
        if (pageManagerLIZIZ != null && (listLJFF = pageManagerLIZIZ.LJFF()) != null) {
            Iterator<T> it = listLJFF.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (landingTabInfo.LIZ((AbsEmoticonPage) next)) {
                    absEmoticonPage = next;
                    break;
                }
            }
            absEmoticonPage = absEmoticonPage;
        }
        if (absEmoticonPage == null) {
            if (landingTabInfo.LIZLLL) {
                landingTabInfo.LJFF = System.currentTimeMillis();
                EmoticonPanelVM emoticonPanelVM = this.LJII;
                if (emoticonPanelVM != null) {
                    emoticonPanelVM.LJJ = landingTabInfo;
                }
                IMLog.i("ensureLanding state store");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("landingToTargetTab not found page,targetType=");
            sb.append(num);
            sb.append(",targetKey=");
            sb.append(str);
            sb.append(",enterMethod=");
            sb.append(str2);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            Function1<Boolean, Unit> function1 = landingTabInfo.LJ;
            if (function1 == null) {
                return;
            }
            function1.invoke(Boolean.FALSE);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("targetType=");
        sb2.append(num);
        sb2.append(",targetKey=");
        sb2.append(str);
        sb2.append(",enterMethod=");
        sb2.append(str2);
        sb2.append(",targetPage=");
        sb2.append(absEmoticonPage);
        IMLog.i(StringBuilderCache.release(sb2));
        EmoticonPanelVM emoticonPanelVM2 = this.LJII;
        if (emoticonPanelVM2 != null) {
            emoticonPanelVM2.LJIILLIIL = absEmoticonPage;
            MutableSharedFlow<C1741150vIk> mutableSharedFlow = emoticonPanelVM2.LJFF;
            if (mutableSharedFlow != null) {
                mutableSharedFlow.tryEmit(new C1741150vIk(absEmoticonPage, new C1741760vJj(str2)));
            }
        }
        Function1<Boolean, Unit> function12 = landingTabInfo.LJ;
        if (function12 != null) {
            function12.invoke(Boolean.TRUE);
        }
    }

    public final void LJI(boolean z) {
        MutableStateFlow<C960920b0J> mutableStateFlow;
        MutableStateFlow<C960920b0J> mutableStateFlow2;
        View view;
        this.LIZ.hasChatWallpaperSet = z;
        if (z) {
            if (!PlatformAbility.LIZIZ.getLegacy().LJFF()) {
                this.LJIILJJIL = this.LIZJ.getBackground();
                this.LIZJ.setBackgroundColor(0);
                Context contextLIZ = LIZ();
                if (contextLIZ != null && (view = this.LJFF) != null) {
                    view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZ, R.color.__res_0x7f060b86));
                }
            }
            EmoticonPanelVM emoticonPanelVM = this.LJII;
            if (emoticonPanelVM != null && (mutableStateFlow2 = emoticonPanelVM.LJIILIIL) != null) {
                mutableStateFlow2.setValue(new C960920b0J(true));
            }
        } else {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getLegacy().LJFF()) {
                Drawable drawable = this.LJIILJJIL;
                if (drawable != null) {
                    this.LIZJ.setBackground(drawable);
                }
                if (platformAbility.getLegacy().LJJIJL()) {
                    this.LJFF.setBackground(null);
                }
            }
            EmoticonPanelVM emoticonPanelVM2 = this.LJII;
            if (emoticonPanelVM2 != null && (mutableStateFlow = emoticonPanelVM2.LJIILIIL) != null) {
                mutableStateFlow.setValue(new C960920b0J(false));
            }
        }
        EmoticonIndicator emoticonIndicator = (EmoticonIndicator) this.LJIIJ.getValue();
        emoticonIndicator.LIZLLL().h = z;
        emoticonIndicator.LIZLLL().notifyItemRangeChanged(0, emoticonIndicator.LIZLLL().getItemCount(), new C405800Fot(z));
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0vIe] */
    public EmoticonPanelImpl(EmojiChooseParams params, IBaseEmojiView inputApi, ViewGroup parent) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(inputApi, "inputApi");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = params;
        this.LIZIZ = inputApi;
        this.LIZJ = parent;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 28));
        System.currentTimeMillis();
        if (ABIMSharePanelEnableBigEmoji.LIZ() && 4 == params.getCallerType()) {
            i = R.layout.__res_0x7f0d0fa0;
        } else {
            i = R.layout.__res_0x7f0d0fa1;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(LIZ()), i, parent, false);
        if (params.panelHeight != Integer.MAX_VALUE && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = params.panelHeight;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.requestLayout();
        }
        System.currentTimeMillis();
        C1740790vIA.LIZ.LIZ = params;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(C0MDJ.LIZ.getImmediate()));
        this.LJI = CoroutineScope;
        this.LJII = new EmoticonPanelVM(LIZ(), params, inputApi, CoroutineScope, parent);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 32));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 30));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 29));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 33));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 27));
        this.LJIILLIIL = new JsEventSubscriber() { // from class: X.0vIe
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                EmoticonSourceManager emoticonSourceManager;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "subscription.addemojistore")) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("STORE");
                    EmoticonPanelImpl.PageManager pageManagerLIZIZ = this.a.LIZIZ();
                    if (pageManagerLIZIZ != null && (emoticonSourceManager = (EmoticonSourceManager) pageManagerLIZIZ.LJFF.getValue()) != null) {
                        emoticonSourceManager.LIZIZ(arrayList, true, null);
                    }
                }
            }
        };
    }

    public final void LJ(AbsEmoticonPage<?> absEmoticonPage, AbstractC1741400vJ9 abstractC1741400vJ9, String str) {
        boolean z;
        Boolean boolValueOf;
        String convId;
        String chatType;
        long jLongValue;
        String enterFrom;
        Long toUserId;
        List<Emoji> stickerList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageShow,page=");
        sb.append(absEmoticonPage);
        sb.append(",source=");
        sb.append(abstractC1741400vJ9);
        sb.append(", enterMethod=");
        sb.append(str);
        IMLog.LIZIZ("EmoticonPanelImpl", StringBuilderCache.release(sb));
        this.LIZIZ.onEmojiPanelShow(absEmoticonPage);
        boolean z2 = InteractiveResourceLoader.LJIILLIIL;
        boolean zAreEqual = false;
        if (absEmoticonPage.LIZIZ() != 8) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setCanNotify ");
        sb2.append(z);
        IMLog.i(StringBuilderCache.release(sb2));
        InteractiveResourceLoader.LJIILLIIL = z;
        this.LIZIZ.onTabSelected(true, absEmoticonPage.LIZIZ());
        String enterFrom2 = null;
        if (absEmoticonPage.LIZIZ() == 25) {
            T t2 = absEmoticonPage.LIZIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.emoji.emoticonpanel.page.vip.VipPageVM");
            Resources resources = ((C1740190vHC) t2).LJIILJJIL;
            if (resources != null) {
                stickerList = resources.getStickerList();
            } else {
                stickerList = null;
            }
            int callerType = this.LIZ.getCallerType();
            EmojiExtParams emojiExtParams = this.LIZ.extParams;
            if (emojiExtParams != null) {
                zAreEqual = Intrinsics.areEqual(emojiExtParams.isGroupChat(), Boolean.TRUE);
            }
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            c1849320y7DLJI.LJI(C1740800vIB.LIZJ(stickerList), "anchor_id");
            String strLIZLLL = C1740800vIB.LIZLLL(callerType, zAreEqual);
            if (strLIZLLL != null) {
                c1849320y7DLJI.LJJIFFI("panel_type", strLIZLLL);
            }
            c1849320y7DLJI.LJJIFFI("room_id", "");
            platformAbility.getMobEvent().onEventV3("livesdk_livevip_emoji_panel_show", c1849320y7DLJI.builder());
        } else {
            Task.call(new ACallableS30S1200000_34(this, absEmoticonPage, str, 2), ThreadPoolHelper.getIOExecutor());
        }
        if (ABIMDanmuEmojiEntranceFixSetting.LIZ()) {
            boolValueOf = Boolean.valueOf(this.LIZ.showDanmuEmojiEntrance);
        } else {
            EmoticonPanelVM emoticonPanelVM = this.LJII;
            if (emoticonPanelVM != null) {
                boolValueOf = Boolean.valueOf(emoticonPanelVM.LIZLLL());
            } else {
                boolValueOf = null;
            }
        }
        if (absEmoticonPage.LIZIZ() == 3 && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            EmojiExtParams emojiExtParams2 = this.LIZ.extParams;
            if (emojiExtParams2 != null) {
                convId = emojiExtParams2.getConvId();
            } else {
                convId = null;
            }
            EmojiExtParams emojiExtParams3 = this.LIZ.extParams;
            if (emojiExtParams3 != null) {
                chatType = emojiExtParams3.getChatType();
            } else {
                chatType = null;
            }
            EmojiExtParams emojiExtParams4 = this.LIZ.extParams;
            if (emojiExtParams4 != null && (toUserId = emojiExtParams4.getToUserId()) != null) {
                jLongValue = toUserId.longValue();
            } else {
                jLongValue = 0;
            }
            String strValueOf = String.valueOf(Math.max(0L, jLongValue));
            EmojiExtParams emojiExtParams5 = this.LIZ.extParams;
            if (emojiExtParams5 != null) {
                enterFrom = emojiExtParams5.getEnterFrom();
            } else {
                enterFrom = null;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", convId);
            c1849320y7D.LJJIFFI("chat_type", chatType);
            c1849320y7D.LJJIFFI("to_user_id", strValueOf);
            c1849320y7D.LJJIFFI("enter_from", enterFrom);
            c1849320y7D.LJJIFFI("entrance", "favorite_emoji_panel");
            C1866710yZG.LJFF("bullet_comment_entrance_show", c1849320y7D.builder());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("logBulletCommentButtonShow, enterFrom: ");
            EmojiExtParams emojiExtParams6 = this.LIZ.extParams;
            if (emojiExtParams6 != null) {
                enterFrom2 = emojiExtParams6.getEnterFrom();
            }
            sb3.append(enterFrom2);
            sb3.append(", entrance: favorite_emoji_panel, show: ");
            sb3.append(boolValueOf);
            IMLog.i("Mango_Danmu", StringBuilderCache.release(sb3));
        }
    }
}

package com.ss.android.ugc.aweme.poi.dcard;

import X.C1007450cDM;
import X.C1011150cJK;
import X.C1011190cJO;
import X.C1011210cJQ;
import X.C1011450cJo;
import X.C1011460cJp;
import X.C1011470cJq;
import X.C1011480cJr;
import X.C1011500cJt;
import X.C1011510cJu;
import X.C1011540cJx;
import X.C1011550cJy;
import X.C1011570cK0;
import X.C1011580cK1;
import X.C1011590cK2;
import X.C1011610cK4;
import X.C1011900cKX;
import X.C1012160cKx;
import X.C1025120cfr;
import X.C1509930pHo;
import X.C2197008cP;
import X.C779790Ube;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.poi.dcard.DCard;
import com.ss.android.ugc.aweme.poi.dcard.DCardFactory;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer;
import com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate;
import com.ss.android.ugc.aweme.poi.service.DCardExposureState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.PoiDcardStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS1009S0100000_23;
import kotlin.jvm.internal.ALambdaS148S1100000_23;
import kotlin.jvm.internal.ALambdaS246S0300000_23;
import kotlin.jvm.internal.ALambdaS599S0200000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class DCardVHDelegate {
    public static int LJIIIIZZ;
    public final VideoViewHolderProducerParams LIZ;
    public final DCardVH LIZIZ;
    public final String LIZJ;
    public DCard LIZLLL;
    public Aweme LJ;
    public Integer LJFF;
    public boolean LJI;
    public final C1011590cK2 LJII;

    public String LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return null;
    }

    public C1011590cK2 LIZJ() {
        return this.LJII;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class SkipCardReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SkipCardReason[] $VALUES;
        public static final SkipCardReason FREQ_CONTROLLED;
        public static final SkipCardReason FROM_JSB;
        public static final SkipCardReason INSERTED_BUT_FREQ_CONTROLLED;
        public static final SkipCardReason LOAD_DATA_FAILED;
        public static final SkipCardReason LOAD_FAILED;
        public static final SkipCardReason MAIN_FRACTURE_CONTROLLED;
        public static final SkipCardReason PRE_CREATE_LOAD_FAILED;
        public static final SkipCardReason STILL_LOADING_URI_WHEN_SELECTED;

        public static EnumEntries<SkipCardReason> getEntries() {
            return $ENTRIES;
        }

        public static SkipCardReason[] values() {
            return (SkipCardReason[]) $VALUES.clone();
        }

        static {
            SkipCardReason skipCardReason = new SkipCardReason("LOAD_FAILED", 0);
            LOAD_FAILED = skipCardReason;
            SkipCardReason skipCardReason2 = new SkipCardReason("STILL_LOADING_URI_WHEN_SELECTED", 1);
            STILL_LOADING_URI_WHEN_SELECTED = skipCardReason2;
            SkipCardReason skipCardReason3 = new SkipCardReason("FROM_JSB", 2);
            FROM_JSB = skipCardReason3;
            SkipCardReason skipCardReason4 = new SkipCardReason("FREQ_CONTROLLED", 3);
            FREQ_CONTROLLED = skipCardReason4;
            SkipCardReason skipCardReason5 = new SkipCardReason("MAIN_FRACTURE_CONTROLLED", 4);
            MAIN_FRACTURE_CONTROLLED = skipCardReason5;
            SkipCardReason skipCardReason6 = new SkipCardReason("INSERTED_BUT_FREQ_CONTROLLED", 5);
            INSERTED_BUT_FREQ_CONTROLLED = skipCardReason6;
            SkipCardReason skipCardReason7 = new SkipCardReason("PRE_CREATE_LOAD_FAILED", 6);
            PRE_CREATE_LOAD_FAILED = skipCardReason7;
            SkipCardReason skipCardReason8 = new SkipCardReason("LOAD_DATA_FAILED", 7);
            LOAD_DATA_FAILED = skipCardReason8;
            SkipCardReason[] skipCardReasonArr = {skipCardReason, skipCardReason2, skipCardReason3, skipCardReason4, skipCardReason5, skipCardReason6, skipCardReason7, skipCardReason8};
            $VALUES = skipCardReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(skipCardReasonArr);
        }

        public static SkipCardReason valueOf(String str) {
            return (SkipCardReason) Enum.valueOf(SkipCardReason.class, str);
        }

        public SkipCardReason(String str, int i) {
        }
    }

    public void LIZIZ() {
        DCard dCard = this.LIZLLL;
        if (dCard != null) {
            C1011480cJr.LIZ(dCard);
        }
        this.LIZLLL = null;
    }

    public void LJFF() {
        DCard dCard = this.LIZLLL;
        if (dCard != null) {
            dCard.LIZIZ(DCard.HideReason.PAGE_PAUSE);
        }
    }

    public void LJI() {
        DCard dCard = this.LIZLLL;
        if (dCard != null) {
            dCard.LIZJ(DCard.ShowReason.PAGE_RESUME, -1);
        }
    }

    public void LJII() {
        ALog.d(this.LIZJ, "on unbind");
        this.LJ = null;
        this.LJFF = null;
    }

    public void LJIIIZ() {
        DCard dCard = this.LIZLLL;
        if (dCard != null) {
            dCard.LIZIZ(DCard.HideReason.PAGE_UNSELECT);
        }
    }

    public final boolean LIZ() {
        String aid;
        PoiDcardStruct poiDcardStruct;
        String aid2;
        DCardExposureState dCardExposureState;
        Map mapLJJZ;
        C1011510cJu c1011510cJu;
        C1007450cDM c1007450cDM;
        Aweme aweme = this.LJ;
        String str = null;
        if (aweme != null && (aid2 = aweme.getAid()) != null) {
            DCardFeedComponent dCardFeedComponent = DCardFeedComponent.v.get(this.LIZ.LJIIIIZZ);
            if (dCardFeedComponent != null && (mapLJJZ = dCardFeedComponent.LJJZ()) != null && (c1011510cJu = (C1011510cJu) mapLJJZ.get(aid2)) != null && (c1007450cDM = c1011510cJu.LIZJ) != null) {
                dCardExposureState = c1007450cDM.LIZ;
            } else {
                dCardExposureState = null;
            }
            if (dCardExposureState == DCardExposureState.EXPOSED) {
                return true;
            }
        }
        C1011900cKX c1011900cKX = new C1011900cKX();
        Aweme aweme2 = this.LJ;
        if (aweme2 != null && (poiDcardStruct = aweme2.poiDcardStruct) != null) {
            str = poiDcardStruct.scene;
        }
        c1011900cKX.LIZ = str;
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            List<String> listEmptyList = C1011540cJx.LIZJ.get(aid);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Intrinsics.checkNotNullParameter(listEmptyList, "<set-?>");
            c1011900cKX.LIZIZ = listEmptyList;
        }
        Keva keva = DCardFreqControlManager.LIZ;
        if (DCardFreqControlManager.LIZ(this.LIZ.LJIIIIZZ, c1011900cKX, true, CollectionsKt__CollectionsKt.emptyList()).LIZ) {
            ThreadUtils.LIZJ(0L, new Runnable() { // from class: X.0UVs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIJ(DCardVHDelegate.SkipCardReason.FREQ_CONTROLLED);
                }
            });
        }
        return !r3.LIZ;
    }

    public void LJIIIIZZ(int i) {
        String str;
        C1011150cJK c1011150cJK;
        C1011470cJq c1011470cJq;
        DCard dCard = this.LIZLLL;
        if (dCard != null) {
            dCard.LIZJ(DCard.ShowReason.PAGE_SELECT, Integer.valueOf(i));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene: ");
        DCard dCard2 = this.LIZLLL;
        if (dCard2 != null && (c1011150cJK = dCard2.LIZIZ) != null && (c1011470cJq = c1011150cJK.LIZ) != null) {
            str = c1011470cJq.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ();
    }

    public final void LJIIJ(final SkipCardReason reason) {
        DCardLynxLayer.LoadStatus loadStatus;
        DCardLynxLayer dCardLynxLayerLIZ;
        Intrinsics.checkNotNullParameter(reason, "reason");
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("skip card, reason: ");
        sb.append(reason);
        ALog.w(str, StringBuilderCache.release(sb));
        Aweme aweme = this.LJ;
        Integer num = this.LJFF;
        if (aweme != null && num != null) {
            this.LIZ.LIZLLL.feedDataContext().LJIIJ(aweme.getAid(), "none");
            DCard dCard = this.LIZLLL;
            if (dCard != null) {
                LIZIZ();
                final C1011470cJq props = dCard.LIZIZ.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("reason: ");
                sb2.append(reason.name());
                sb2.append(", load status: ");
                DCard dCard2 = this.LIZLLL;
                if (dCard2 != null && (dCardLynxLayerLIZ = C1012160cKx.LIZ(dCard2)) != null) {
                    loadStatus = dCardLynxLayerLIZ.LJI;
                } else {
                    loadStatus = null;
                }
                sb2.append(loadStatus);
                final String msg = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(props, "props");
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1011580cK1.LIZ(new C1011570cK0(props, reason, msg) { // from class: X.0cJz
                    public final DCardVHDelegate.SkipCardReason LIZJ;
                    public final String LIZLLL;

                    @Override // X.C1011570cK0
                    public final JSONObject LIZ() throws JSONException {
                        JSONObject jSONObjectLIZ = super.LIZ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("reason: ");
                        sb3.append(this.LIZJ.name());
                        sb3.append(", msg ");
                        sb3.append(this.LIZLLL);
                        sb3.append(": ");
                        jSONObjectLIZ.put("error_msg", StringBuilderCache.release(sb3));
                        jSONObjectLIZ.put("error_core", this.LIZJ.ordinal());
                        return jSONObjectLIZ;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("dcard_skip_card", props);
                        Intrinsics.checkNotNullParameter(props, "props");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        this.LIZJ = reason;
                        this.LIZLLL = msg;
                    }
                });
            }
        }
    }

    public final C1011150cJK LJIIJJI(C1011150cJK c1011150cJK, Map<String, Object> map) {
        Map<String, Object> map2;
        if (c1011150cJK != null) {
            for (C1011190cJO c1011190cJO : CollectionsKt___CollectionsJvmKt.filterIsInstance(c1011150cJK.LIZIZ, C1011190cJO.class)) {
                C1011460cJp c1011460cJp = c1011190cJO.LIZLLL;
                c1011460cJp.LIZIZ = new ALambdaS1009S0100000_23(this, 4);
                c1011460cJp.LIZ = new ALambdaS907S0100000_23(this, 445);
                DCardLynxLayerLoaderConfig dCardLynxLayerLoaderConfig = c1011190cJO.LIZJ;
                C1011450cJo c1011450cJo = new C1011450cJo();
                Integer num = C1011540cJx.LIZ.get(this.LIZ.LJIIIIZZ);
                if (num != null) {
                    c1011450cJo.LIZJ = Integer.valueOf(num.intValue());
                }
                c1011450cJo.LIZIZ = this.LJFF;
                dCardLynxLayerLoaderConfig.getClass();
                dCardLynxLayerLoaderConfig.LIZIZ = c1011450cJo;
                if (map == null) {
                    map2 = dCardLynxLayerLoaderConfig.LIZLLL;
                    if (map2 == null) {
                        map2 = new HashMap<>();
                    }
                } else {
                    map2 = map;
                }
                dCardLynxLayerLoaderConfig.LIZLLL = map2;
            }
            c1011150cJK.LIZ.LIZIZ = this.LJ;
            return c1011150cJK;
        }
        return null;
    }

    public DCardVHDelegate(VideoViewHolderProducerParams params, DCardVH viewHolder, Aweme aweme, PoiDcardStruct poiDCardStruct) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
        this.LIZ = params;
        this.LIZIZ = viewHolder;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DCardVHDelegate(");
        int i = LJIIIIZZ;
        LJIIIIZZ = i + 1;
        sb.append(i);
        sb.append(')');
        this.LIZJ = StringBuilderCache.release(sb);
        this.LJII = new C1011590cK2(this);
    }

    public void LJ(Activity activity, final Aweme aweme, PoiDcardStruct poiDCardStruct, final VideoViewHolderProducerParams params, int i) {
        String aid;
        CopyOnWriteArrayList<C1011550cJy> copyOnWriteArrayList;
        C1011550cJy c1011550cJy;
        int iIntValue;
        CubeContext cubeContext;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(poiDCardStruct, "poiDCardStruct");
        Intrinsics.checkNotNullParameter(params, "params");
        ALog.d(this.LIZJ, "on bind");
        this.LJ = aweme;
        this.LJFF = Integer.valueOf(i);
        String str = null;
        C1011150cJK c1011150cJKLJIIJJI = LJIIJJI(C1011210cJQ.LIZ(aweme), null);
        if (c1011150cJKLJIIJJI == null) {
            ALog.e(this.LIZJ, "Can't create dcard config from aweme");
            return;
        }
        if (!LIZ()) {
            return;
        }
        String enterFrom = params.LJIIIIZZ;
        DCard dCardLIZ = this.LIZLLL;
        ALambdaS599S0200000_23 aLambdaS599S0200000_23 = new ALambdaS599S0200000_23(this, c1011150cJKLJIIJJI, 8);
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(c1011150cJKLJIIJJI, 441);
        ALambdaS907S0100000_23 aLambdaS907S0100000_232 = new ALambdaS907S0100000_23(c1011150cJKLJIIJJI, 440);
        if (dCardLIZ != null && ((Boolean) aLambdaS907S0100000_23.invoke(dCardLIZ)).booleanValue() && ((Boolean) aLambdaS907S0100000_232.invoke(dCardLIZ)).booleanValue() && ((Boolean) aLambdaS599S0200000_23.invoke(dCardLIZ, DCardFactory.ReuseBy.REUSE_WITH_SAME_TEMPLATE_AND_SAME_DATA)).booleanValue()) {
            ALog.i("DCardFactory", "reuse by same template with same data.");
        } else {
            C1011500cJt c1011500cJt = C1011500cJt.LIZ;
            Aweme aweme2 = c1011150cJKLJIIJJI.LIZ.LIZIZ;
            if (aweme2 != null && (aid = aweme2.getAid()) != null && (copyOnWriteArrayList = C1011500cJt.LIZIZ.get(enterFrom)) != null && (c1011550cJy = (C1011550cJy) C1012160cKx.LIZLLL(copyOnWriteArrayList, new ALambdaS148S1100000_23(aid, (String) aLambdaS599S0200000_23, (Function2<? super DCard, ? super DCardFactory.ReuseBy, Boolean>) 12))) != null) {
                ALog.i("DCardFactory", "reuse preloaded");
                if (dCardLIZ != null) {
                    C1011480cJr.LIZ(dCardLIZ);
                }
                dCardLIZ = c1011550cJy.LIZIZ;
            } else {
                DCard dCard = (DCard) C1012160cKx.LIZLLL(C1011480cJr.LIZ, new ALambdaS246S0300000_23(aLambdaS907S0100000_232, (Function1<? super DCard, Boolean>) aLambdaS907S0100000_23, (Function1<? super DCard, Boolean>) aLambdaS599S0200000_23, (Function2<? super DCard, ? super DCardFactory.ReuseBy, Boolean>) 38));
                if (dCard != null) {
                    ALog.i("DCardFactory", "reuse recycled");
                    if (dCardLIZ != null) {
                        C1011480cJr.LIZ(dCardLIZ);
                    }
                    dCardLIZ = dCard;
                } else {
                    ALog.i("DCardFactory", "can't reuse anything, create dcard.");
                    dCardLIZ = DCardFactory.LIZ(activity, c1011150cJKLJIIJJI);
                }
            }
        }
        DCardLynxLayer dCardLynxLayerLIZ = C1012160cKx.LIZ(dCardLIZ);
        if (dCardLynxLayerLIZ != null) {
            IPoiLynxKitDelegate iPoiLynxKitDelegate = dCardLynxLayerLIZ.LJ;
            if (iPoiLynxKitDelegate != null && (cubeContext = iPoiLynxKitDelegate.getCubeContext()) != null) {
                str = cubeContext.LJIILL;
            }
            C1509930pHo.LIZ(str).registerHolder(DCardVHDelegate.class, this);
            C2197008cP c2197008cP = dCardLynxLayerLIZ.LJIIJJI;
            C779790Ube c779790UbeLIZLLL = DCardSettings.LIZ().LIZLLL();
            if ((c779790UbeLIZLLL == null || !Intrinsics.areEqual(c779790UbeLIZLLL.LIZ(), Boolean.TRUE)) && !C1011610cK4.LIZ) {
                int screenWidth = UIUtils.getScreenWidth(c2197008cP.getContext());
                Integer num = C1011540cJx.LIZ.get(params.LJIIIIZZ);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(screenWidth, iIntValue);
                String str2 = this.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reset dcard view's lp: ");
                sb.append(layoutParams.width);
                sb.append(' ');
                sb.append(layoutParams.height);
                ALog.i(str2, StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2197008cP, layoutParams);
            }
            ViewGroup viewGroup = (ViewGroup) c2197008cP.getParent();
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c2197008cP);
            }
            FrameLayout frameLayout = this.LIZIZ.k4;
            if (frameLayout != null) {
                frameLayout.addView(c2197008cP);
            }
        }
        this.LIZLLL = dCardLIZ;
        C1025120cfr c1025120cfr = this.LIZIZ.c;
        if (c1025120cfr != null) {
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class);
            if (!this.LJI) {
                this.LJI = true;
                feedItemFragmentVM.F5.observe(c1025120cfr, new Observer() { // from class: X.0t0t
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C1653150t0o videoShareEvent = (C1653150t0o) obj;
                        Intrinsics.checkNotNullParameter(videoShareEvent, "videoShareEvent");
                        Aweme aweme3 = aweme;
                        BaseFeedPageParams baseFeedPageParams = params.LJI;
                        String strOptString = C09EF.LIZ(this.LIZIZ.d, baseFeedPageParams.LIZLLL(), aweme3, baseFeedPageParams.LIZIZ()).optString("request_id");
                        if (!TextUtils.isEmpty(strOptString)) {
                            aweme.setRequestId(strOptString);
                        }
                        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && iIMServiceCreateIIMServicebyMonsterPlugin.getMiscService().isNeedToContinuePlayInAct()) {
                            iIMServiceCreateIIMServicebyMonsterPlugin.getMiscService().setNeedToContinuePlayInAct(false);
                        }
                        C21629419e5 c21629419e5 = new C21629419e5(3, aweme);
                        c21629419e5.LJIIL = videoShareEvent.LIZIZ;
                        c21629419e5.LJII = videoShareEvent.LIZ;
                        params.LIZJ.onInternalEvent(c21629419e5);
                    }
                });
            }
        }
    }
}

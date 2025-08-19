package com.ss.android.ugc.aweme.hotspot;

import X.AbstractC1320090kLc;
import X.C085A;
import X.C1319610kKq;
import X.C1319720kL1;
import X.C1319820kLB;
import X.C1319970kLQ;
import X.C1320070kLa;
import X.C13460058l;
import X.C14HE;
import X.C920003bv;
import X.InterfaceC1215650hdA;
import X.InterfaceC1319930kLM;
import X.RunnableC1320210kLo;
import X.ViewOnLayoutChangeListenerC1320170kLk;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import Y.AObjectS63S0200000_1;
import android.app.Activity;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchEntity;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.hotspot.SpotBottomViewHolder;
import com.ss.android.ugc.aweme.hotspot.slide.SpotBottomInfoLayout;
import com.ss.android.ugc.aweme.hotspot.ui.HotSpotMarqueeView;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderLeftAdapterExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class SpotBottomViewHolder {
    public final HotSpotDetailPageFragment LIZ;
    public final C1319820kLB LIZIZ;
    public final View LIZJ;
    public final HotSpotTextSwitcher LIZLLL;
    public final HotSpotQuickChangeView LJ;
    public final SmartImageView LJFF;
    public final LinearLayout LJI;
    public final Lazy LJII;
    public final HotSpotMarqueeView LJIIIIZZ;
    public final TextView LJIIIZ;
    public final LinearLayout LJIIJ;
    public final SpotBottomInfoLayout LJIIJJI;
    public final LinearLayout LJIIL;
    public final ImageView LJIILIIL;
    public final TextView LJIILJJIL;
    public final C1319610kKq LJIILL;
    public final HotSpotMainViewModel LJIILLIIL;
    public final C1320070kLa LJIIZILJ;
    public final C1319720kL1 LJIJ;
    public final InterfaceC1319930kLM LJIJI;
    public final Lazy LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public final int LJJ;
    public final RunnableC1320210kLo LJJI;
    public final ViewOnLayoutChangeListenerC1320170kLk LJJIFFI;
    public int LJJII;

    public final TextView LIZJ() {
        Object value = this.LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final int LIZIZ() {
        List<? extends Aweme> list;
        String aid;
        Aweme value = this.LJIILL.l.getValue();
        AbstractC1320090kLc value2 = this.LJIILL.x.getValue();
        if (value2 != null) {
            list = value2.LIZIZ;
        } else {
            list = null;
        }
        int iIntValue = -1;
        if (list != null) {
            Iterator<? extends Aweme> it = list.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    String aid2 = it.next().getAid();
                    String str = "";
                    if (aid2 == null) {
                        aid2 = "";
                    }
                    if (value != null && (aid = value.getAid()) != null) {
                        str = aid;
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default(aid2, str, false, 2, null)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            }
        }
        return iIntValue + 1;
    }

    public final void LJ() {
        float f;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout.LayoutParams layoutParams3;
        String strLIZJ;
        this.LIZJ.setVisibility(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        LJFF(null, this.LJIILLIIL.bl1().getBoardSubType(), Integer.valueOf(this.LJIILLIIL.bl1().getBoardType()));
        InterfaceC1319930kLM interfaceC1319930kLM = this.LJIJI;
        if (interfaceC1319930kLM != null && (strLIZJ = interfaceC1319930kLM.LIZJ()) != null && strLIZJ.length() != 0) {
            HotSearchItem hotSearchItem = new HotSearchItem();
            hotSearchItem.setWord(this.LJIJI.LIZJ());
            this.LIZLLL.setNeedSwitch(false);
            LIZ(CollectionsKt__CollectionsJVMKt.listOf(hotSearchItem));
        } else {
            C1320070kLa c1320070kLa = this.LJIIZILJ;
            LifecycleOwner viewLifecycleOwner = this.LIZ.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            MutableLiveData<HotSearchListResponse> liveData1 = this.LJIILL.A;
            MutableLiveData liveData2 = this.LJIIZILJ.s;
            Function2<HotSearchListResponse, CopyOnWriteArrayList<HotSearchItem>, Unit> function2 = new Function2<HotSearchListResponse, CopyOnWriteArrayList<HotSearchItem>, Unit>() { // from class: com.ss.android.ugc.aweme.hotspot.SpotBottomViewHolder$bindMarquee$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(HotSearchListResponse hotSearchListResponse, CopyOnWriteArrayList<HotSearchItem> copyOnWriteArrayList) {
                    HotSearchItem hotSearchItem2;
                    List<HotSearchItem> arrayList;
                    HotSearchEntity data;
                    HotSearchItem parentWord;
                    CopyOnWriteArrayList<HotSearchItem> relatedWords;
                    HotSearchItem next;
                    String word;
                    HotSearchListResponse hotSearchListResponse2 = hotSearchListResponse;
                    CopyOnWriteArrayList<HotSearchItem> copyOnWriteArrayList2 = copyOnWriteArrayList;
                    String value = this.this$0.LJIILL.v.getValue();
                    Activity activity = ViewUtils.getActivity(this.this$0.LIZJ);
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    String strLIZJ2 = C1319970kLQ.LIZJ((FragmentActivity) activity);
                    if (copyOnWriteArrayList2 != null) {
                        Iterator<HotSearchItem> it = copyOnWriteArrayList2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                HotSearchItem hotSearchItem3 = next;
                                if (TextUtils.equals(hotSearchItem3.getWord(), value)) {
                                    HotSearchItem parentWord2 = hotSearchItem3.getParentWord();
                                    if (parentWord2 != null) {
                                        word = parentWord2.getWord();
                                    } else {
                                        word = null;
                                    }
                                    if (TextUtils.equals(word, strLIZJ2)) {
                                        break;
                                    }
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        hotSearchItem2 = next;
                    } else {
                        hotSearchItem2 = null;
                    }
                    if (!this.this$0.LJIILLIIL.f10430m && hotSearchItem2 != null) {
                        CopyOnWriteArrayList<HotSearchItem> relatedWords2 = hotSearchItem2.getRelatedWords();
                        if (relatedWords2 != null && !relatedWords2.isEmpty()) {
                            if (hotSearchItem2 != null) {
                                relatedWords = hotSearchItem2.getRelatedWords();
                                if (relatedWords != null) {
                                    this.this$0.LIZ(relatedWords);
                                }
                            }
                        } else if (hotSearchItem2 != null && hotSearchItem2.getParentWord() != null && (parentWord = hotSearchItem2.getParentWord()) != null) {
                            relatedWords = parentWord.getRelatedWords();
                            if (relatedWords != null && !relatedWords.isEmpty()) {
                                this.this$0.LIZ(relatedWords);
                            }
                        }
                    }
                    if (hotSearchListResponse2 == null || (data = hotSearchListResponse2.getData()) == null || (arrayList = data.getList()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : arrayList) {
                        if (!TextUtils.equals(((HotSearchItem) obj).getWord(), value)) {
                            arrayList2.add(obj);
                        }
                    }
                    this.this$0.LIZ(arrayList2.subList(0, Math.min(arrayList2.size(), 5)));
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(c1320070kLa, "<this>");
            Intrinsics.checkNotNullParameter(liveData1, "liveData1");
            Intrinsics.checkNotNullParameter(liveData2, "liveData2");
            liveData1.observe(viewLifecycleOwner, new AObjectS63S0200000_1(liveData2, function2, 3));
            liveData2.observe(viewLifecycleOwner, new AObjectS63S0200000_1(liveData1, function2, 4));
        }
        int i = C14HE.LJIIL;
        if (C920003bv.LIZ.LJIIIIZZ) {
            SpotBottomInfoLayout spotBottomInfoLayout = this.LJIIJJI;
            Intrinsics.checkNotNull(spotBottomInfoLayout, "null cannot be cast to non-null type android.widget.LinearLayout");
            spotBottomInfoLayout.setGravity(16);
        } else if (!JxVideoHolderLeftAdapterExp.LIZ(12, this.LJIILLIIL.j.getEventType(), this.LJIILLIIL.j.getTabName(), null)) {
            View view = this.LIZ.getView();
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_p_res_0x7f0a78bb);
            }
            ViewUtils.LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
        }
        int i2 = this.LJJ;
        if (i2 != 58) {
            float f2 = i2 / 58.0f;
            SpotBottomInfoLayout spotBottomInfoLayout2 = this.LJIIJJI;
            Intrinsics.checkNotNullExpressionValue(spotBottomInfoLayout2, "spotBottomInfoLayout");
            int i3 = this.LJJ;
            Lazy lazy = UtilsKt.LIZ;
            UtilsKt.LJI(UnitUtils.dp2px(i3), spotBottomInfoLayout2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.yu4);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            UtilsKt.LJI((int) C085A.LIZ(this.LJJ * f2), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams4) != null) {
                layoutParams3.gravity = 16;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams3);
            }
            UtilsKt.LJI((int) C085A.LIZ(this.LJJ * f2), this.LJ);
            ViewGroup.LayoutParams layoutParams5 = this.LJ.getLayoutParams();
            if ((layoutParams5 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams5) != null) {
                layoutParams2.gravity = 16;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJ, layoutParams2);
            }
            LinearLayout shootBtn = this.LJIIJ;
            Intrinsics.checkNotNullExpressionValue(shootBtn, "shootBtn");
            UtilsKt.LJI((int) C085A.LIZ(this.LJJ * f2), shootBtn);
            ViewGroup.LayoutParams layoutParams6 = this.LJIIJ.getLayoutParams();
            if ((layoutParams6 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams6) != null) {
                layoutParams.gravity = 16;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIJ, layoutParams);
            }
        }
        this.LIZLLL.setLifecycle(this.LIZ.getLifecycle());
        this.LJ.setMQuickChangeViewClickListener(new InterfaceC1215650hdA() { // from class: X.0kLj
            /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
            
                r0 = r9.a;
             */
            /* JADX WARN: Code restructure failed: missing block: B:29:0x0097, code lost:
            
                if (r0 == null) goto L53;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x009d, code lost:
            
                if (r0.isEmpty() != false) goto L53;
             */
            /* JADX WARN: Code restructure failed: missing block: B:32:0x009f, code lost:
            
                r2 = (X.AbstractC1320090kLc) kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull((java.util.List) r9.a);
             */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00a9 A[PHI: r2
              0x00a9: PHI (r2v15 X.0kLc) = (r2v13 X.0kLc), (r2v16 X.0kLc) binds: [B:65:0x01b6, B:33:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC1215650hdA
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onClick() {
                /*
                    Method dump skipped, instructions count: 497
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1320160kLj.onClick():void");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIIJ, new ACListenerS65S0100000_28(this, 40));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIIL, new ACListenerS40S0100000_2(this, 2329));
        this.LJIILL.w.observe(this.LIZ.getViewLifecycleOwner(), new C13460058l(new ALambdaS912S0100000_28(this, 151)));
        this.LJIILL.v.observe(this.LIZ.getViewLifecycleOwner(), new C13460058l(new ALambdaS912S0100000_28(this, 152)));
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && iLargeFontModeServiceLIZ.isLargeFontMode()) {
            f = 1.15f;
        } else {
            f = 1.0f;
        }
        float f3 = 16.0f * f;
        LIZJ().setTextSize(1, Math.round(f3));
        float f4 = 15.0f * f;
        this.LJIIIIZZ.setTextSize((int) UIUtils.dip2Px(this.LIZIZ.b, Math.round(f4)));
        TextView normalTv = this.LJIIIZ;
        Intrinsics.checkNotNullExpressionValue(normalTv, "normalTv");
        normalTv.setTextSize(1, Math.round(f4));
        TextView challengeShootTv = this.LJIILJJIL;
        Intrinsics.checkNotNullExpressionValue(challengeShootTv, "challengeShootTv");
        challengeShootTv.setTextSize(1, Math.round(f * 13.0f));
        float fRound = Math.round(f3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.yu3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        LJI(fRound, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        float fRound2 = Math.round(f3);
        ImageView spotBottomListUpArrow = this.LJIILIIL;
        Intrinsics.checkNotNullExpressionValue(spotBottomListUpArrow, "spotBottomListUpArrow");
        LJI(fRound2, spotBottomListUpArrow);
        final HotSpotMarqueeView marqueeView = this.LJIIIIZZ;
        Intrinsics.checkNotNullExpressionValue(marqueeView, "marqueeView");
        if (!ViewCompat.isAttachedToWindow(marqueeView)) {
            TimonTransmit.android_view_View_removeCallbacks(this.LJIIIIZZ, this.LJJI);
        } else {
            marqueeView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0kLn
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view2) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view2) {
                    marqueeView.removeOnAttachStateChangeListener(this);
                    SpotBottomViewHolder spotBottomViewHolder = this;
                    TimonTransmit.android_view_View_removeCallbacks(spotBottomViewHolder.LJIIIIZZ, spotBottomViewHolder.LJJI);
                }
            });
        }
    }

    public final void LIZ(List<? extends HotSearchItem> spot) {
        Intrinsics.checkNotNullParameter(spot, "spot");
        this.LIZLLL.setList(spot);
        this.LIZLLL.setVisibility(8);
        this.LJJII = 0;
        this.LJIIIZ.addOnLayoutChangeListener(this.LJJIFFI);
        if (!spot.isEmpty()) {
            C1319610kKq c1319610kKq = this.LJIILL;
            Boolean value = c1319610kKq.k.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                c1319610kKq.k.setValue(bool);
            }
        }
        if (spot.size() <= 1 && Intrinsics.areEqual(this.LJIILLIIL.j.getEventType(), "homepage_fresh_topic")) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, null);
            this.LIZJ.setClickable(false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, new ACListenerS65S0100000_28(this, 41));
        }
    }

    public final void LJI(float f, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) UIUtils.dip2Px(this.LIZIZ.b, f);
        layoutParams.height = (int) UIUtils.dip2Px(this.LIZIZ.b, f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public static boolean LJII(HotSearchItem hotSearchItem, JSONObject jSONObject) {
        String mBoardSubType;
        String strOptString;
        List<Integer> wordSubBoard;
        HotSpotBoardTabStruct hotSpotBoardTabStruct;
        if (hotSearchItem != null && (hotSpotBoardTabStruct = hotSearchItem.channelInfo) != null) {
            mBoardSubType = hotSpotBoardTabStruct.getMBoardSubType();
        } else {
            mBoardSubType = null;
        }
        if (Intrinsics.areEqual(mBoardSubType, "hotspot_challenge") || (hotSearchItem != null && (wordSubBoard = hotSearchItem.getWordSubBoard()) != null && wordSubBoard.contains(3))) {
            return true;
        }
        if (jSONObject != null && (strOptString = jSONObject.optString("button_copywriting")) != null && strOptString.equals("拍同款")) {
            return true;
        }
        return false;
    }

    public static void LIZLLL(SpotBottomViewHolder spotBottomViewHolder, boolean z, HotSearchItem hotSearchItem) {
        String str;
        spotBottomViewHolder.getClass();
        if (hotSearchItem != null && !hotSearchItem.isFromNearby()) {
            if (z) {
                str = "trending_words_click";
            } else {
                str = "trending_words_show";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "trending_page");
            eventMapBuilderNewBuilder.appendParam("words_position", 0);
            eventMapBuilderNewBuilder.appendParam("words_source", "trending_page_click_more");
            eventMapBuilderNewBuilder.appendParam("words_content", hotSearchItem.getWord());
            eventMapBuilderNewBuilder.appendParam("group_id", hotSearchItem.getSentenceId());
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.SpotBottomViewHolder", "com.ss.android.ugc.aweme.hotspot.SpotBottomViewHolder", "mobShowOrClick", "(ZLcom/ss/android/ugc/aweme/discover/model/HotSearchItem;I)V", "0");
        }
    }

    /* JADX WARN: Type inference failed for: r0v47, types: [X.0kLo] */
    /* JADX WARN: Type inference failed for: r0v48, types: [X.0kLk] */
    public SpotBottomViewHolder(HotSpotDetailPageFragment parent, C1319820kLB pageContext, SpotBottomInfoLayout itemView) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = parent;
        this.LIZIZ = pageContext;
        this.LIZJ = itemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yvf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZLLL = (HotSpotTextSwitcher) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u_p_res_0x7f0a8bc0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJ = (HotSpotQuickChangeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJFF = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pm7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJI = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 301));
        this.LJIIIIZZ = (HotSpotMarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yva);
        this.LJIIIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yvd);
        this.LJIIJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ktp);
        this.LJIIJJI = (SpotBottomInfoLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yu2);
        this.LJIIL = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yu6);
        this.LJIILIIL = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yu5);
        this.LJIILJJIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1vy_res_0x7f0ab535);
        this.LJIILL = pageContext.h;
        HotSpotMainViewModel hotSpotMainViewModel = pageContext.f;
        this.LJIILLIIL = hotSpotMainViewModel;
        this.LJIIZILJ = pageContext.g;
        this.LJIJ = pageContext.i;
        this.LJIJI = hotSpotMainViewModel.A;
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 302));
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        FragmentActivity activity = parent.getActivity();
        c14he.getClass();
        this.LJJ = C14HE.LJIIIZ(activity);
        this.LJJI = new Runnable() { // from class: X.0kLo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIIZZ.LIZIZ();
            }
        };
        this.LJJIFFI = new View.OnLayoutChangeListener() { // from class: X.0kLk
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                SpotBottomViewHolder spotBottomViewHolder = this.a;
                int i10 = i4 - i2;
                if (i10 != spotBottomViewHolder.LJJII) {
                    spotBottomViewHolder.LJJII = i10;
                    TextPaint paint = spotBottomViewHolder.LJIIIZ.getPaint();
                    String value = spotBottomViewHolder.LJIILL.v.getValue();
                    if (value == null) {
                        value = "";
                    }
                    if (paint.measureText(value) > i10) {
                        spotBottomViewHolder.LJIIIZ.setVisibility(8);
                        spotBottomViewHolder.LJIIIIZZ.setVisibility(0);
                        HotSpotMarqueeView hotSpotMarqueeView = spotBottomViewHolder.LJIIIIZZ;
                        hotSpotMarqueeView.setText(spotBottomViewHolder.LJIILL.v.getValue());
                        hotSpotMarqueeView.setSpeed(33);
                        TimonTransmit.android_view_View_postDelayed(hotSpotMarqueeView, spotBottomViewHolder.LJJI, 5000L);
                        return;
                    }
                    spotBottomViewHolder.LJIIIZ.setVisibility(0);
                    spotBottomViewHolder.LJIIIIZZ.LIZJ();
                    spotBottomViewHolder.LJIIIIZZ.setVisibility(8);
                    spotBottomViewHolder.LJIIIZ.setText(spotBottomViewHolder.LJIILL.v.getValue());
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.base.model.UrlModel r6, java.lang.String r7, java.lang.Integer r8) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.SpotBottomViewHolder.LJFF(com.ss.android.ugc.aweme.base.model.UrlModel, java.lang.String, java.lang.Integer):void");
    }
}

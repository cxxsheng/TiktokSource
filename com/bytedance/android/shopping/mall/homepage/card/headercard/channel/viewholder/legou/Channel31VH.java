package com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.legou;

import X.C0N42;
import X.C0N54;
import X.C0N55;
import X.C0N5N;
import X.C0XNL;
import X.C1461605h5;
import X.C5643021u;
import X.C585190MqY;
import X.C590830Mze;
import X.C591990N3q;
import X.InterfaceC590870Mzi;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.itemview.ItemAnimationController;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.BtmData;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.bytedance.android.shopping.mall.homepage.card.headercard.util.BtmPositionResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes7.dex */
public final class Channel31VH extends ChannelBaseVH implements C0N55, InterfaceC590870Mzi {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f7174m = 0;
    public final C1461605h5 h;
    public final C0N5N i;
    public final SimpleDraweeView j;
    public final Set<Integer> k;
    public final List<ItemAnimationController> l;

    @Override // X.InterfaceC590870Mzi, X.InterfaceC582820Mmj
    public final void LJJLIL() {
    }

    @Override // X.InterfaceC590870Mzi, X.InterfaceC582820Mmj
    public final void LJJIIJZLJL() {
        this.k.clear();
    }

    @Override // X.InterfaceC590870Mzi
    public final void onRelease() {
        Iterator<ItemAnimationController> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.InterfaceC590870Mzi
    public final void G1(View cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH
    public final void h2(ChannelVO channelVO) {
        super.h2(channelVO);
        if (channelVO == null) {
            return;
        }
        String tagUrl = channelVO.getTagUrl();
        int i = 0;
        if (tagUrl != null && tagUrl.length() != 0) {
            C585190MqY.LIZJ(this.j, tagUrl, this.a.k);
        }
        int i2 = 0;
        for (Object obj : this.h.getProductContentList()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((C0N54) obj).LIZ(i2, this.a, channelVO);
            i2 = i3;
        }
        if (!this.a.h) {
            Iterator it = ((ArrayList) this.l).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ((ItemAnimationController) next).LIZIZ(channelVO, i);
                i = i4;
            }
        }
    }

    @Override // X.C0N55
    public final void S0(int i, int i2) {
        BtmPositionResult btmPositionResult;
        int iIntValue;
        ChannelVO channelVO = this.c;
        if (channelVO == null) {
            return;
        }
        C0N54 c0n54 = (C0N54) CollectionsKt___CollectionsKt.getOrNull(this.h.getProductContentList(), i);
        if (c0n54 != null) {
            c0n54.LIZ(i2, this.a, channelVO);
        }
        if (i != i2 && !this.k.contains(Integer.valueOf(i2))) {
            this.k.add(Integer.valueOf(i2));
            if (channelVO.getOriginChannelCardFIndex() != null && r0.intValue() - 1 >= 0) {
                BtmData btmData = this.a.j;
                String componentId = channelVO.getComponentId();
                if (componentId == null) {
                    componentId = "0";
                }
                btmPositionResult = C0N42.LIZ(btmData, false, iIntValue, i2, componentId, 1);
            } else {
                btmPositionResult = new BtmPositionResult(null, null, null);
            }
            this.i.LIZJ(channelVO, btmPositionResult, i2, this.a.b.LIZIZ.getGlobalProps(), null);
        }
    }

    @Override // X.InterfaceC590870Mzi
    public final void P0(Boolean bool, boolean z, boolean z2) {
        ChannelVO channelVO = this.c;
        if (channelVO == null) {
            return;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C591990N3q c591990N3q = C591990N3q.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Channel21VH: ");
        sb.append(z);
        sb.append(", isCacheData:");
        sb.append(bool);
        sb.append(", isFirstShow:");
        sb.append(z2);
        sb.append(", channel id: ");
        sb.append(channelVO.getComponentId());
        ECMallLogUtil.LIZLLL(c591990N3q, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            if (z) {
                ChannelVO.Data data = channelVO.getData();
                if (data != null && data.getAnimation() != null) {
                    Iterator it = ((ArrayList) this.l).iterator();
                    while (it.hasNext()) {
                        ItemAnimationController itemAnimationController = (ItemAnimationController) it.next();
                        CoroutineScope coroutineScope = itemAnimationController.LIZJ;
                        if (coroutineScope == null || !CoroutineScopeKt.isActive(coroutineScope)) {
                            itemAnimationController.LIZJ();
                        }
                    }
                    return;
                }
                return;
            }
            Iterator it2 = ((ArrayList) this.l).iterator();
            while (it2.hasNext()) {
                ((ItemAnimationController) it2.next()).LIZ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Channel31VH(C1461605h5 channelCardView, C590830Mze mallContext, C0N5N action, final Function0<Boolean> function0) {
        View view;
        super(channelCardView, mallContext, action);
        Intrinsics.checkNotNullParameter(channelCardView, "channelCardView");
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        Intrinsics.checkNotNullParameter(action, "action");
        this.h = channelCardView;
        this.i = action;
        this.j = channelCardView.getTitleSdView();
        this.k = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : channelCardView.getProductContentList()) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
            arrayList.add(new ItemAnimationController(this, (View) obj));
        }
        this.l = arrayList;
        for (final C0N54 c0n54 : this.h.getProductContentList()) {
            if ((c0n54 instanceof View) && (view = (View) c0n54) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.legou.Channel31VH$1$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, Channel31VH$1$1.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(Channel31VH$1$1 channel31VH$1$1, View view2) {
                        boolean z;
                        Function0<Boolean> function02 = function0;
                        if (function02 != null && !function02.invoke().booleanValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String simpleName = null;
                        if (!z) {
                            Channel31VH channel31VH = this;
                            int index = c0n54.getIndex();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            int i = ChannelBaseVH.g;
                            channel31VH.i2(index, jCurrentTimeMillis, null);
                            C5643021u.LIZIZ(new ALambdaS833S0100000_2(this, 126));
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(channel31VH$1$1.toString());
                                sb.append(',');
                                if (view2 != null) {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.vie.leg8.Channel31VH$1$1", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_viewholder_legou_Channel31VH$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new View.OnClickListener() { // from class: com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.legou.Channel31VH.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass2.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view2) {
                boolean z;
                Function0<Boolean> function02 = function0;
                if (function02 != null && !function02.invoke().booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                String simpleName = null;
                if (!z) {
                    Channel31VH channel31VH = this;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i = ChannelBaseVH.g;
                    channel31VH.i2(0, jCurrentTimeMillis, null);
                    C5643021u.LIZIZ(new ALambdaS833S0100000_2(this, NitaOptAB.OPEN_ALL));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.vie.leg8.Channel31VH$2", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_viewholder_legou_Channel31VH$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        mallContext.LIZ(this);
        j2(this.j);
    }
}

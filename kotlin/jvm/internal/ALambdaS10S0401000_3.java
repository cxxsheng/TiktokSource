package kotlin.jvm.internal;

import X.AnonymousClass0610;
import X.AnonymousClass0614;
import X.C05GZ;
import X.C1633706Lc;
import X.C2513809mP;
import X.C2556109tE;
import X.InterfaceC1540405tn;
import X.InterfaceC1554905w8;
import X.InterfaceC1558805wl;
import X.InterfaceC1572905z2;
import X.InterfaceC20865516eA;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService;
import com.bytedance.android.livesdk.chatroom.ui.framework.LoadState;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.SubscribeReplayScene;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public class ALambdaS10S0401000_3 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0401000_3 aLambdaS10S0401000_3, Object obj) {
        Object objValueOf;
        Map<Integer, C2556109tE> privilegeInfo;
        C2556109tE c2556109tE;
        C2513809mP c2513809mP;
        Map<Integer, C2556109tE> privilegeInfo2;
        C2556109tE c2556109tE2;
        C2513809mP c2513809mP2;
        int iIntValue;
        Long lValueOf;
        C2556109tE c2556109tESubscribeReplayInfo;
        List episodeGroup = (List) obj;
        Intrinsics.checkNotNullParameter(episodeGroup, "episodeGroup");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(episodeGroup, 10));
        Iterator it = episodeGroup.iterator();
        while (it.hasNext()) {
            List<Episode> listEmptyList = ((EpisodeGroup) it.next()).episodes;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.add(listEmptyList);
        }
        List listFlatten = CollectionsKt__IterablesKt.flatten(arrayList);
        SubscribeReplayScene subscribeReplayScene = (SubscribeReplayScene) aLambdaS10S0401000_3.l3;
        Iterator it2 = listFlatten.iterator();
        while (true) {
            objValueOf = null;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            IMainEpisode iMainEpisode = (IMainEpisode) ((FlexModelBase) next).castToOrNull(IMainEpisode.class);
            if (iMainEpisode != null && (c2556109tESubscribeReplayInfo = iMainEpisode.subscribeReplayInfo()) != null) {
                lValueOf = Long.valueOf(c2556109tESubscribeReplayInfo.a);
            } else {
                lValueOf = null;
            }
            C2556109tE c2556109tELJLZ = subscribeReplayScene.LJLZ();
            if (c2556109tELJLZ != null) {
                objValueOf = Long.valueOf(c2556109tELJLZ.a);
            }
            if (Intrinsics.areEqual(lValueOf, objValueOf)) {
                objValueOf = next;
                break;
            }
        }
        Episode episode = (Episode) objValueOf;
        int iIntValue2 = 0;
        if (episode != null) {
            IMainEpisode iMainEpisode2 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
            if (iMainEpisode2 != null && (privilegeInfo2 = iMainEpisode2.getPrivilegeInfo()) != null && (c2556109tE2 = privilegeInfo2.get(Integer.valueOf(aLambdaS10S0401000_3.i4))) != null && (c2513809mP2 = c2556109tE2.d) != null) {
                Integer num = (Integer) aLambdaS10S0401000_3.l2;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                c2513809mP2.b = iIntValue;
            }
            IMainEpisode iMainEpisode3 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
            if (iMainEpisode3 != null && (privilegeInfo = iMainEpisode3.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(Integer.valueOf(aLambdaS10S0401000_3.i4))) != null && (c2513809mP = c2556109tE.d) != null) {
                Integer num2 = (Integer) aLambdaS10S0401000_3.l0;
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                }
                c2513809mP.c = iIntValue2;
            }
        }
        ((IReplayExternalVideoService) aLambdaS10S0401000_3.l1).refreshItem(((SubscribeReplayScene) aLambdaS10S0401000_3.l3).getDataCenter(), episode);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0401000_3 aLambdaS10S0401000_3, Object obj) {
        boolean z;
        ILinkServiceExternal iLinkServiceExternal;
        View rootView;
        boolean z2;
        View rootView2;
        IRoomSpecificSceneTypeInfo sceneTypeInfo;
        View rootView3;
        View rootView4;
        GestureDetectLayout gestureDetectLayoutXS;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1558805wl interfaceC1558805wl;
        LoadState state = (LoadState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!((Ref.BooleanRef) aLambdaS10S0401000_3.l1).element && state.getValue() >= aLambdaS10S0401000_3.i4) {
            ((Ref.BooleanRef) aLambdaS10S0401000_3.l1).element = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LinkDelegateWidget load widget, target batch is ");
            sb.append(aLambdaS10S0401000_3.i4);
            sb.append(", current batch is ");
            sb.append(state.getValue());
            C1633706Lc.LIZIZ(StringBuilderCache.release(sb));
            AnonymousClass0614 anonymousClass0614 = (AnonymousClass0614) aLambdaS10S0401000_3.l3;
            DataCenter dataCenter = anonymousClass0614.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            Room room = DataCenterExtensionsKt.room(dataCenter);
            final InterfaceC1540405tn interfaceC1540405tn = (InterfaceC1540405tn) aLambdaS10S0401000_3.l2;
            final InterfaceC1554905w8 interfaceC1554905w8 = (InterfaceC1554905w8) aLambdaS10S0401000_3.l0;
            if (aLambdaS10S0401000_3.i4 == LoadState.P0_BEGIN.getValue()) {
                z = true;
            } else {
                z = false;
            }
            LiveMode liveMode = interfaceC1540405tn.getLiveMode();
            AnonymousClass0610 anonymousClass0610CreateRevMultiControlWidget = null;
            GestureDetectLayout gestureDetectLayout = null;
            anonymousClass0610CreateRevMultiControlWidget = null;
            ViewGroup viewGroup = null;
            anonymousClass0610CreateRevMultiControlWidget = null;
            ViewGroup viewGroup2 = null;
            anonymousClass0610CreateRevMultiControlWidget = null;
            anonymousClass0610CreateRevMultiControlWidget = null;
            anonymousClass0610CreateRevMultiControlWidget = null;
            ViewGroup viewGroup3 = null;
            anonymousClass0610CreateRevMultiControlWidget = null;
            if (interfaceC1540405tn.isAudiencePortrait() && (liveMode == LiveMode.VIDEO || liveMode == LiveMode.AUDIO || liveMode == LiveMode.SCREEN_RECORD)) {
                ILinkServiceExternal iLinkServiceExternal2 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal2 != null) {
                    InterfaceC1558805wl interfaceC1558805wlOR = interfaceC1540405tn.oR();
                    if (interfaceC1558805wlOR != null) {
                        rootView4 = interfaceC1558805wlOR.getRootView();
                    } else {
                        rootView4 = null;
                    }
                    boolean z3 = rootView4 instanceof ViewGroup;
                    InterfaceC20865516eA interfaceC20865516eA = new InterfaceC20865516eA() { // from class: X.061E
                        @Override // X.InterfaceC20865516eA
                        public final C20993716yq getLiveVideoClientFactory() {
                            InterfaceC316240CLb liveVideoClientFactory = interfaceC1540405tn.getLiveVideoClientFactory();
                            if (liveVideoClientFactory != null) {
                                return new C20993716yq(liveVideoClientFactory);
                            }
                            return null;
                        }

                        @Override // X.InterfaceC20865516eA
                        public final void LIZ(LiveWidget liveWidget) {
                            interfaceC1554905w8.k10(liveWidget);
                        }

                        @Override // X.InterfaceC20865516eA
                        public final void LIZIZ(Widget widget) {
                            if (widget == null) {
                                return;
                            }
                            interfaceC1554905w8.Uf0(R.id.rnj, widget, false, false);
                        }
                    };
                    LayerContext componentContext = anonymousClass0614.getComponentContext();
                    if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null && (interfaceC1558805wl = (InterfaceC1558805wl) interfaceC1572905z2LIZ.getAbility(InterfaceC1558805wl.class)) != null) {
                        gestureDetectLayoutXS = interfaceC1558805wl.XS();
                    } else {
                        gestureDetectLayoutXS = null;
                    }
                    if (gestureDetectLayoutXS instanceof ViewGroup) {
                        gestureDetectLayout = gestureDetectLayoutXS;
                    }
                    anonymousClass0610CreateRevMultiControlWidget = iLinkServiceExternal2.createRevMultiControlWidget(interfaceC20865516eA, gestureDetectLayout, Boolean.FALSE, z);
                }
            } else if (interfaceC1540405tn.isAudiencePortrait() && liveMode == LiveMode.THIRD_PARTY) {
                ILinkServiceExternal iLinkServiceExternal3 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal3 != null) {
                    InterfaceC1558805wl interfaceC1558805wlOR2 = interfaceC1540405tn.oR();
                    if (interfaceC1558805wlOR2 != null) {
                        rootView3 = interfaceC1558805wlOR2.getRootView();
                    } else {
                        rootView3 = null;
                    }
                    if (rootView3 instanceof ViewGroup) {
                        viewGroup = (ViewGroup) rootView3;
                    }
                    anonymousClass0610CreateRevMultiControlWidget = iLinkServiceExternal3.createRevMultiControlWidget(new InterfaceC20865516eA() { // from class: X.061F
                        @Override // X.InterfaceC20865516eA
                        public final C20993716yq getLiveVideoClientFactory() {
                            InterfaceC316240CLb liveVideoClientFactory = interfaceC1540405tn.getLiveVideoClientFactory();
                            if (liveVideoClientFactory != null) {
                                return new C20993716yq(liveVideoClientFactory);
                            }
                            return null;
                        }

                        @Override // X.InterfaceC20865516eA
                        public final void LIZ(LiveWidget liveWidget) {
                            interfaceC1554905w8.k10(liveWidget);
                        }

                        @Override // X.InterfaceC20865516eA
                        public final void LIZIZ(Widget widget) {
                            if (widget == null) {
                                return;
                            }
                            interfaceC1554905w8.Uf0(R.id.rnj, widget, false, false);
                        }
                    }, viewGroup, Boolean.FALSE, z);
                }
            } else if (interfaceC1540405tn.isAudienceLandscape() && (liveMode == LiveMode.THIRD_PARTY || liveMode == LiveMode.SCREEN_RECORD || ((sceneTypeInfo = room.getSceneTypeInfo()) != null && sceneTypeInfo.isLandscapeVerticalRoom() == 1 && liveMode != LiveMode.MEDIA))) {
                ILinkServiceExternal iLinkServiceExternal4 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal4 != null) {
                    InterfaceC1558805wl interfaceC1558805wlOR3 = interfaceC1540405tn.oR();
                    if (interfaceC1558805wlOR3 != null) {
                        rootView2 = interfaceC1558805wlOR3.getRootView();
                    } else {
                        rootView2 = null;
                    }
                    if (rootView2 instanceof ViewGroup) {
                        viewGroup2 = (ViewGroup) rootView2;
                    }
                    anonymousClass0610CreateRevMultiControlWidget = iLinkServiceExternal4.createRevMultiControlWidget(new InterfaceC20865516eA() { // from class: X.061D
                        @Override // X.InterfaceC20865516eA
                        public final C20993716yq getLiveVideoClientFactory() {
                            InterfaceC316240CLb liveVideoClientFactory = interfaceC1540405tn.getLiveVideoClientFactory();
                            if (liveVideoClientFactory != null) {
                                return new C20993716yq(liveVideoClientFactory);
                            }
                            return null;
                        }

                        @Override // X.InterfaceC20865516eA
                        public final void LIZ(LiveWidget liveWidget) {
                            interfaceC1554905w8.k10(liveWidget);
                        }

                        @Override // X.InterfaceC20865516eA
                        public final void LIZIZ(Widget widget) {
                            if (widget == null) {
                                return;
                            }
                            interfaceC1554905w8.Uf0(R.id.rnj, widget, false, false);
                        }
                    }, viewGroup2, Boolean.FALSE, false);
                }
            } else if (interfaceC1540405tn.LP0() && ((liveMode == LiveMode.VIDEO || liveMode == LiveMode.AUDIO || (liveMode == LiveMode.SCREEN_RECORD && C05GZ.LIZ.getValue().booleanValue())) && (iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)) != null)) {
                InterfaceC1558805wl interfaceC1558805wlOR4 = interfaceC1540405tn.oR();
                if (interfaceC1558805wlOR4 != null) {
                    rootView = interfaceC1558805wlOR4.getRootView();
                } else {
                    rootView = null;
                }
                if (rootView instanceof ViewGroup) {
                    viewGroup3 = (ViewGroup) rootView;
                }
                Bundle bundleD70 = interfaceC1540405tn.D70();
                if (bundleD70 != null) {
                    z2 = bundleD70.getBoolean("data_live_has_continue_room_data", false);
                } else {
                    z2 = false;
                }
                anonymousClass0610CreateRevMultiControlWidget = iLinkServiceExternal.createRevMultiControlWidget(new InterfaceC20865516eA() { // from class: X.061C
                    @Override // X.InterfaceC20865516eA
                    public final C20993716yq getLiveVideoClientFactory() {
                        InterfaceC316240CLb liveVideoClientFactory = interfaceC1540405tn.getLiveVideoClientFactory();
                        if (liveVideoClientFactory != null) {
                            return new C20993716yq(liveVideoClientFactory);
                        }
                        return null;
                    }

                    @Override // X.InterfaceC20865516eA
                    public final void LIZ(LiveWidget liveWidget) {
                        interfaceC1554905w8.k10(liveWidget);
                    }

                    @Override // X.InterfaceC20865516eA
                    public final void LIZIZ(Widget widget) {
                        if (widget == null) {
                            return;
                        }
                        interfaceC1554905w8.Uf0(R.id.rnj, widget, false, false);
                    }
                }, viewGroup3, Boolean.valueOf(z2), false);
            }
            anonymousClass0614.a = anonymousClass0610CreateRevMultiControlWidget;
            ((AnonymousClass0614) aLambdaS10S0401000_3.l3).Ig();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0401000_3(int i, Integer num, Integer num2, IReplayExternalVideoService iReplayExternalVideoService, SubscribeReplayScene subscribeReplayScene, int i2) {
        super(1);
        this.$t = i2;
        this.i4 = i;
        this.l2 = num;
        this.l0 = num2;
        this.l1 = iReplayExternalVideoService;
        this.l3 = subscribeReplayScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0401000_3(Ref.BooleanRef booleanRef, int i, AnonymousClass0614 anonymousClass0614, InterfaceC1540405tn interfaceC1540405tn, InterfaceC1554905w8 interfaceC1554905w8, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = booleanRef;
        this.i4 = i;
        this.l3 = anonymousClass0614;
        this.l2 = interfaceC1540405tn;
        this.l0 = interfaceC1554905w8;
    }
}

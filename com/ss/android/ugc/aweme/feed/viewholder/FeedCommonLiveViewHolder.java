package com.ss.android.ugc.aweme.feed.viewholder;

import X.C06IB;
import X.C06IC;
import X.C06IE;
import X.C06Y4;
import X.C0QFW;
import X.C0ZSD;
import X.C0ZVG;
import X.C0ZVH;
import X.C0ZVK;
import X.C1627510sLS;
import X.C1641306Oa;
import X.C1666606Xt;
import X.C904290ZSu;
import X.C908190ZdG;
import X.C909390ZfC;
import X.C916330ZqO;
import X.C916650Zqu;
import X.C916660Zqv;
import X.C916680Zqx;
import X.C916910ZrK;
import X.C917130Zrg;
import X.C917160Zrj;
import X.C920120ZwV;
import X.C920130ZwW;
import X.C926100a69;
import X.InterfaceC916120Zq3;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IWidgetLiveService;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import com.bytedance.livesdk.preview.viewmodel.PreviewViewHolderType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.viewholder.preload.LivePreviewWidgetPreloadHelper;
import com.ss.android.ugc.aweme.feed.viewmodel.FeedLiveTreasureViewModel;
import com.ss.android.ugc.aweme.feed.widget.interactwidget.PreviewInteractGroupWidget;
import com.ss.android.ugc.aweme.feed.widget.widgetgroup.PreviewLayerRootAreaWidget;
import com.ss.android.ugc.aweme.live.preload.TriggerType;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class FeedCommonLiveViewHolder extends BaseCommonLiveViewHolder {
    public final VideoViewHolderProducerParams u;

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder
    public final void LJIJI(Function1<? super Class<? extends VHWidget>, Unit> registerFun) {
        Intrinsics.checkNotNullParameter(registerFun, "registerFun");
        registerFun.invoke(PreviewLayerRootAreaWidget.class);
        if (!C916650Zqu.LIZ) {
            registerFun.invoke(C916680Zqx.class);
            registerFun.invoke(C917160Zrj.class);
            registerFun.invoke(C916660Zqv.class);
            registerFun.invoke(C917130Zrg.class);
            registerFun.invoke(C926100a69.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder
    public final void LJIILLIIL(Function1<? super Class<? extends C1627510sLS>, Unit> registerFun) {
        Intrinsics.checkNotNullParameter(registerFun, "registerFun");
        registerFun.invoke(C0ZVG.class);
        registerFun.invoke(FeedLiveTreasureViewModel.class);
        registerFun.invoke(C0ZVH.class);
        registerFun.invoke(C916910ZrK.class);
        registerFun.invoke(C904290ZSu.class);
        registerFun.invoke(C0ZVK.class);
        registerFun.invoke(C0QFW.class);
        registerFun.invoke(C909390ZfC.class);
        registerFun.invoke(C908190ZdG.class);
        registerFun.invoke(C1666606Xt.class);
        registerFun.invoke(C916330ZqO.class);
        registerFun.invoke(C1641306Oa.class);
        registerFun.invoke(C0ZSD.class);
        registerFun.invoke(C06Y4.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    public FeedCommonLiveViewHolder(VideoViewHolderProducerParams params) {
        String str;
        super(params.LIZ, params.LJ, params.LIZJ);
        Intrinsics.checkNotNullParameter(params, "params");
        this.u = params;
        LivePreviewWidgetPreloadHelper livePreviewWidgetPreloadHelper = LivePreviewWidgetPreloadHelper.LIZ;
        TriggerType triggerType = TriggerType.HOLDER_INIT;
        livePreviewWidgetPreloadHelper.getClass();
        LivePreviewWidgetPreloadHelper.LIZJ(triggerType, 0);
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null) {
            c920120ZwV.z = params.LJ;
            String str2 = params.LJIIIIZZ;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c920120ZwV.j = str2;
            c920120ZwV.L1 = params.LIZJ;
            c920120ZwV.V1 = this.o;
            c920120ZwV.T1 = this.n;
            c920120ZwV.b2 = this.a;
            c920120ZwV.H0 = params.LJI.LIZ();
            c920120ZwV.u2 = params;
            c920120ZwV.g2 = this;
            HashMap<String, String> extra = params.LIZLLL.getFeedParamP().getExtra();
            c920120ZwV.p1 = (extra == null || (str = extra.get("feed_params_tab_label")) == null) ? "" : str;
            PreviewViewHolderType previewViewHolderType = PreviewViewHolderType.FeedCommonLiveViewHolder;
            Intrinsics.checkNotNullParameter(previewViewHolderType, "<set-?>");
            c920120ZwV.x1 = previewViewHolderType;
            c920120ZwV.v2 = this;
        }
        LJIIJJI();
        ServiceManager.LJIIIIZZ(InterfaceC916120Zq3.class, new Callable() { // from class: X.0Zq1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new InterfaceC916120Zq3() { // from class: X.0Zq0
                    @Override // X.InterfaceC916120Zq3
                    public final void LLFFF(Bundle bundle, Map<String, String> param) {
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        Intrinsics.checkNotNullParameter(param, "param");
                        C909400ZfD.LIZIZ(bundle, param);
                    }

                    @Override // X.InterfaceC916120Zq3
                    public final void LLJJIJIIJIL(Bundle bundle, Bundle bundle2) {
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        C909400ZfD.LIZ(bundle, bundle2);
                    }

                    @Override // X.InterfaceC916120Zq3
                    public final void LJJJJLL(String str3, HashMap extra2, String enterFrom, Room room) {
                        String idStr;
                        Room room2;
                        Room room3;
                        User owner;
                        Intrinsics.checkNotNullParameter(extra2, "extra");
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from_merge", enterFrom);
                        eventMapBuilderNewBuilder.appendParam("action_type", "click");
                        Long lValueOf = null;
                        if (room != null && (room3 = AwemeUtilsKt.toRoom(room)) != null && (owner = room3.getOwner()) != null) {
                            idStr = owner.getIdStr();
                        } else {
                            idStr = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("anchor_id", idStr);
                        if (room != null && (room2 = AwemeUtilsKt.toRoom(room)) != null) {
                            lValueOf = Long.valueOf(room2.getId());
                        }
                        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
                        eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
                        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) extra2);
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, mapBuilder, "com.ss.android.ugc.aweme.live.MergeWidgetHostServiceImpl", "com.ss.android.ugc.aweme.live.MergeWidgetHostServiceImpl", "previewMobAction", "(Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Lcom/bytedance/android/livesdkapi/depend/model/live/IRoom;)V", "0");
                        if (str3 != null) {
                            C19512111Fk.LIZIZ.recordLiveComponentAction(str3, mapBuilder);
                        }
                    }
                };
            }
        });
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder
    public final void LJIIZILJ(Function3<? super FrameLayout, ? super Map<LayerIndex, Integer>, ? super LayerDescriptorList, Unit> registerAction) {
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
        if (!C916650Zqu.LIZ) {
            return;
        }
        LayerDescriptorList layerDescriptorList = new LayerDescriptorList();
        layerDescriptorList.add(new C06IC<C06IE>() { // from class: X.06Js
            @Override // X.InterfaceC1631006Kb
            public final boolean loadAsync() {
                return false;
            }

            @Override // X.C06IC, X.InterfaceC1631006Kb
            public final InterfaceC1629306Jk<? extends LayerContext> widgetFactory() {
                return new InterfaceC1629306Jk<C06IE>() { // from class: X.06Jr
                    @Override // X.InterfaceC1629306Jk
                    public final AbsMergeWidget LIZ(LayerContext layerContext) {
                        AbsMergeWidget barrageWidget;
                        IWidgetLiveService widgetLiveService;
                        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                        Lazy lazy = ServiceCache.LIZ;
                        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
                        if (liveService != null && (widgetLiveService = liveService.getWidgetLiveService()) != null) {
                            barrageWidget = widgetLiveService.getBarrageWidget();
                        } else {
                            barrageWidget = null;
                        }
                        ALogger.i("LivePreviewDanmakuUtil", "create live preview barrage widget");
                        return barrageWidget;
                    }
                };
            }

            @Override // X.InterfaceC1631006Kb
            public final Class<? extends AbsMergeWidget> LIZIZ() {
                IWidgetLiveService widgetLiveService;
                Class<? extends AbsMergeWidget> barrageWidgetClass;
                ALogger.e("LivePreviewDanmakuUtil", "LivePreviewZDanmakuWidgetDescriptor, get defalut class");
                Lazy lazy = ServiceCache.LIZ;
                ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
                if (liveService != null && (widgetLiveService = liveService.getWidgetLiveService()) != null && (barrageWidgetClass = widgetLiveService.getBarrageWidgetClass()) != null) {
                    return barrageWidgetClass;
                }
                return C06K5.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_3;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                C06IE layerContext2 = (C06IE) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.LJ.LJIILJJIL;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return C15961066q.LIZ();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                boolean zLJFF = C06K4.LIZ().LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LivePreviewZDanmakuWidgetDescriptor.canLoad: ");
                sb.append(zLJFF);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALogger.i("LivePreviewDanmakuUtil", msg);
                return zLJFF;
            }
        });
        layerDescriptorList.add(new C06IC<C06IE>() { // from class: X.06Jw
            @Override // X.InterfaceC1631006Kb
            public final Class<? extends AbsMergeWidget> LIZIZ() {
                return C917130Zrg.class;
            }

            @Override // X.InterfaceC1631006Kb
            public final boolean loadAsync() {
                if (C927840a8x.LIZ() != null) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_3;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                C06IE layerContext2 = (C06IE) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.LJ.LJIILIIL;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return new ElementConstraint(-1.0f, -1.0f);
            }
        });
        layerDescriptorList.add(new C06IC<C06IE>() { // from class: X.06Jl
            @Override // X.InterfaceC1631006Kb
            public final boolean loadAsync() {
                return false;
            }

            @Override // X.InterfaceC1631006Kb
            public final Class<? extends AbsMergeWidget> LIZIZ() {
                return C926100a69.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_3;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                C06IE layerContext2 = (C06IE) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.LJ.LJIILL;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return new ElementConstraint(-1.0f, -1.0f);
            }
        });
        layerDescriptorList.add(new C06IC<C06IE>() { // from class: X.06K0
            @Override // X.InterfaceC1631006Kb
            public final Class<? extends AbsMergeWidget> LIZIZ() {
                return C916680Zqx.class;
            }

            @Override // X.InterfaceC1631006Kb
            public final boolean loadAsync() {
                if (C927840a8x.LIZ() != null) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_1;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                C06IE layerContext2 = (C06IE) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.LJ.LIZJ;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return new ElementConstraint(-1.0f, -1.0f);
            }
        });
        layerDescriptorList.add(new C06IC<C06IE>() { // from class: X.06Jz
            @Override // X.InterfaceC1631006Kb
            public final Class<? extends AbsMergeWidget> LIZIZ() {
                return C916640Zqt.class;
            }

            @Override // X.InterfaceC1631006Kb
            public final boolean loadAsync() {
                if (C927840a8x.LIZ() != null) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_1;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                C06IE layerContext2 = (C06IE) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.LJ.LIZLLL;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return new ElementConstraint(-1.0f, -1.0f);
            }
        });
        layerDescriptorList.add(new C06IB<C06IE>() { // from class: X.06K1
            @Override // X.InterfaceC1631006Kb
            public final Class<? extends AbsMergeWidget> LIZIZ() {
                return C917160Zrj.class;
            }

            @Override // X.C06IB, X.InterfaceC1631006Kb
            public final boolean loadAsync() {
                if (C927840a8x.LIZ() != null) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return true;
            }

            @Override // X.C06IB, com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_SERVICE;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                C06IE layerContext2 = (C06IE) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.LJ.LIZ;
            }

            @Override // X.C06IB, com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return new ElementConstraint(-1.0f, -1.0f);
            }
        });
        layerDescriptorList.add(new C06IC<C06IE>() { // from class: X.06K2
            @Override // X.C06IC, X.InterfaceC1631006Kb
            public final boolean needBuildContainer() {
                return false;
            }

            @Override // X.InterfaceC1631006Kb
            public final Class<? extends AbsMergeWidget> LIZIZ() {
                return C916660Zqv.class;
            }

            @Override // X.InterfaceC1631006Kb
            public final boolean loadAsync() {
                if (C927840a8x.LIZ() != null) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_2;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                C06IE layerContext2 = (C06IE) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.LJ.LJ;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return new ElementConstraint(-1.0f, -1.0f);
            }
        });
        layerDescriptorList.add(new C06IC<C06IE>() { // from class: X.06Jv
            @Override // X.InterfaceC1631006Kb
            public final Class<? extends AbsMergeWidget> LIZIZ() {
                return C916670Zqw.class;
            }

            @Override // X.InterfaceC1631006Kb
            public final boolean loadAsync() {
                if (C927840a8x.LIZ() != null) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_2;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                C06IE layerContext2 = (C06IE) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.LJ.LJII;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                ElementConstraint elementConstraint = new ElementConstraint(-1.0f, -2.0f);
                elementConstraint.LIZ(ElementType.LIZLLL, null);
                return elementConstraint;
            }
        });
        layerDescriptorList.add(new C06IC<C06IE>() { // from class: X.06Jt
            @Override // X.InterfaceC1631006Kb
            public final Class<? extends AbsMergeWidget> LIZIZ() {
                return C916690Zqy.class;
            }

            @Override // X.InterfaceC1631006Kb
            public final boolean loadAsync() {
                if (C927840a8x.LIZ() != null) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_2;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                C06IE layerContext2 = (C06IE) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.LJ.LJFF;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                C06IE layerContext2 = (C06IE) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                ElementConstraint elementConstraint = new ElementConstraint(0.0f, -2.0f);
                elementConstraint.LIZIZ(layerContext2.LJ.LJII, null);
                elementConstraint.LJI(ElementType.LIZLLL, null);
                elementConstraint.LJIIIIZZ(layerContext2.LJ.LJI, null);
                return elementConstraint;
            }
        });
        layerDescriptorList.add(new C06IC<C06IE>() { // from class: X.06Ju
            @Override // X.InterfaceC1631006Kb
            public final Class<? extends AbsMergeWidget> LIZIZ() {
                return C917270Zru.class;
            }

            @Override // X.InterfaceC1631006Kb
            public final boolean loadAsync() {
                if (C927840a8x.LIZ() != null) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_2;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                C06IE layerContext2 = (C06IE) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.LJ.LJI;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                C06IE layerContext2 = (C06IE) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
                elementConstraint.LIZIZ(layerContext2.LJ.LJII, null);
                elementConstraint.LJIIIZ(ElementType.LIZLLL, null);
                return elementConstraint;
            }
        });
        layerDescriptorList.add(new C06IB<C06IE>() { // from class: X.06Jy
            @Override // X.InterfaceC1631006Kb
            public final Class<? extends AbsMergeWidget> LIZIZ() {
                IWidgetLiveService widgetLiveService;
                Class<? extends AbsMergeWidget> iInteractivityResourceServiceWidget;
                Lazy lazy = ServiceCache.LIZ;
                ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
                if (liveService != null && (widgetLiveService = liveService.getWidgetLiveService()) != null && (iInteractivityResourceServiceWidget = widgetLiveService.getIInteractivityResourceServiceWidget()) != null) {
                    return iInteractivityResourceServiceWidget;
                }
                return C06K5.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return PreviewInteractGroupWidget.p.getEnable();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                C06IE layerContext2 = (C06IE) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.LJ.LIZIZ;
            }
        });
        layerDescriptorList.add(new C06IC<C06IE>() { // from class: X.06Jx
            @Override // X.InterfaceC1631006Kb
            public final boolean loadAsync() {
                return false;
            }

            @Override // X.InterfaceC1631006Kb
            public final Class<? extends AbsMergeWidget> LIZIZ() {
                IWidgetLiveService widgetLiveService;
                Class<? extends AbsMergeWidget> diggWidget;
                ALogger.i("preview_digg", "LivePreviewDiggWidgetDescriptor, getElementClass");
                Lazy lazy = ServiceCache.LIZ;
                ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
                if (liveService != null && (widgetLiveService = liveService.getWidgetLiveService()) != null && (diggWidget = widgetLiveService.getDiggWidget()) != null) {
                    return diggWidget;
                }
                return C06K5.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_2;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return PreviewInteractGroupWidget.p.getEnable();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                C06IE layerContext2 = (C06IE) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.LJ.LJIIL;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return C15961066q.LIZ();
            }
        });
        if (C920130ZwW.LIZ) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C06IC<C06IE>() { // from class: X.06Jp
                @Override // X.InterfaceC1631006Kb
                public final boolean loadAsync() {
                    return false;
                }

                @Override // X.InterfaceC1631006Kb
                public final Class<? extends AbsMergeWidget> LIZIZ() {
                    IWidgetLiveService widgetLiveService;
                    Lazy lazy = ServiceCache.LIZ;
                    ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
                    if (liveService != null && (widgetLiveService = liveService.getWidgetLiveService()) != null) {
                        return widgetLiveService.getPreviewMsgWinBottomRightWidget();
                    }
                    return null;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final boolean LJIILL(LayerContext layerContext) {
                    Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                    return true;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                    Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                    return LayerIndex.INDEX_2;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final ElementType LJIILLIIL(LayerContext layerContext) {
                    C06IE layerContext2 = (C06IE) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    return layerContext2.LJ.LJIIJ;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
                public final ElementConstraint LJIJI(LayerContext layerContext) {
                    C06IE layerContext2 = (C06IE) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
                    ElementConstraint.Side side = ElementConstraint.Side.RIGHT;
                    elementConstraint.LJ(side, side, 10.0f);
                    elementConstraint.LIZIZ(layerContext2.LJ.LJII, AFLambdaS355S0000000_3.get$arr$(673));
                    return elementConstraint;
                }
            });
            arrayList.add(new C06IC<C06IE>() { // from class: X.06Jm
                @Override // X.InterfaceC1631006Kb
                public final boolean loadAsync() {
                    return false;
                }

                @Override // X.InterfaceC1631006Kb
                public final Class<? extends AbsMergeWidget> LIZIZ() {
                    IWidgetLiveService widgetLiveService;
                    Lazy lazy = ServiceCache.LIZ;
                    ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
                    if (liveService != null && (widgetLiveService = liveService.getWidgetLiveService()) != null) {
                        return widgetLiveService.getToolBarWidget();
                    }
                    return null;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final boolean LJIILL(LayerContext layerContext) {
                    Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                    return true;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                    Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                    return LayerIndex.INDEX_2;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final ElementType LJIILLIIL(LayerContext layerContext) {
                    C06IE layerContext2 = (C06IE) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    return layerContext2.LJ.LJIIJJI;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
                public final ElementConstraint LJIJI(LayerContext layerContext) {
                    C06IE layerContext2 = (C06IE) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    ElementConstraint elementConstraint = new ElementConstraint(0.0f, 3);
                    ElementConstraint.Side side = ElementConstraint.Side.BOTTOM;
                    elementConstraint.LJ(side, side, 12.0f);
                    elementConstraint.LIZJ(ElementConstraint.Side.RIGHT, layerContext2.LJ.LJI, ElementConstraint.Side.LEFT, 12.0f);
                    return elementConstraint;
                }
            });
            arrayList.add(new C06IC<C06IE>() { // from class: X.06Jj
                @Override // X.InterfaceC1631006Kb
                public final boolean loadAsync() {
                    return false;
                }

                @Override // X.InterfaceC1631006Kb
                public final Class<? extends AbsMergeWidget> LIZIZ() {
                    return C922490a0K.class;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final boolean LJIILL(LayerContext layerContext) {
                    Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                    return true;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                    Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                    return LayerIndex.INDEX_2;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final ElementType LJIILLIIL(LayerContext layerContext) {
                    C06IE layerContext2 = (C06IE) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    return layerContext2.LJ.LJIIIIZZ;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
                public final ElementConstraint LJIJI(LayerContext layerContext) {
                    C06IE layerContext2 = (C06IE) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    ElementConstraint elementConstraint = new ElementConstraint(0.0f, -2.0f);
                    ElementConstraint.Side side = ElementConstraint.Side.BOTTOM;
                    elementConstraint.LJ(side, side, 4.0f);
                    ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
                    ElementType elementType = layerContext2.LJ.LJIIJJI;
                    ElementConstraint.Side side3 = ElementConstraint.Side.LEFT;
                    elementConstraint.LIZJ(side2, elementType, side3, 0.0f);
                    elementConstraint.LJ(side3, side3, 0.0f);
                    return elementConstraint;
                }
            });
            arrayList.add(new C06IC<C06IE>() { // from class: X.06Jo
                @Override // X.InterfaceC1631006Kb
                public final boolean loadAsync() {
                    return false;
                }

                @Override // X.C06IC, X.InterfaceC1631006Kb
                public final InterfaceC1629306Jk<? extends LayerContext> widgetFactory() {
                    return new InterfaceC1629306Jk<C06IE>() { // from class: X.06Jn
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.InterfaceC1629306Jk
                        public final AbsMergeWidget LIZ(LayerContext layerContext) {
                            IWidgetLiveService widgetLiveService;
                            AbsMergeWidget cardPlaceWidgetInstance;
                            InterfaceC1939807c1 interfaceC1939807c1;
                            IComponentsAlign iComponentsAlign;
                            C06IE layerContext2 = (C06IE) layerContext;
                            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                            Lazy lazy = ServiceCache.LIZ;
                            ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
                            AbsMergeWidget absMergeWidget = null;
                            if (liveService != null && (widgetLiveService = liveService.getWidgetLiveService()) != null && (cardPlaceWidgetInstance = widgetLiveService.getCardPlaceWidgetInstance()) != 0) {
                                if ((cardPlaceWidgetInstance instanceof InterfaceC1939807c1) && (interfaceC1939807c1 = (InterfaceC1939807c1) cardPlaceWidgetInstance) != null && (iComponentsAlign = layerContext2.LJI) != null) {
                                    iComponentsAlign.addPlaceHolderWidget(layerContext2.LJFF, layerContext2.LIZLLL, C1614906Dw.LIZ, interfaceC1939807c1);
                                }
                                absMergeWidget = cardPlaceWidgetInstance;
                            }
                            ALogger.i("widgetFactory", "newWidget");
                            return absMergeWidget;
                        }
                    };
                }

                @Override // X.InterfaceC1631006Kb
                public final Class<? extends AbsMergeWidget> LIZIZ() {
                    IWidgetLiveService widgetLiveService;
                    Lazy lazy = ServiceCache.LIZ;
                    ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
                    if (liveService != null && (widgetLiveService = liveService.getWidgetLiveService()) != null) {
                        return widgetLiveService.getCardPlaceWidget();
                    }
                    return null;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final boolean LJIILL(LayerContext layerContext) {
                    Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                    return true;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                    Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                    return LayerIndex.INDEX_2;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final ElementType LJIILLIIL(LayerContext layerContext) {
                    C06IE layerContext2 = (C06IE) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    return layerContext2.LJ.LJIIIZ;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
                public final ElementConstraint LJIJI(LayerContext layerContext) {
                    C06IE layerContext2 = (C06IE) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
                    ElementConstraint.Side side = ElementConstraint.Side.RIGHT;
                    elementConstraint.LJ(side, side, 10.0f);
                    elementConstraint.LIZIZ(layerContext2.LJ.LJII, AFLambdaS355S0000000_3.get$arr$(674));
                    return elementConstraint;
                }
            });
            layerDescriptorList.addAll(arrayList);
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(LayerIndex.INDEX_2, Integer.valueOf(R.id.ug2)));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.u.LIZ, R.id.i1b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        registerAction.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, mapMutableMapOf, layerDescriptorList);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f A[PHI: r5
      0x008f: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String), (r5v3 java.lang.String) binds: [B:26:0x008c, B:8:0x0020, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.Aweme r10) {
        /*
            r9 = this;
            super.bind(r10)
            java.lang.String r3 = "feed"
            java.lang.String r4 = "bind"
            r2 = 0
            if (r10 == 0) goto L8b
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r10)
            if (r0 == 0) goto L8b
            long r0 = r0.getRoomId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r5 = r0.toString()
        L1c:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r10)
            if (r0 == 0) goto L8f
            com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
            if (r0 == 0) goto L8f
            java.lang.String r6 = r0.getNickName()
        L2c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "VH-"
            r1.append(r0)
            int r0 = r9.hashCode()
            r1.append(r0)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "enter_from_merge="
            r1.append(r0)
            X.0ZwV r0 = r9.j
            if (r0 == 0) goto L4f
            java.lang.String r2 = r0.j
        L4f:
            r1.append(r2)
            java.lang.String r0 = ", enter_method=live_cell"
            r1.append(r0)
            java.lang.String r8 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.livesdkapi.depend.log.LiveFeedMainMonitor.printFeedLog(r3, r4, r5, r6, r7, r8)
            java.lang.Class<X.0a5L> r0 = X.InterfaceC925600a5L.class
            X.0698 r2 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZIZ(r0)
            X.0a5L r2 = (X.InterfaceC925600a5L) r2
            if (r2 == 0) goto L77
            com.bytedance.android.livesdkapi.model.PreviewWormholeConfig r1 = new com.bytedance.android.livesdkapi.model.PreviewWormholeConfig
            r1.<init>()
            java.lang.String r0 = "live_preview_wormhole_config"
            java.lang.Object r0 = r2.getLiveSettingValue(r0, r1)
            com.bytedance.android.livesdkapi.model.PreviewWormholeConfig r0 = (com.bytedance.android.livesdkapi.model.PreviewWormholeConfig) r0
            if (r0 != 0) goto L7c
        L77:
            com.bytedance.android.livesdkapi.model.PreviewWormholeConfig r0 = new com.bytedance.android.livesdkapi.model.PreviewWormholeConfig
            r0.<init>()
        L7c:
            boolean r0 = r0.mEnable
            if (r0 != 0) goto L85
            X.0a5p r0 = r9.f
            r0.LJJIIJ()
        L85:
            X.0a5p r0 = r9.f
            r0.LIZIZ()
            return
        L8b:
            r5 = r2
            if (r10 == 0) goto L8f
            goto L1c
        L8f:
            r6 = r2
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.viewholder.FeedCommonLiveViewHolder.bind(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}

package com.bytedance.android.livesdk.mergecomponents;

import X.AnonymousClass0690;
import X.AnonymousClass0691;
import X.AnonymousClass0692;
import X.AnonymousClass0695;
import X.C04YG;
import X.C06KX;
import X.C1555905wI;
import X.C1560905x6;
import X.C1563505xW;
import X.C1617280s4x;
import X.C1627510sLS;
import X.C1641106Ny;
import X.C183P;
import X.C183Q;
import X.C18486075t;
import X.InterfaceC1162204Zt;
import X.InterfaceC1526505rY;
import X.InterfaceC15989067s;
import X.InterfaceC1702406ep;
import X.InterfaceC1939807c1;
import X.InterfaceC19703311wC;
import X.InterfaceC2344361Gj1;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.mergecomponents.context.InteractivityInjectContext;
import com.bytedance.android.livesdk.mergecomponents.context.LiveLocalLifeInjectContext;
import com.bytedance.android.livesdk.mergecomponents.context.ToolbarInjectContext;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.room.handler.SimpleLiveRoomViewHandler;
import com.bytedance.android.livesdk.room.util.ConvertorKt;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign;
import com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext;
import com.bytedance.android.livesdkapi.feed.arch.PreViewRoomControllerLifeCycle;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ComponentsAlignService implements IComponentsAlign {
    public final AnonymousClass0690 LIZ;
    public Pair<RoomContext, ? extends Disposable> LIZIZ;
    public final List<IInjectBusinessContext> LIZJ;

    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final void disRoomContext() {
        Disposable second;
        Pair<RoomContext, ? extends Disposable> pair = this.LIZIZ;
        if (pair != null && (second = pair.getSecond()) != null) {
            second.dispose();
        }
        this.LIZIZ = null;
        ALogger.i("livetoolbar", "disRoomContext");
        ALogger.i("ComponentsAlignService", "======disRoomContext=====");
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final InterfaceC19703311wC createLiveRoomMessageHandler(IMessageManager iMessageManager) {
        return new C06KX(iMessageManager);
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final void registerInjectContext(IInjectBusinessContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.LIZJ.contains(context)) {
            this.LIZJ.add(context);
        }
    }

    public ComponentsAlignService(AnonymousClass0690 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZJ = new ArrayList();
        if (config.LIZIZ) {
            registerInjectContext(new IInjectBusinessContext() { // from class: X.068z
                @Override // com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext
                public final void injectPreviewBusinessDataCenter(DataCenter dataCenter, Room room) {
                }

                @Override // com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext
                public final void injectPreviewBusinessRoomContext(Context context, CommonRoomContext commonRoomContext, DataCenter dataCenter) {
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext
                public final void injectPreviewRoomController(DataCenter dataCenter, Room room) {
                    IInjectBusinessContext.DefaultImpls.injectPreviewRoomController(this, dataCenter, room);
                }
            });
            registerInjectContext(new ToolbarInjectContext());
            registerInjectContext(new LiveLocalLifeInjectContext());
        }
        if (AnonymousClass0691.LIZ.getValue().getEnable() || AnonymousClass0692.LIZ().LJFF()) {
            registerInjectContext(new InteractivityInjectContext());
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final CommonRoomContext getCommonRoomContext(DataCenter dataCenter, long j) {
        RoomContext.R9.getClass();
        return C04YG.LIZ(j, dataCenter);
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final C1617280s4x LIZ(DataCenter dataCenter, VHPreviewContext mergeDataContext) {
        Intrinsics.checkNotNullParameter(mergeDataContext, "mergeDataContext");
        if (dataCenter != null) {
            C1617280s4x c1617280s4x = new C1617280s4x(dataCenter);
            c1617280s4x.LIZIZ(mergeDataContext);
            return c1617280s4x;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final C1627510sLS createInteractionContext(DataCenter dataCenter, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1627510sLS c1627510sLSLIZ = C183P.LIZIZ(fragment, null).LIZ(C1641106Ny.class);
        if (c1627510sLSLIZ != null) {
            C1641106Ny.f.getClass();
            C183Q.LIZ(C1555905wI.LIZIZ(dataCenter), c1627510sLSLIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createInteractionContext, interactionContext.hashcode=");
        sb.append(c1627510sLSLIZ.hashCode());
        sb.append(", fragment=");
        sb.append(fragment.hashCode());
        ALogger.i("ComponentsAlignService", StringBuilderCache.release(sb));
        return c1627510sLSLIZ;
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final boolean initCommonRoomContext(DataCenter dataCenter, CommonRoomContext commonRoomContext) {
        Intrinsics.checkNotNullParameter(commonRoomContext, "commonRoomContext");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null) {
            Object model = ModelXCastToKt.toModel(commonRoomContext.getRoom().getValue());
            if (model != null) {
                roomContextLIZLLL.getRoom().setValue(model);
                roomContextLIZLLL.getInteractionDataPrepared().setValue(model);
            }
            Object model2 = ModelXCastToKt.toModel(commonRoomContext.getUser().getValue());
            if (model2 != null) {
                roomContextLIZLLL.getUser().setValue(model2);
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final void injectPreviewBusinessDataCenter(DataCenter dataCenter, Room room) {
        ALogger.i("ComponentsAlignService", "injectPreviewBusinessDataCenter");
        for (IInjectBusinessContext iInjectBusinessContext : this.LIZJ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            iInjectBusinessContext.injectPreviewBusinessDataCenter(dataCenter, room);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("it = ");
            sb.append(iInjectBusinessContext);
            sb.append(", inject DataCenter time: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            ALogger.i("ComponentsAlignService", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final void injectPreviewRoomControllerProvider(DataCenter dataCenter, Room room) {
        if (!this.LIZ.LIZIZ) {
            return;
        }
        for (IInjectBusinessContext iInjectBusinessContext : this.LIZJ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            iInjectBusinessContext.injectPreviewRoomController(dataCenter, room);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("it = ");
            sb.append(iInjectBusinessContext);
            sb.append(", inject RoomController time: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            ALogger.i("ComponentsAlignService", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final IRoomState createRoomStats(Room room, DataCenter dataCenter) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean bool2;
        BaseBundle baseBundle;
        if (room != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("EXTRA_BOOL_ROOM_HAS_COMMERCE", room.hasCommerceGoods);
            boolean zBooleanValue2 = true;
            if (room.roomCart != null) {
                bundle.putBoolean("EXTRA_BOOL_ROOM_HAS_CART_INFO", true);
                bundle.putBoolean("EXTRA_BOOL_ROOM_HAS_INIT_GOOD", room.roomCart.containCart);
                bundle.putInt("EXTRA_INT_TOTAL_SHOPPING_GOOD", room.roomCart.total);
                bundle.putInt("EXTRA_INT_FLASH_SHOPPING_GOOD", room.roomCart.flashTotal);
                bundle.putString("EXTRA_STRING_CART_ICON", room.roomCart.cartIcon);
                bundle.putInt("EXTRA_INT_SHOW_CART", room.roomCart.getShowCartExt());
                bundle.putSerializable("EXTRA_MAP_CART_VERTICAL", room.roomCart.getVerticalMap());
                bundle.putSerializable("EXTRA_MAP_CART_HORIZONTAL", room.roomCart.getHorizontalMap());
                bundle.putSerializable("EXTRA_MAP_CART_STYLE", room.roomCart.getCartStyleMap());
            }
            C18486075t c18486075t = new C18486075t(room);
            if (dataCenter != null && (baseBundle = (BaseBundle) dataCenter.get("data_preview_outer_merge_data", (String) new Bundle())) != null) {
                c18486075t.LIZLLL(baseBundle.getString("enter_from_merge"));
                c18486075t.LJ(baseBundle.getString("enter_method"));
                c18486075t.LIZ(baseBundle.getString("action_type"));
                c18486075t.LJIIIIZZ(baseBundle.getString("video_id"));
            }
            c18486075t.LJI(LiveRoomEventParamUtils.getIsOtherChannel());
            c18486075t.LJFF(LiveRoomEventParamUtils.getIESLiveEffectAdTrackExtraServiceKey());
            c18486075t.LJII(LiveRoomEventParamUtils.getSearchParams(room.getId()));
            HashMap map = new HashMap();
            if (dataCenter != null && (bool2 = (Boolean) dataCenter.get("data_current_is_preview", (String) Boolean.TRUE)) != null) {
                zBooleanValue2 = bool2.booleanValue();
            }
            bundle.putBoolean("data_current_is_preview", zBooleanValue2);
            if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_current_is_game", (String) Boolean.FALSE)) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            bundle.putBoolean("data_current_is_game", zBooleanValue);
            HashMap<String, String> map2 = c18486075t.LIZ;
            Intrinsics.checkNotNullExpressionValue(map2, "getGeneralParams(...)");
            return ConvertorKt.LIZLLL(false, true, bundle, room, map2, map, MapsKt__MapsKt.emptyMap(), false);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final InterfaceC2344361Gj1 createRoomViewHandler(C1627510sLS c1627510sLS, Fragment fragment, DataCenter dataCenter) {
        C1641106Ny c1641106Ny;
        InterfaceC1162204Zt<Map<InterfaceC15989067s, InterfaceC1939807c1>> interfaceC1162204ZtBl1;
        Map<InterfaceC15989067s, InterfaceC1939807c1> value;
        if (dataCenter == null) {
            return null;
        }
        HashMap map = new HashMap();
        if ((c1627510sLS instanceof C1641106Ny) && (c1641106Ny = (C1641106Ny) c1627510sLS) != null && (interfaceC1162204ZtBl1 = c1641106Ny.bl1()) != null && (value = interfaceC1162204ZtBl1.getValue()) != null) {
            map.putAll(value);
        }
        return new SimpleLiveRoomViewHandler(map, null, dataCenter);
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final boolean createRoomContext(DataCenter dataCenter, long j, Integer num, IMessageManager iMessageManager) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        RoomContext first;
        if (this.LIZIZ == null) {
            Pair<RoomContext, ? extends Disposable> pairLIZ = C183P.LIZ(AFLambdaS299S0000000_3.get$arr$(321));
            this.LIZIZ = pairLIZ;
            if (pairLIZ != null && (first = pairLIZ.getFirst()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j);
                sb.append('_');
                sb.append(num);
                String strRelease = StringBuilderCache.release(sb);
                if (strRelease != null && strRelease.length() > 0) {
                    C183Q.LIZ(strRelease, first);
                }
                if (dataCenter != null) {
                    C183Q.LIZ(Integer.valueOf(dataCenter.hashCode()), first);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("=====init RoomContext, roomId=");
            sb2.append(j);
            sb2.append("=======");
            ALogger.i("ComponentsAlignService", StringBuilderCache.release(sb2));
        }
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epLJIIL = roomContextLIZLLL.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZLLL(iMessageManager);
        }
        if (C04YG.LIZLLL(c04yg, dataCenter, 0L, 2) != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final void injectPreviewBusinessContext(Context context, DataCenter dataCenter, long j, Room room) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("injectPreviewBusinessContext, roomId=");
        sb.append(j);
        ALogger.i("ComponentsAlignService", StringBuilderCache.release(sb));
        CommonRoomContext commonRoomContext = getCommonRoomContext(dataCenter, j);
        if (!(commonRoomContext instanceof RoomContext)) {
            commonRoomContext = null;
        }
        for (IInjectBusinessContext iInjectBusinessContext : this.LIZJ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            iInjectBusinessContext.injectPreviewBusinessRoomContext(context, commonRoomContext, dataCenter);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("it = ");
            sb2.append(iInjectBusinessContext);
            sb2.append(", inject context time: ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            ALogger.i("ComponentsAlignService", StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final void updateRoomControllerHandler(C1627510sLS c1627510sLS, DataCenter dataCenter, Fragment fragment, InterfaceC2344361Gj1 roomViewHandler) {
        C1641106Ny c1641106Ny;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomViewHandler, "roomViewHandler");
        if (fragment != null) {
            createInteractionContext(dataCenter, fragment);
        }
        if (roomViewHandler instanceof SimpleLiveRoomViewHandler) {
            Map<InterfaceC15989067s, InterfaceC1939807c1> map = ((SimpleLiveRoomViewHandler) roomViewHandler).LIZ;
            if ((c1627510sLS instanceof C1641106Ny) && (c1641106Ny = (C1641106Ny) c1627510sLS) != null) {
                Map<InterfaceC15989067s, InterfaceC1939807c1> value = c1641106Ny.bl1().getValue();
                for (Object obj : value.keySet()) {
                    if (!map.containsKey(obj)) {
                        InterfaceC1939807c1 interfaceC1939807c1 = value.get(obj);
                        Intrinsics.checkNotNull(interfaceC1939807c1, "null cannot be cast to non-null type com.bytedance.android.livesdk.room.placeholder.widget.IExternalWidgetPlaceHolder");
                        map.put(obj, interfaceC1939807c1);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateRoomControllerHandler, ");
                    sb.append(obj);
                    ALogger.i("ComponentsAlignService", StringBuilderCache.release(sb));
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final void addPlaceHolderWidget(C1627510sLS c1627510sLS, DataCenter dataCenter, InterfaceC15989067s constraint, InterfaceC1939807c1 placeHolder) {
        C1641106Ny c1641106Ny;
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        Intrinsics.checkNotNullParameter(placeHolder, "placeHolder");
        if ((c1627510sLS instanceof C1641106Ny) && (c1641106Ny = (C1641106Ny) c1627510sLS) != null) {
            Map<InterfaceC15989067s, InterfaceC1939807c1> value = c1641106Ny.bl1().getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addPlaceHolderWidget, interactionContext hashcode=");
            sb.append(c1641106Ny.hashCode());
            sb.append("， roomPlaceHolders = ");
            sb.append(c1641106Ny.bl1().hashCode());
            ALogger.i("ComponentsAlignService", StringBuilderCache.release(sb));
            if (value.containsKey(constraint)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("add placeholder widget for ");
                sb2.append(constraint);
                sb2.append(" twice");
                ALogger.i("ComponentsAlignService", StringBuilderCache.release(sb2));
                return;
            }
            Map<InterfaceC15989067s, InterfaceC1939807c1> mapPlus = MapsKt__MapsKt.plus(value, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(constraint, placeHolder)));
            c1641106Ny.bl1().setValue(mapPlus);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("add placeholder widget map=");
            sb3.append(mapPlus);
            ALogger.i("ComponentsAlignService", StringBuilderCache.release(sb3));
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign
    public final <T> void callController(PreViewRoomControllerLifeCycle lifeCycle, final T t2, final long j, final Integer num) {
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        if (!this.LIZ.LIZIZ || num == null) {
            return;
        }
        switch (AnonymousClass0695.LIZ[lifeCycle.ordinal()]) {
            case 1:
                C1563505xW.LIZ(new InterfaceC1526505rY() { // from class: X.068u
                    @Override // X.InterfaceC1526505rY
                    public final void LIZ(ILiveRoomController controller) {
                        ILiveMergeRoomController iLiveMergeRoomController;
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        if ((controller instanceof ILiveMergeRoomController) && (iLiveMergeRoomController = (ILiveMergeRoomController) controller) != null) {
                            iLiveMergeRoomController.onResume();
                        }
                        boolean z = C1560905x6.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("roomId->");
                        sb.append(j);
                        sb.append(" ====onResume indentCode=");
                        sb.append(num);
                        sb.append(", ");
                        sb.append(controller.hashCode());
                        C1560905x6.LIZIZ(StringBuilderCache.release(sb));
                    }
                }, j, num.intValue());
                break;
            case 2:
                C1563505xW.LIZ(new InterfaceC1526505rY() { // from class: X.068v
                    @Override // X.InterfaceC1526505rY
                    public final void LIZ(ILiveRoomController controller) {
                        ILiveMergeRoomController iLiveMergeRoomController;
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        if ((controller instanceof ILiveMergeRoomController) && (iLiveMergeRoomController = (ILiveMergeRoomController) controller) != null) {
                            iLiveMergeRoomController.onPause();
                        }
                        boolean z = C1560905x6.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("roomId->");
                        sb.append(j);
                        sb.append(" ====onPause indentCode=");
                        sb.append(num);
                        sb.append(", ");
                        sb.append(controller.hashCode());
                        C1560905x6.LIZIZ(StringBuilderCache.release(sb));
                    }
                }, j, num.intValue());
                break;
            case 3:
                C1563505xW.LIZ(new InterfaceC1526505rY() { // from class: X.068x
                    @Override // X.InterfaceC1526505rY
                    public final void LIZ(ILiveRoomController controller) {
                        IComponentsAlign.BindStartExtra bindStartExtra;
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        Object obj = t2;
                        if ((obj instanceof IComponentsAlign.BindStartExtra) && (bindStartExtra = (IComponentsAlign.BindStartExtra) obj) != null) {
                            long j2 = j;
                            Integer num2 = num;
                            controller.onCreate();
                            controller.onContextAttached(bindStartExtra.getContext());
                            InterfaceC2344361Gj1 handler = bindStartExtra.getHandler();
                            if (handler != null) {
                                controller.LIZIZ(handler);
                            }
                            IRoomState roomState = bindStartExtra.getRoomState();
                            if (roomState != null) {
                                controller.LJFF(roomState);
                            }
                            IRoomEventHub event = bindStartExtra.getEvent();
                            if (event != null) {
                                controller.LIZ(event);
                            }
                            controller.onActivityCreated();
                            controller.onEnterRoomPrepared();
                            InterfaceC19703311wC messageHandler = bindStartExtra.getMessageHandler();
                            if (messageHandler != null) {
                                controller.LIZJ(messageHandler);
                            }
                            boolean z = C1560905x6.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("roomId->");
                            sb.append(j2);
                            sb.append(" ====onCreate->onContextAttached->onViewHandlerAttached->onRoomStatusChanged->onRoomEventHubAttached->onActivityCreated->onEnterRoomPrepared->onMessageHandlerAttached, indentCode=");
                            sb.append(num2);
                            sb.append(", ");
                            sb.append(controller.hashCode());
                            C1560905x6.LIZIZ(StringBuilderCache.release(sb));
                        }
                    }
                }, j, num.intValue());
                break;
            case 4:
                C1563505xW.LIZ(new InterfaceC1526505rY() { // from class: X.068o
                    @Override // X.InterfaceC1526505rY
                    public final void LIZ(ILiveRoomController controller) {
                        IBaseLiveRoomFunctionHandler iBaseLiveRoomFunctionHandler;
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        Object obj = t2;
                        if ((obj instanceof IBaseLiveRoomFunctionHandler) && (iBaseLiveRoomFunctionHandler = (IBaseLiveRoomFunctionHandler) obj) != null) {
                            long j2 = j;
                            Integer num2 = num;
                            controller.LIZLLL(iBaseLiveRoomFunctionHandler);
                            boolean z = C1560905x6.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("roomId->");
                            sb.append(j2);
                            sb.append(" ====onFunctionHandlerAttached, indentCode=");
                            sb.append(num2);
                            sb.append(", ");
                            sb.append(controller.hashCode());
                            C1560905x6.LIZIZ(StringBuilderCache.release(sb));
                        }
                    }
                }, j, num.intValue());
                break;
            case 5:
                C1563505xW.LIZ(new InterfaceC1526505rY() { // from class: X.068w
                    @Override // X.InterfaceC1526505rY
                    public final void LIZ(ILiveRoomController controller) {
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        controller.onP0WidgetLoadFinished();
                        controller.onWidgetLoadFinished();
                        boolean z = C1560905x6.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("roomId->");
                        sb.append(j);
                        sb.append(" ====onP0WidgetLoadFinished->onWidgetLoadFinished, indentCode=");
                        sb.append(num);
                        sb.append(", ");
                        sb.append(controller.hashCode());
                        C1560905x6.LIZIZ(StringBuilderCache.release(sb));
                    }
                }, j, num.intValue());
                break;
            case 6:
                C1563505xW.LIZ(new InterfaceC1526505rY() { // from class: X.068s
                    @Override // X.InterfaceC1526505rY
                    public final void LIZ(ILiveRoomController controller) {
                        ILiveMergeRoomController iLiveMergeRoomController;
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        controller.onStart();
                        if ((controller instanceof ILiveMergeRoomController) && (iLiveMergeRoomController = (ILiveMergeRoomController) controller) != null) {
                            iLiveMergeRoomController.onResume();
                        }
                        boolean z = C1560905x6.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("roomId->");
                        sb.append(j);
                        sb.append(" ====onStart->onResume, indentCode=");
                        sb.append(num);
                        sb.append(", ");
                        sb.append(controller.hashCode());
                        C1560905x6.LIZIZ(StringBuilderCache.release(sb));
                    }
                }, j, num.intValue());
                break;
            case 7:
                C1563505xW.LIZ(new InterfaceC1526505rY() { // from class: X.068t
                    @Override // X.InterfaceC1526505rY
                    public final void LIZ(ILiveRoomController controller) {
                        ILiveMergeRoomController iLiveMergeRoomController;
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        controller.onStop();
                        if ((controller instanceof ILiveMergeRoomController) && (iLiveMergeRoomController = (ILiveMergeRoomController) controller) != null) {
                            iLiveMergeRoomController.onPause();
                        }
                        boolean z = C1560905x6.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("roomId->");
                        sb.append(j);
                        sb.append(" ====onStop, indentCode=");
                        sb.append(num);
                        sb.append(", ");
                        sb.append(controller.hashCode());
                        C1560905x6.LIZIZ(StringBuilderCache.release(sb));
                    }
                }, j, num.intValue());
                break;
            case 8:
                C1563505xW.LIZ(new InterfaceC1526505rY() { // from class: X.068y
                    @Override // X.InterfaceC1526505rY
                    public final void LIZ(ILiveRoomController controller) {
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        controller.onExitRoom();
                        controller.onDestroyView();
                        controller.onDestroy();
                        boolean z = C1560905x6.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("roomId->");
                        sb.append(j);
                        sb.append(" ====onExitRoom-> onDestroyView -> onDestroy, indentCode=");
                        sb.append(num);
                        sb.append(", ");
                        sb.append(controller.hashCode());
                        C1560905x6.LIZIZ(StringBuilderCache.release(sb));
                    }
                }, j, num.intValue());
                break;
            case 9:
                C1563505xW.LIZ(new InterfaceC1526505rY() { // from class: X.068q
                    @Override // X.InterfaceC1526505rY
                    public final void LIZ(ILiveRoomController controller) {
                        IComponentsAlign.ToolbarBehavior toolbarBehavior;
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        Object obj = t2;
                        if ((obj instanceof IComponentsAlign.ToolbarBehavior) && (toolbarBehavior = (IComponentsAlign.ToolbarBehavior) obj) != null) {
                            long j2 = j;
                            Integer num2 = num;
                            controller.LJ(toolbarBehavior.getBehaviorClassName(), toolbarBehavior.isFold(), toolbarBehavior.isFromMsg());
                            boolean z = C1560905x6.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("roomId->");
                            sb.append(j2);
                            sb.append(" ====onSpecificBehaviorLoad class=");
                            sb.append(toolbarBehavior.getBehaviorClassName());
                            sb.append(", indentCode=");
                            sb.append(num2);
                            sb.append(", ");
                            sb.append(controller.hashCode());
                            C1560905x6.LIZIZ(StringBuilderCache.release(sb));
                        }
                    }
                }, j, num.intValue());
                break;
            case 10:
                C1563505xW.LIZ(new InterfaceC1526505rY() { // from class: X.068p
                    @Override // X.InterfaceC1526505rY
                    public final void LIZ(ILiveRoomController controller) {
                        String str;
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        Object obj = t2;
                        if ((obj instanceof String) && (str = (String) obj) != null) {
                            long j2 = j;
                            Integer num2 = num;
                            controller.onSpecificWidgetLoadFinished(str);
                            boolean z = C1560905x6.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("roomId->");
                            sb.append(j2);
                            sb.append(" ====onSpecificWidgetLoadFinished className=");
                            sb.append(obj);
                            sb.append(", indentCode=");
                            sb.append(num2);
                            sb.append(", ");
                            sb.append(controller.hashCode());
                            C1560905x6.LIZIZ(StringBuilderCache.release(sb));
                        }
                    }
                }, j, num.intValue());
                break;
            case 11:
                C1563505xW.LIZ(new InterfaceC1526505rY() { // from class: X.068r
                    @Override // X.InterfaceC1526505rY
                    public final void LIZ(ILiveRoomController controller) {
                        IComponentsAlign.ToolbarBehavior toolbarBehavior;
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        Object obj = t2;
                        if ((obj instanceof IComponentsAlign.ToolbarBehavior) && (toolbarBehavior = (IComponentsAlign.ToolbarBehavior) obj) != null) {
                            long j2 = j;
                            Integer num2 = num;
                            controller.onSpecificBehaviorUnload(toolbarBehavior.getBehaviorClassName(), toolbarBehavior.isFold(), toolbarBehavior.isFromMsg());
                            boolean z = C1560905x6.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("roomId->");
                            sb.append(j2);
                            sb.append(" ====onSpecificBehaviorUnload, indentCode=");
                            sb.append(num2);
                            sb.append(", ");
                            sb.append(controller.hashCode());
                            C1560905x6.LIZIZ(StringBuilderCache.release(sb));
                        }
                    }
                }, j, num.intValue());
                break;
            case 12:
                int iIntValue = num.intValue();
                IExternalFunctionInjector iExternalFunctionInjector = (IExternalFunctionInjector) ServiceManager.getService(IExternalFunctionInjector.class);
                if (iExternalFunctionInjector != null) {
                    iExternalFunctionInjector.clearLiveRoomController(String.valueOf(j), iIntValue, ILiveRoomControllerProvider.ProviderSource.PREVIEW);
                }
                boolean z = C1560905x6.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("roomId->");
                sb.append(j);
                sb.append(" ====clearLiveRoomController, indentCode=");
                sb.append(num);
                sb.append('}');
                C1560905x6.LIZIZ(StringBuilderCache.release(sb));
                break;
        }
    }
}

package kotlin.jvm.internal;

import X.AbstractC1622206Gr;
import X.AnonymousClass0750;
import X.C04YG;
import X.C06IE;
import X.C1485210odw;
import X.C1486070ofK;
import X.C1510005ot;
import X.C1525005rJ;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C626802Pv;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1564405xf;
import X.InterfaceC1631006Kb;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.ElementBuilderMap;
import com.bytedance.android.live.core.tetris.layer.view.LayerConfig;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIEventHelper;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelInfoData;
import com.bytedance.android.livesdk.dispatch.instance.generated.UserProxy;
import com.bytedance.android.livesdk.dispatch.utils.DispatchLogUtil;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.UnFollowParams;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder;
import com.bytedance.livesdk.preview.base.VHWidgetManager;
import com.bytedance.livesdk.preview.layer.PreviewLayerDelegateConfig;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ALambdaS992S0100000_3 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS992S0100000_3(Room room, int i) {
        super(3);
        this.$t = i;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS992S0100000_3(UserProxy userProxy, int i) {
        super(3);
        this.$t = i;
        this.l0 = userProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS992S0100000_3(AbsPreviewDelegateViewHolder absPreviewDelegateViewHolder, int i) {
        super(3);
        this.$t = i;
        this.l0 = absPreviewDelegateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS992S0100000_3(MorePanelDynamicControllerViewModel morePanelDynamicControllerViewModel, int i) {
        super(3);
        this.$t = i;
        this.l0 = morePanelDynamicControllerViewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS992S0100000_3 aLambdaS992S0100000_3, Object obj, Object obj2, Object obj3) {
        MorePanelInfoData morePanelInfoData = (MorePanelInfoData) obj;
        MorePanelDynamicControllerViewModel morePanelDynamicControllerViewModel = (MorePanelDynamicControllerViewModel) aLambdaS992S0100000_3.l0;
        if (!morePanelDynamicControllerViewModel.f && morePanelDynamicControllerViewModel.d.isEmpty() && morePanelInfoData != null) {
            ((MorePanelDynamicControllerViewModel) aLambdaS992S0100000_3.l0).Zk1(morePanelInfoData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS992S0100000_3 aLambdaS992S0100000_3, Object obj, Object obj2, Object obj3) {
        long roomId;
        String str = (String) obj;
        BackendGeneratedData backendGeneratedData = (BackendGeneratedData) obj2;
        BackendItem backendItem = (BackendItem) obj3;
        if (str != null && str.length() > 0) {
            Room room = (Room) aLambdaS992S0100000_3.l0;
            if (room != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            C941030aUE c941030aUE = new C941030aUE();
            String str2 = "";
            if (backendGeneratedData != null) {
                String str3 = backendGeneratedData.logId;
                if (str3 == null) {
                    str3 = "";
                }
                c941030aUE.logId = str3;
                String str4 = backendGeneratedData.traceId;
                if (str4 == null) {
                    str4 = "";
                }
                c941030aUE.traceId = str4;
                c941030aUE.requestType = backendGeneratedData.requestType;
            }
            if (backendItem != null) {
                String str5 = backendItem.logId;
                if (str5 == null) {
                    str5 = "";
                }
                c941030aUE.logId = str5;
                String str6 = backendItem.traceId;
                if (str6 != null) {
                    str2 = str6;
                }
                c941030aUE.traceId = str2;
                c941030aUE.requestType = backendItem.requestType;
            }
            LiveByteCastUIHelper.LIZIZ.put(Long.valueOf(roomId), str);
            Lazy lazy = LiveByteCastUIEventHelper.LIZ;
            LiveByteCastUIEventHelper.LIZIZ("ui_settings", true, SystemClock.uptimeMillis() - jUptimeMillis, 0, null, c941030aUE, "get_settings");
        } else {
            Lazy lazy2 = LiveByteCastUIHelper.LIZ;
            LiveByteCastUIHelper.LJFF((Room) aLambdaS992S0100000_3.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS992S0100000_3 aLambdaS992S0100000_3, Object obj, Object obj2, Object obj3) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        C1510005ot entry = (C1510005ot) obj;
        final IBaseCallbackSchemaHandler.SchemaCallback schemaCallback = (IBaseCallbackSchemaHandler.SchemaCallback) obj2;
        String fullSchema = (String) obj3;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(fullSchema, "fullSchema");
        final AnonymousClass0750 anonymousClass0750 = ((UserProxy) aLambdaS992S0100000_3.l0).LIZ;
        anonymousClass0750.getClass();
        Lazy lazy = DispatchLogUtil.LIZ;
        DispatchLogUtil.InstanceType instanceType = DispatchLogUtil.InstanceType.FOLLOW;
        DispatchLogUtil.LIZLLL(4, instanceType);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strValueOf = String.valueOf(entry.LIZ.get("report_from_pre"));
        String strValueOf2 = String.valueOf(entry.LIZ.get("report_from_label"));
        String strValueOf3 = String.valueOf(entry.LIZ.get("report_from_action"));
        FollowParams followParamsBuild = null;
        String secUid = null;
        followParamsBuild = null;
        followParamsBuild = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            String ownerUserIdString = value.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            User owner = value.getOwner();
            if (owner != null) {
                secUid = owner.getSecUid();
            }
            long id = value.getId();
            FollowParams.Builder builder = new FollowParams.Builder();
            builder.setReportFromAction(strValueOf3);
            builder.setReportFromLabel(strValueOf2);
            builder.setReportFromPre(strValueOf);
            builder.setUserId(ownerUserIdString);
            builder.setSecUserId(secUid);
            FollowParams.Builder builder2 = builder;
            builder2.setRoomId(id);
            followParamsBuild = builder2.build();
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_follow", C626802Pv.LIZ(String.valueOf(entry.LIZ.get("track_params"))), C274780Aj3.class, Room.class, LiveAdLog.inst(), LiveEndPageLog.class);
        Disposable disposable = anonymousClass0750.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).follow(followParamsBuild).subscribe(new LiveEmptyObserver<C1485210odw>() { // from class: X.074x
            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onComplete() {
                IBaseCallbackSchemaHandler.SchemaCallback<String> schemaCallback2 = schemaCallback;
                if (schemaCallback2 != null) {
                    schemaCallback2.onComplete();
                }
            }

            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                anonymousClass0750.LIZ = d;
            }

            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Lazy lazy2 = DispatchLogUtil.LIZ;
                DispatchLogUtil.LIZLLL(8, DispatchLogUtil.InstanceType.FOLLOW);
                IBaseCallbackSchemaHandler.SchemaCallback<String> schemaCallback2 = schemaCallback;
                if (schemaCallback2 != null) {
                    schemaCallback2.onFailure(e);
                }
            }

            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onNext(Object obj4) {
                C1485210odw followPair = (C1485210odw) obj4;
                Intrinsics.checkNotNullParameter(followPair, "followPair");
                Lazy lazy2 = DispatchLogUtil.LIZ;
                DispatchLogUtil.LIZLLL(6, DispatchLogUtil.InstanceType.FOLLOW);
                IBaseCallbackSchemaHandler.SchemaCallback<String> schemaCallback2 = schemaCallback;
                if (schemaCallback2 != null) {
                    schemaCallback2.onSuccess(Integer.valueOf(followPair.LJFF), "");
                }
            }
        });
        DispatchLogUtil.LIZIZ(jCurrentTimeMillis, "User", "follow", fullSchema);
        DispatchLogUtil.LIZLLL(5, instanceType);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS992S0100000_3 aLambdaS992S0100000_3, Object obj, Object obj2, Object obj3) {
        FrameLayout rootView = (FrameLayout) obj;
        LayerDescriptorList descriptorList = (LayerDescriptorList) obj3;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        AbsPreviewDelegateViewHolder absPreviewDelegateViewHolder = (AbsPreviewDelegateViewHolder) aLambdaS992S0100000_3.l0;
        Fragment fragment = absPreviewDelegateViewHolder.LJ;
        ElementBuilderMap elementBuilderMap = new ElementBuilderMap();
        final VHWidgetManager vHWidgetManager = absPreviewDelegateViewHolder.LJII;
        elementBuilderMap.put(InterfaceC1631006Kb.class, new AbstractC1622206Gr<InterfaceC1631006Kb>(vHWidgetManager) { // from class: X.06ID
            public final C06LN LIZIZ;

            {
                Intrinsics.checkNotNullParameter(vHWidgetManager, "widgetManager");
                this.LIZIZ = vHWidgetManager;
            }

            @Override // X.AbstractC1622206Gr
            public final Element LIZ(InterfaceC16002068f interfaceC16002068f) {
                final InterfaceC1631006Kb attribute = (InterfaceC1631006Kb) interfaceC16002068f;
                Intrinsics.checkNotNullParameter(attribute, "attribute");
                if (attribute.isServiceWidget()) {
                    final C06LN c06ln = this.LIZIZ;
                    final LayerContext layerContextLIZIZ = LIZIZ();
                    return new C06LM<AbsMergeWidget>(c06ln, attribute, layerContextLIZIZ) { // from class: X.06LI
                        public final C06LN l;

                        /* renamed from: m, reason: collision with root package name */
                        public final InterfaceC1631006Kb f1201m;
                        public AbsMergeWidget n;

                        @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
                        public final Lifecycle LJI() {
                            return null;
                        }

                        @Override // X.C06LM, com.bytedance.android.live.core.tetris.layer.core.element.Element, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
                        public final Object LJIIIIZZ() {
                            AbsMergeWidget absMergeWidget = this.n;
                            if (absMergeWidget == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("widget");
                                return null;
                            }
                            return absMergeWidget;
                        }

                        @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
                        public final InterfaceC1631406Kf LJIIIZ() {
                            AbsMergeWidget absMergeWidget = this.n;
                            Object obj4 = null;
                            if (absMergeWidget == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("widget");
                                absMergeWidget = null;
                            }
                            if (!(absMergeWidget instanceof InterfaceC1631406Kf)) {
                                return null;
                            }
                            AbsMergeWidget absMergeWidget2 = this.n;
                            if (absMergeWidget2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("widget");
                            } else {
                                obj4 = absMergeWidget2;
                            }
                            return (InterfaceC1631406Kf) obj4;
                        }

                        @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
                        public final void LJIIJ() {
                            C06LN c06ln2 = this.l;
                            AbsMergeWidget absMergeWidget = this.n;
                            AbsMergeWidget absMergeWidget2 = null;
                            if (absMergeWidget == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("widget");
                                absMergeWidget = null;
                            }
                            c06ln2.KI(absMergeWidget);
                            C06LG c06lg = this.d;
                            if (c06lg != null) {
                                AbsMergeWidget absMergeWidget3 = this.n;
                                if (absMergeWidget3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("widget");
                                } else {
                                    absMergeWidget2 = absMergeWidget3;
                                }
                                c06lg.LIZJ(this, absMergeWidget2);
                            }
                        }

                        @Override // X.C06LM
                        public final void LJIIJJI() throws IllegalAccessException, InstantiationException {
                            AbsMergeWidget absMergeWidgetLIZ;
                            InterfaceC1629306Jk<? extends LayerContext> interfaceC1629306JkWidgetFactory = this.f1201m.widgetFactory();
                            AbsMergeWidget absMergeWidget = null;
                            if (!(interfaceC1629306JkWidgetFactory instanceof InterfaceC1629306Jk) || interfaceC1629306JkWidgetFactory == null || (absMergeWidgetLIZ = interfaceC1629306JkWidgetFactory.LIZ(this.a)) == null) {
                                Class<? extends AbsMergeWidget> clsLIZIZ = this.f1201m.LIZIZ();
                                Intrinsics.checkNotNull(clsLIZIZ);
                                AbsMergeWidget absMergeWidgetNewInstance = clsLIZIZ.newInstance();
                                Intrinsics.checkNotNullExpressionValue(absMergeWidgetNewInstance, "newInstance(...)");
                                absMergeWidgetLIZ = absMergeWidgetNewInstance;
                            }
                            this.n = absMergeWidgetLIZ;
                            C06LG c06lg = this.d;
                            if (c06lg != null) {
                                if (absMergeWidgetLIZ == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("widget");
                                    absMergeWidgetLIZ = null;
                                }
                                c06lg.LJ(this, absMergeWidgetLIZ);
                            }
                            C06LG c06lg2 = this.d;
                            if (c06lg2 != null) {
                                AbsMergeWidget absMergeWidget2 = this.n;
                                if (absMergeWidget2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("widget");
                                    absMergeWidget2 = null;
                                }
                                c06lg2.LIZLLL(this, absMergeWidget2);
                            }
                            C06LN c06ln2 = this.l;
                            AbsMergeWidget absMergeWidget3 = this.n;
                            if (absMergeWidget3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("widget");
                            } else {
                                absMergeWidget = absMergeWidget3;
                            }
                            c06ln2.vp(absMergeWidget);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(layerContextLIZIZ);
                            Intrinsics.checkNotNullParameter(c06ln, "widgetManager");
                            Intrinsics.checkNotNullParameter(attribute, "widgetAttribute");
                            Intrinsics.checkNotNullParameter(layerContextLIZIZ, "context");
                            this.l = c06ln;
                            this.f1201m = attribute;
                        }
                    };
                }
                return new Element<AbsMergeWidget>(this.LIZIZ, attribute, LIZIZ()) { // from class: X.06LH
                    public final C06LN l;

                    /* renamed from: m, reason: collision with root package name */
                    public final InterfaceC1631006Kb f1200m;
                    public AbsMergeWidget n;

                    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
                    public final Lifecycle LJI() {
                        return null;
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
                    public final AbsMergeWidget LJIIIIZZ() {
                        return LJIIJJI();
                    }

                    public final AbsMergeWidget LJIIJJI() {
                        AbsMergeWidget absMergeWidget = this.n;
                        if (absMergeWidget != null) {
                            return absMergeWidget;
                        }
                        Intrinsics.throwUninitializedPropertyAccessException("widget");
                        return null;
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
                    public final InterfaceC1631406Kf LJIIIZ() {
                        if (LJIIJJI() instanceof InterfaceC1631406Kf) {
                            InterfaceC1625206Hv interfaceC1625206HvLJIIJJI = LJIIJJI();
                            Intrinsics.checkNotNull(interfaceC1625206HvLJIIJJI, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.event.ElementEventResolver");
                            return (InterfaceC1631406Kf) interfaceC1625206HvLJIIJJI;
                        }
                        return null;
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
                    public final void LJIIJ() {
                        this.l.KI(LJIIJJI());
                        C06LG c06lg = this.d;
                        if (c06lg != null) {
                            c06lg.LIZJ(this, LJIIJJI());
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
                    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onViewCreated(android.view.View r9) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
                        /*
                            r8 = this;
                            r3 = r9
                            boolean r0 = r8.b
                            r2 = 0
                            if (r0 != 0) goto L20
                            if (r3 == 0) goto Lb9
                            android.view.ViewParent r1 = r3.getParent()
                            boolean r0 = r1 instanceof android.view.ViewGroup
                            if (r0 == 0) goto Lb9
                        L10:
                            boolean r0 = r1 instanceof X.C1632506Kq
                            if (r0 == 0) goto L20
                            if (r3 == 0) goto Lb6
                            android.view.ViewParent r3 = r3.getParent()
                            boolean r0 = r3 instanceof android.view.ViewGroup
                            if (r0 == 0) goto Lb6
                            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
                        L20:
                            boolean r0 = r3 instanceof android.view.ViewGroup
                            if (r0 == 0) goto L76
                            X.06Kb r0 = r8.f1200m
                            X.06Jk r1 = r0.widgetFactory()
                            boolean r0 = r1 instanceof X.InterfaceC1629306Jk
                            if (r0 == 0) goto L77
                            if (r1 == 0) goto L77
                            com.bytedance.android.live.core.tetris.layer.LayerContext r0 = r8.a
                            com.bytedance.livesdk.preview.merge.AbsMergeWidget r0 = r1.LIZ(r0)
                            if (r0 == 0) goto L77
                        L38:
                            r8.n = r0
                            X.06LG r1 = r8.d
                            if (r1 == 0) goto L45
                            com.bytedance.livesdk.preview.merge.AbsMergeWidget r0 = r8.LJIIJJI()
                            r1.LJ(r8, r0)
                        L45:
                            X.06LG r1 = r8.d
                            if (r1 == 0) goto L50
                            com.bytedance.livesdk.preview.merge.AbsMergeWidget r0 = r8.LJIIJJI()
                            r1.LIZLLL(r8, r0)
                        L50:
                            com.bytedance.livesdk.preview.merge.AbsMergeWidget r4 = r8.LJIIJJI()
                            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
                            boolean r0 = r4 instanceof com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
                            if (r0 == 0) goto Lbc
                            X.06LN r2 = r8.l
                            com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget r4 = (com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget) r4
                            X.06Kb r0 = r8.f1200m
                            boolean r5 = r0.loadAsync()
                            X.06Kb r0 = r8.f1200m
                            boolean r6 = r0.isHighPriorityAsyncLoad()
                            X.06Kb r0 = r8.f1200m
                            java.lang.Object[] r7 = r0.getArgs()
                            r2.sb(r3, r4, r5, r6, r7)
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
                        L76:
                            return
                        L77:
                            X.06Kb r0 = r8.f1200m
                            java.lang.Class r2 = r0.LIZIZ()
                            if (r2 != 0) goto L97
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "elementClass is null, widgetAttribute="
                            r1.append(r0)
                            X.06Kb r0 = r8.f1200m
                            r1.append(r0)
                            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            java.lang.String r0 = "MergeWidgetElement"
                            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
                            return
                        L97:
                            java.lang.Class<com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget> r1 = com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget.class
                            java.lang.String r0 = "null cannot be cast to non-null type java.lang.Class<*>"
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
                            boolean r0 = r1.isAssignableFrom(r2)
                            if (r0 == 0) goto Laf
                            X.06LN r0 = r8.l
                            X.187Q r0 = r0.tp(r2)
                            com.bytedance.livesdk.preview.merge.AbsMergeWidget r0 = (com.bytedance.livesdk.preview.merge.AbsMergeWidget) r0
                        Lac:
                            if (r0 != 0) goto L38
                            return
                        Laf:
                            java.lang.Object r0 = r2.newInstance()
                            com.bytedance.livesdk.preview.merge.AbsMergeWidget r0 = (com.bytedance.livesdk.preview.merge.AbsMergeWidget) r0
                            goto Lac
                        Lb6:
                            r3 = r2
                            goto L20
                        Lb9:
                            r1 = r2
                            goto L10
                        Lbc:
                            X.06LN r2 = r8.l
                            X.06Kb r0 = r8.f1200m
                            boolean r1 = r0.loadAsync()
                            X.06Kb r0 = r8.f1200m
                            boolean r0 = r0.isHighPriorityAsyncLoad()
                            r2.Ay(r3, r4, r1, r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C06LH.onViewCreated(android.view.View):void");
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
                    public final View LIZLLL(Context context, ViewGroup viewGroup) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                        Intrinsics.checkNotNullParameter(context, "context");
                        ViewGroup viewGroupWidgetContainer = this.f1200m.widgetContainer(context);
                        if (viewGroupWidgetContainer != null) {
                            return viewGroupWidgetContainer;
                        }
                        if (viewGroup != null) {
                            Object objNewInstance = viewGroup.getClass().getConstructor(Context.class).newInstance(context);
                            Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
                            return (View) objNewInstance;
                        }
                        return new FrameLayout(context);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
                        Intrinsics.checkNotNullParameter(attribute, "widgetAttribute");
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.l = widgetManager;
                        this.f1200m = attribute;
                        this.b = attribute.needBuildContainer();
                    }
                };
            }
        });
        LayerConfig layerConfig = new LayerConfig();
        Context contextRequireContext = absPreviewDelegateViewHolder.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C06IE c06ie = new C06IE(contextRequireContext, absPreviewDelegateViewHolder.LJIJJLI);
        c06ie.LJFF = absPreviewDelegateViewHolder.LJIL;
        c06ie.LJI = absPreviewDelegateViewHolder.LJJII;
        layerConfig.LIZJ(c06ie);
        layerConfig.LIZLLL(new PreviewLayerDelegateConfig());
        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(absPreviewDelegateViewHolder.hashCode()));
        Intrinsics.checkNotNull(c1631206KdLIZ);
        layerConfig.LIZIZ(c1631206KdLIZ);
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(absPreviewDelegateViewHolder.LJ);
        Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
        layerConfig.LJIIIZ = viewModelProviderOf;
        layerConfig.LIZ(elementBuilderMap);
        layerConfig.LJIIIIZZ = (Map) obj2;
        InterfaceC1564405xf interfaceC1564405xfLIZJ = C1525005rJ.LIZ.LIZJ(rootView, fragment, layerConfig, null, "Preview");
        absPreviewDelegateViewHolder.LJJ = interfaceC1564405xfLIZJ;
        interfaceC1564405xfLIZJ.D4(descriptorList, true, false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS992S0100000_3 aLambdaS992S0100000_3, Object obj, Object obj2, Object obj3) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        int i;
        Activity activity;
        FollowInfo followInfo;
        C1510005ot entry = (C1510005ot) obj;
        final IBaseCallbackSchemaHandler.SchemaCallback schemaCallback = (IBaseCallbackSchemaHandler.SchemaCallback) obj2;
        String fullSchema = (String) obj3;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(fullSchema, "fullSchema");
        final AnonymousClass0750 anonymousClass0750 = ((UserProxy) aLambdaS992S0100000_3.l0).LIZ;
        anonymousClass0750.getClass();
        Lazy lazy = DispatchLogUtil.LIZ;
        DispatchLogUtil.InstanceType instanceType = DispatchLogUtil.InstanceType.UNFOLLOW;
        DispatchLogUtil.LIZLLL(4, instanceType);
        WeakReference<Activity> weakReference = anonymousClass0750.LIZJ;
        if (weakReference != null && weakReference.get() != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strValueOf = String.valueOf(entry.LIZ.get("report_from_pre"));
            String strValueOf2 = String.valueOf(entry.LIZ.get("report_from_label"));
            String strValueOf3 = String.valueOf(entry.LIZ.get("report_from_action"));
            UnFollowParams unFollowParamsBuild = null;
            String secUid = null;
            unFollowParamsBuild = null;
            unFollowParamsBuild = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                String ownerUserIdString = value.getOwnerUserIdString();
                Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                User owner = value.getOwner();
                if (owner != null) {
                    secUid = owner.getSecUid();
                }
                long id = value.getId();
                UnFollowParams.Builder builder = new UnFollowParams.Builder();
                builder.setReportFromAction(strValueOf3);
                builder.setReportFromLabel(strValueOf2);
                builder.setReportFromPre(strValueOf);
                builder.setUserId(ownerUserIdString);
                UnFollowParams.Builder builder2 = builder;
                builder2.setFromLabel("live");
                builder2.setSecUserId(secUid);
                UnFollowParams.Builder builder3 = builder2;
                User owner2 = value.getOwner();
                if (owner2 != null && (followInfo = owner2.getFollowInfo()) != null) {
                    i = (int) followInfo.followStatus;
                } else {
                    i = 0;
                }
                builder3.setFollowStatus(i);
                WeakReference<Activity> weakReference2 = anonymousClass0750.LIZJ;
                if (weakReference2 != null) {
                    activity = weakReference2.get();
                } else {
                    activity = null;
                }
                builder3.setActivity(activity);
                builder3.setSecUserId(secUid);
                UnFollowParams.Builder builder4 = builder3;
                builder4.setRoomId(id);
                unFollowParamsBuild = builder4.build();
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_unfollow", C626802Pv.LIZ(String.valueOf(entry.LIZ.get("track_params"))), C274780Aj3.class, Room.class, LiveAdLog.inst());
            Disposable disposable = anonymousClass0750.LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).LJIIJ(unFollowParamsBuild).subscribe(new LiveEmptyObserver<C1485210odw>() { // from class: X.074y
                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    anonymousClass0750.LIZIZ = d;
                }

                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onError(e);
                    Lazy lazy2 = DispatchLogUtil.LIZ;
                    DispatchLogUtil.LIZLLL(8, DispatchLogUtil.InstanceType.UNFOLLOW);
                    IBaseCallbackSchemaHandler.SchemaCallback<String> schemaCallback2 = schemaCallback;
                    if (schemaCallback2 != null) {
                        schemaCallback2.onFailure(e);
                    }
                }

                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                public final void onNext(Object obj4) {
                    C1485210odw followPair = (C1485210odw) obj4;
                    Intrinsics.checkNotNullParameter(followPair, "followPair");
                    Lazy lazy2 = DispatchLogUtil.LIZ;
                    DispatchLogUtil.LIZLLL(6, DispatchLogUtil.InstanceType.UNFOLLOW);
                    IBaseCallbackSchemaHandler.SchemaCallback<String> schemaCallback2 = schemaCallback;
                    if (schemaCallback2 != null) {
                        schemaCallback2.onSuccess(Integer.valueOf(followPair.LJFF), "");
                    }
                }
            });
            DispatchLogUtil.LIZIZ(jCurrentTimeMillis, "User", "unfollow", fullSchema);
            DispatchLogUtil.LIZLLL(5, instanceType);
        } else {
            DispatchLogUtil.LIZLLL(10, instanceType);
        }
        return Unit.INSTANCE;
    }
}

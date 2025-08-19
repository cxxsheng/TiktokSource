package kotlin.jvm.internal;

import X.AbstractC1902907Qq;
import X.AbstractC1938307bm;
import X.C06KL;
import X.C06XK;
import X.C1567205y7;
import X.C1618306Fe;
import X.C1633706Lc;
import X.C1695306dg;
import X.C1903007Qr;
import X.C312290C5w;
import X.C970950bGU;
import X.InterfaceC1668106Yi;
import X.InterfaceC1940407c7;
import X.InterfaceC969610bEK;
import X.InterfaceC970860bGL;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.follow.FollowUtil;
import com.bytedance.android.live.room.api.screenrotation.entrance.IRotateEntrance;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.LoadState;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAvator;
import com.bytedance.android.livesdkapi.depend.model.live.RoomFullVideoBtn;
import com.bytedance.android.livesdkapi.depend.model.live.RoomPlatformComponentsData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomTitle;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.kmp.live.base.RoomBaseContext;
import com.bytedance.kmp.live.bean.UrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes34.dex */
public class AFLambdaS416S0000000_3 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(18);
    public final int $t;

    public static AFLambdaS416S0000000_3 get$arr$(int i) {
        AFLambdaS416S0000000_3 aFLambdaS416S0000000_3 = (AFLambdaS416S0000000_3) arr$.get(i);
        if (aFLambdaS416S0000000_3 != null) {
            return aFLambdaS416S0000000_3;
        }
        arr$.compareAndSet(i, null, new AFLambdaS416S0000000_3(i));
        return (AFLambdaS416S0000000_3) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS416S0000000_3(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        return Boolean.valueOf(((Boolean) obj2).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        final RoomContext rCtx = (RoomContext) obj;
        final DataCenter dataCenter = (DataCenter) obj2;
        Intrinsics.checkNotNullParameter(rCtx, "rCtx");
        return new AbstractC1902907Qq(rCtx, dataCenter) { // from class: X.07Qm
            public final RoomContext d;
            public final DataCenter e;
            public final String f = "LandscapeSupportJudge";

            @Override // X.InterfaceC1903107Qs
            public final boolean LIZIZ(IRotateEntrance entrance) {
                Intrinsics.checkNotNullParameter(entrance, "entrance");
                return true;
            }

            @Override // X.InterfaceC1903107Qs
            public final String getTag() {
                return this.f;
            }

            @Override // X.AbstractC1902907Qq, X.InterfaceC1903107Qs
            public final boolean LIZJ(IRotateEntrance entrance) {
                Room room;
                boolean z;
                boolean z2;
                Boolean value;
                RoomContext roomContext;
                RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
                InterfaceC1162704Zy<ITemplateContext> interfaceC1162704ZyXm1;
                ITemplateContext value2;
                RoomPlatformComponentsData roomPlatformComponentsData;
                RoomFullVideoBtn fullVideoBtn;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtPm1;
                RoomContext roomContext2;
                Intrinsics.checkNotNullParameter(entrance, "entrance");
                DataCenter dataCenter2 = this.e;
                Room room2 = null;
                if (dataCenter2 != null) {
                    room = DataCenterExtensionsKt.room(dataCenter2);
                } else {
                    room = null;
                }
                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder.LIZLLL(this.f);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isPortrait:");
                DataCenter dataCenter3 = this.e;
                if (dataCenter3 != null && !DataCenterExtensionsKt.isPortrait(dataCenter3, true)) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(!z);
                sb.append("\tisAudience:");
                sb.append(!DataCenterExtensionsKt.isAnchor(this.e, false));
                sb.append("\troomType:");
                if (room != null && !room.isStar() && ((room.isThirdParty || room.isScreenshot) && (roomContext2 = this.d) != null && !roomContext2.LLFZ())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb.append(z2);
                sb.append("\tisVr:");
                sb.append(!VrUtils.LJIJJLI(this.e));
                sb.append("\troomContext?.showFullVideoButton?.value:");
                RoomContext roomContext3 = this.d;
                if (roomContext3 != null && (interfaceC1162204ZtPm1 = roomContext3.Pm1()) != null) {
                    value = interfaceC1162204ZtPm1.getValue();
                } else {
                    value = null;
                }
                sb.append(value);
                simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
                C07R0.LIZ(simpleAlogArgsBuilder.LIZIZ());
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.e, 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1162704ZyXm1 = roomContextLIZLLL.Xm1()) != null && (value2 = interfaceC1162704ZyXm1.getValue()) != null && value2.canTemplateElementLoad("full_screen")) {
                    DataCenter dataCenter4 = this.e;
                    if (dataCenter4 != null) {
                        room2 = (Room) dataCenter4.get("data_room", (String) null);
                    }
                    DataCenter dataCenter5 = this.e;
                    if ((dataCenter5 == null || DataCenterExtensionsKt.isPortrait(dataCenter5, true)) && !DataCenterExtensionsKt.isAnchor(this.e, false) && (room2 == null || (roomPlatformComponentsData = room2.roomPlatformComponentsData) == null || (fullVideoBtn = roomPlatformComponentsData.getFullVideoBtn()) == null || fullVideoBtn.getShow() != RoomFullVideoBtn.FullVideoBtnShow.is_Close.getType())) {
                        return true;
                    }
                    return false;
                }
                if (room != null && room.isVrRoom()) {
                    return false;
                }
                DataCenter dataCenter6 = this.e;
                if ((dataCenter6 != null && !DataCenterExtensionsKt.isPortrait(dataCenter6, true)) || DataCenterExtensionsKt.isAnchor(this.e, false) || room == null || room.isStar()) {
                    return false;
                }
                if ((room.isThirdParty || room.isScreenshot || ((roomSpecificSceneTypeInfo = room.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isLandscapeVertical())) && (roomContext = this.d) != null && !roomContext.LLFZ() && !VSMediaUIConfigHelper.LIZJ(this.e) && this.d.Pm1().getValue().booleanValue()) {
                    return true;
                }
                return false;
            }

            {
                this.d = rCtx;
                this.e = dataCenter;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        RoomContext rCtx = (RoomContext) obj;
        Intrinsics.checkNotNullParameter(rCtx, "rCtx");
        return new C1903007Qr();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        C312290C5w beforeSwitchScene = (C312290C5w) obj;
        C312290C5w sceneEvent = (C312290C5w) obj2;
        Intrinsics.checkNotNullParameter(beforeSwitchScene, "beforeSwitchScene");
        Intrinsics.checkNotNullParameter(sceneEvent, "sceneEvent");
        return new Pair(beforeSwitchScene, sceneEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        List t1 = (List) obj;
        List t2 = (List) obj2;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Intrinsics.checkNotNullParameter(t2, "t2");
        return TuplesKt.to(t1, t2);
    }

    public static final Object invoke$2(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object curValue, Object newValue) {
        Intrinsics.checkNotNullParameter(curValue, "curValue");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        if (Intrinsics.areEqual(curValue, newValue)) {
            return null;
        }
        return newValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        SimpleDraweeView view = (SimpleDraweeView) obj;
        String url = (String) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        ImageLoader.LJIILL(view, url);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        boolean z;
        ClearScreenEvent t1 = (ClearScreenEvent) obj;
        ClearScreenEvent t2 = (ClearScreenEvent) obj2;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Intrinsics.checkNotNullParameter(t2, "t2");
        if (t1.cleared == t2.cleared) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        LoadState loadState = (LoadState) obj;
        LoadState loadState2 = (LoadState) obj2;
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        Intrinsics.checkNotNullParameter(loadState2, "loadState2");
        if (loadState2.getValue() > loadState.getValue()) {
            C1633706Lc.LJ(loadState, loadState2, true);
            return loadState2;
        }
        C1633706Lc.LJ(loadState, loadState2, false);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        Optional curValue = (Optional) obj;
        Optional newValue = (Optional) obj2;
        Intrinsics.checkNotNullParameter(curValue, "curValue");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        Object objLIZ = newValue.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reload event send: ");
        sb.append(objLIZ);
        C1633706Lc.LIZIZ(StringBuilderCache.release(sb));
        return newValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        int i;
        AbstractC1938307bm info;
        AbstractC1938307bm info2;
        InterfaceC1940407c7 interfaceC1940407c7 = (InterfaceC1940407c7) obj;
        InterfaceC1940407c7 interfaceC1940407c72 = (InterfaceC1940407c7) obj2;
        int i2 = 0;
        if (interfaceC1940407c72 != null && (info2 = interfaceC1940407c72.getInfo()) != null) {
            i = info2.LIZ;
        } else {
            i = 0;
        }
        if (interfaceC1940407c7 != null && (info = interfaceC1940407c7.getInfo()) != null) {
            i2 = info.LIZ;
        }
        return Integer.valueOf(i - i2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        Optional curValue = (Optional) obj;
        Optional newValue = (Optional) obj2;
        Intrinsics.checkNotNullParameter(curValue, "curValue");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        Object objLIZ = newValue.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide event send: ");
        sb.append(objLIZ);
        C1633706Lc.LIZIZ(StringBuilderCache.release(sb));
        return newValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS416S0000000_3 aFLambdaS416S0000000_3, Object obj, Object obj2) {
        String userId;
        C06XK c06xkProvideVSPlayerViewControlService;
        InterfaceC969610bEK<Boolean> interfaceC969610bEKZk1;
        List<String> urls;
        String uri;
        List<String> urls2;
        String strReplace$default;
        View rootView = (View) obj;
        final C1567205y7 layerContext = (C1567205y7) obj2;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Room roomLJIJ = C1618306Fe.LJIJ(layerContext);
        if (roomLJIJ == null) {
            return new C1695306dg();
        }
        RoomPlatformComponentsData roomPlatformComponentsData = roomLJIJ.roomPlatformComponentsData;
        if (roomPlatformComponentsData == null) {
            return new C1695306dg();
        }
        InterfaceC970860bGL interfaceC970860bGL = new InterfaceC970860bGL() { // from class: X.06de
            @Override // X.InterfaceC970860bGL
            public final void LIZIZ(String title) {
                RoomPlatformComponentsData roomPlatformComponentsData2;
                RoomTitle roomTitle;
                Intrinsics.checkNotNullParameter(title, "title");
                Room roomLJIJ2 = C1618306Fe.LJIJ(layerContext);
                if (roomLJIJ2 != null && (roomPlatformComponentsData2 = roomLJIJ2.roomPlatformComponentsData) != null && (roomTitle = roomPlatformComponentsData2.getRoomTitle()) != null) {
                    roomTitle.setTitle(title);
                }
            }

            @Override // X.InterfaceC970860bGL
            public final void LIZJ(String introduction) {
                RoomPlatformComponentsData roomPlatformComponentsData2;
                RoomTitle roomTitle;
                Intrinsics.checkNotNullParameter(introduction, "introduction");
                Room roomLJIJ2 = C1618306Fe.LJIJ(layerContext);
                if (roomLJIJ2 != null && (roomPlatformComponentsData2 = roomLJIJ2.roomPlatformComponentsData) != null && (roomTitle = roomPlatformComponentsData2.getRoomTitle()) != null) {
                    roomTitle.setIntroduction(introduction);
                }
            }

            @Override // X.InterfaceC970860bGL
            public final void LIZ(String roomCount, boolean z) {
                RoomPlatformComponentsData roomPlatformComponentsData2;
                RoomViewStats roomCount2;
                Intrinsics.checkNotNullParameter(roomCount, "roomCount");
                Room roomLJIJ2 = C1618306Fe.LJIJ(layerContext);
                if (roomLJIJ2 != null && (roomPlatformComponentsData2 = roomLJIJ2.roomPlatformComponentsData) != null && (roomCount2 = roomPlatformComponentsData2.getRoomCount()) != null) {
                    roomCount2.setDisplayMiddle(roomCount);
                    roomCount2.setHidden(z);
                }
            }
        };
        String strValueOf = String.valueOf(roomLJIJ.getId());
        RoomAvator roomAvator = roomPlatformComponentsData.getRoomAvator();
        if (roomAvator == null || (userId = roomAvator.getUserId()) == null) {
            userId = "";
        }
        C1695306dg c1695306dg = new C1695306dg(strValueOf, userId, C06KL.LIZJ(layerContext.getDataCenter()), interfaceC970860bGL);
        RoomTitle roomTitle = roomPlatformComponentsData.getRoomTitle();
        String uri2 = null;
        if (roomTitle != null) {
            c1695306dg.LJ = roomTitle.getTitle();
            String introduction = roomTitle.getIntroduction();
            if (introduction != null) {
                strReplace$default = StringsKt__StringsJVMKt.replace$default(introduction, "\n", "\n\n", false, 4, (Object) null);
            } else {
                strReplace$default = null;
            }
            c1695306dg.LJFF = strReplace$default;
        }
        RoomAvator roomAvator2 = roomPlatformComponentsData.getRoomAvator();
        if (roomAvator2 != null) {
            c1695306dg.LJIIJ = roomAvator2.getNickName();
            UrlModel urlModel = new UrlModel();
            IImageModel avatar = roomAvator2.getAvatar();
            if (avatar != null) {
                urls = avatar.getUrls();
            } else {
                urls = null;
            }
            urlModel.LIZIZ = urls;
            IImageModel avatar2 = roomAvator2.getAvatar();
            if (avatar2 != null) {
                uri = avatar2.getUri();
            } else {
                uri = null;
            }
            urlModel.LIZ = uri;
            c1695306dg.LJIIIIZZ = urlModel;
            UrlModel urlModel2 = new UrlModel();
            IImageModel authenticationInfo = roomAvator2.getAuthenticationInfo();
            if (authenticationInfo != null) {
                urls2 = authenticationInfo.getUrls();
            } else {
                urls2 = null;
            }
            urlModel2.LIZIZ = urls2;
            IImageModel authenticationInfo2 = roomAvator2.getAuthenticationInfo();
            if (authenticationInfo2 != null) {
                uri2 = authenticationInfo2.getUri();
            }
            urlModel2.LIZ = uri2;
            c1695306dg.LJIIIZ = urlModel2;
            c1695306dg.LJIIJJI = FollowUtil.LIZIZ(Long.valueOf(roomAvator2.getFollowStatus()));
        }
        RoomViewStats roomCount = roomPlatformComponentsData.getRoomCount();
        if (roomCount != null) {
            c1695306dg.LJI = roomCount.getDisplayMiddle();
            c1695306dg.LJII = !roomCount.isHidden();
        }
        Boolean value = new SSettingKey<Boolean>() { // from class: X.04Su
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        c1695306dg.LJIIL = value.booleanValue();
        C970950bGU c970950bGU = RoomBaseContext.g;
        String string = roomLJIJ.toString();
        c970950bGU.getClass();
        RoomBaseContext roomBaseContextLIZ = C970950bGU.LIZ(string);
        if (roomBaseContextLIZ != null && (interfaceC969610bEKZk1 = roomBaseContextLIZ.Zk1()) != null) {
            interfaceC969610bEKZk1.setValue(Boolean.valueOf(C1618306Fe.LJIIJ(layerContext)));
        }
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService == null || (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(layerContext.getDataCenter())) == null) {
            return c1695306dg;
        }
        c06xkProvideVSPlayerViewControlService.LIZLLL(0.0f, rootView, new InterfaceC1668106Yi() { // from class: X.06XF
            @Override // X.InterfaceC1668106Yi
            public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return C1618306Fe.LJII(layerContext);
            }
        }, PlayerViewControl.KEY.LandscapeRoomTitle, PlayerViewControl.Style.HIDE, PlayerViewControl.Type.TOP, true, false, false);
        return c1695306dg;
    }
}

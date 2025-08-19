package kotlin.jvm.internal;

import X.C0M4N;
import X.C0ZPO;
import X.C0ZTR;
import X.C0ZTS;
import X.C1281390jLC;
import X.C1442240nWd;
import X.C1621630sBy;
import X.C1926407Zr;
import X.C1EWD;
import X.C1EWE;
import X.C20841816aL;
import X.C2329561G0p;
import X.C2530509p6;
import X.C916140Zq5;
import X.C916150Zq6;
import X.C932530aGW;
import X.C933170aHY;
import X.C933190aHa;
import X.C933520aI7;
import X.C933530aI8;
import X.C933550aIA;
import X.C946140acT;
import X.C946150acU;
import X.C947180ae9;
import X.C947290aeK;
import X.C948120aff;
import X.C948390ag6;
import X.C948600agR;
import X.C948730age;
import X.C948850agq;
import X.C948920agx;
import X.C949050ahA;
import X.C950340ajF;
import X.C950390ajK;
import X.C955810as4;
import X.InterfaceC500170Jci;
import X.InterfaceC916180Zq9;
import X.InterfaceC933700aIP;
import X.InterfaceC948580agP;
import X.InterfaceC949780aiL;
import Y.AUListenerS0S0100001_1;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.dynamic.RequestKt;
import com.bytedance.android.dynamic.TabItemKey;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.data.CloudCollaborateMember;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.MyLiveCarouselItem;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner;
import com.bytedance.android.live.base.model.user.ProfilePoiInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profile.standard.tag.view.PoiTagItem;
import com.bytedance.android.live.profile.ui.component.descriptioncomponent.ProfileGiftExhibitionComponent;
import com.bytedance.android.live.profile.ui.component.descriptioncomponent.ProfileMyLiveTopRightEntranceComponent;
import com.bytedance.android.live.room.api.view.SimpleIndicatorTextSwitcher2;
import com.bytedance.android.livesdk.interactivity.grouplive.CollaborateWidget;
import com.bytedance.android.livesdkapi.browse.LiveSubscriberJsEvent;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.RxElementImpl;
import com.relax.relaxframework.TapEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.avatarpreview.LiveAvatarPreviewManager;
import com.ss.android.ugc.aweme.feed.anchor.base.LiveReverseExtra;
import com.ss.android.ugc.aweme.feed.anchor.framework.impl.LiveReserveAnchorImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.response.Response;
import com.ss.android.ugc.aweme.xtab.newtab.middleware.LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RequestSourceType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public class ALambdaS100S0400000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S0400000_22(InterfaceC948580agP interfaceC948580agP, InterfaceC948580agP interfaceC948580agP2, C948120aff c948120aff, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1, Function1<? super Function1<? super Boolean, Boolean>, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l0 = interfaceC948580agP;
        this.l1 = interfaceC948580agP2;
        this.l3 = c948120aff;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S0400000_22(C948600agR c948600agR, C948600agR c948600agR2, InterfaceC948580agP interfaceC948580agP, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1, Function1<? super Function1<? super TabItemKey, ? extends TabItemKey>, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l1 = c948600agR;
        this.l0 = c948600agR2;
        this.l2 = interfaceC948580agP;
        this.l3 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0400000_22(PoiTagItem poiTagItem, C1442240nWd c1442240nWd, View view, NewProfileUser newProfileUser, int i) {
        super(1);
        this.$t = i;
        this.l3 = poiTagItem;
        this.l0 = c1442240nWd;
        this.l2 = view;
        this.l1 = newProfileUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S0400000_22(ProfileGiftExhibitionComponent profileGiftExhibitionComponent, ProfileGiftExhibitionComponent profileGiftExhibitionComponent2, List<View> list, List<HSImageView> list2, ProfileGiftExhibitionBanner profileGiftExhibitionBanner) {
        super(1);
        this.$t = profileGiftExhibitionBanner;
        this.l3 = profileGiftExhibitionComponent;
        this.l2 = profileGiftExhibitionComponent2;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S0400000_22(ProfileMyLiveTopRightEntranceComponent profileMyLiveTopRightEntranceComponent, ProfileMyLiveTopRightEntranceComponent profileMyLiveTopRightEntranceComponent2, List<C1926407Zr> list, MyLiveCarouselItem myLiveCarouselItem, NewProfileUser newProfileUser) {
        super(1);
        this.$t = newProfileUser;
        this.l3 = profileMyLiveTopRightEntranceComponent;
        this.l1 = profileMyLiveTopRightEntranceComponent2;
        this.l0 = list;
        this.l2 = myLiveCarouselItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0400000_22(LiveReserveAnchorImpl liveReserveAnchorImpl, VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l3 = liveReserveAnchorImpl;
        this.l2 = videoItemParams;
        this.l0 = commonAnchorBasicInfoStruct;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S0400000_22(ILiveOuterService iLiveOuterService, ILiveOuterService iLiveOuterService2, Context context, Ref.ObjectRef<Uri> objectRef, C1281390jLC c1281390jLC) {
        super(1);
        this.$t = c1281390jLC;
        this.l1 = iLiveOuterService;
        this.l0 = iLiveOuterService2;
        this.l3 = context;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S0400000_22(LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1, LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$12, C0M4N c0m4n, C933520aI7 c933520aI7, Function3<? super RequestSourceType, ? super Boolean, ? super Boolean, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l3 = liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1;
        this.l1 = liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$12;
        this.l0 = c0m4n;
        this.l2 = c933520aI7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S0400000_22(Ref.ObjectRef objectRef, Ref.ObjectRef<InterfaceC949780aiL> objectRef2, C948850agq<Object> c948850agq, Function0<Object> function0, Function0<Integer> function02) {
        super(1);
        this.$t = function02;
        this.l3 = objectRef;
        this.l2 = objectRef2;
        this.l1 = c948850agq;
        this.l0 = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        RxElementImpl rxElementImpl = (RxElementImpl) RelaxFrameworkKt.LJIILIIL(new ALambdaS41S0301000_22(objectRef, (Ref.ObjectRef<InterfaceC949780aiL>) aLambdaS100S0400000_22.l2, (Function2<Object, ? super Integer, ? extends InterfaceC500170Jci>) aLambdaS100S0400000_22.l1, (ArrayList<Object>) iIntValue, 1));
        ArrayList arrayList = (ArrayList) aLambdaS100S0400000_22.l0;
        Object obj2 = objectRef.element;
        Intrinsics.checkNotNull(obj2);
        C948920agx.LJIIJ(new Object[]{obj2, rxElementImpl}, arrayList);
        ((C949050ahA) aLambdaS100S0400000_22.l3).LJ(rxElementImpl);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        C955810as4 it = (C955810as4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SimpleIndicatorTextSwitcher2 simpleIndicatorTextSwitcher2 = ((ProfileMyLiveTopRightEntranceComponent) aLambdaS100S0400000_22.l3).LIZLLL;
        if (simpleIndicatorTextSwitcher2 != null) {
            simpleIndicatorTextSwitcher2.LIZ(RangesKt___RangesKt.coerceAtLeast(((MyLiveCarouselItem) aLambdaS100S0400000_22.l0).carouselInterval, 2L), (List) aLambdaS100S0400000_22.l1, new ALambdaS245S0300000_22((ProfileMyLiveTopRightEntranceComponent) aLambdaS100S0400000_22.l3, (NewProfileUser) aLambdaS100S0400000_22.l2, (MyLiveCarouselItem) aLambdaS100S0400000_22.l0, 10));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS100S0400000_22.l0;
        long j = longRef.element;
        if (j > 1) {
            long j2 = j - 1;
            longRef.element = j2;
            TextView textView = ((CollaborateWidget) aLambdaS100S0400000_22.l3).a;
            if (textView != null) {
                textView.setText(String.valueOf(j2));
            }
        } else {
            ((CollaborateWidget) aLambdaS100S0400000_22.l3).Ig(((CloudCollaborateMember) aLambdaS100S0400000_22.l2).c, (Map) aLambdaS100S0400000_22.l1, null, null, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [T, X.0aiL, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        ?? disposable = (InterfaceC949780aiL) obj;
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        ((Ref.ObjectRef) aLambdaS100S0400000_22.l3).element = disposable;
        return (RxElementImpl) RelaxFrameworkKt.LJJIJIIJI(new ALambdaS296S0300000_22((C948850agq) aLambdaS100S0400000_22.l2, (C948850agq<Object>) aLambdaS100S0400000_22.l1, (Function0<Object>) aLambdaS100S0400000_22.l0, (Function0<Integer>) 67));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        String anchorId;
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS100S0400000_22.l0;
        String str2 = "";
        if (interfaceC948580agP == null || (anchorId = interfaceC948580agP.getAnchorId()) == null) {
            anchorId = "";
        }
        linkedHashMap.put("anchor_id", anchorId);
        String roomIdStr = ((C948120aff) aLambdaS100S0400000_22.l1).LIZIZ.invoke().getRoomIdStr();
        if (roomIdStr != null) {
            str2 = roomIdStr;
        }
        linkedHashMap.put("room_id", str2);
        if (zBooleanValue) {
            str = "hide";
        } else {
            str = "cancle_hide";
        }
        linkedHashMap.put("click_type", str);
        UtilsReportKt.LIZ("livesdk_live_notice_like_click", linkedHashMap);
        ((Function1) aLambdaS100S0400000_22.l3).invoke(new ALambdaS22S0010000_12(zBooleanValue, 1));
        ((Function1) aLambdaS100S0400000_22.l2).invoke(AFLambdaS377S0000000_19.get$arr$(10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        boolean zBooleanValue;
        String str;
        Boolean hideAllHistory;
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) ((Function0) aLambdaS100S0400000_22.l0).invoke();
        if (hTSLiveLiveDynamicDetailsForAnchorData != null && (hideAllHistory = hTSLiveLiveDynamicDetailsForAnchorData.getHideAllHistory()) != null) {
            zBooleanValue = hideAllHistory.booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean z = !zBooleanValue;
        if (z) {
            RequestKt.LIZ(null, new ALambdaS135S0110000_22((C948730age) aLambdaS100S0400000_22.l1, z, 4), true);
        } else {
            RequestKt.LIZIZ(null, new ALambdaS135S0110000_22((C948730age) aLambdaS100S0400000_22.l1, z, 5), true);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("button_name", "clear_history");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("clear_history_status", str);
        UtilsReportKt.LIZIZ("livesdk_live_trend_page_history_manage_panel_click", linkedHashMap, (InterfaceC948580agP) aLambdaS100S0400000_22.l2);
        ((Function0) aLambdaS100S0400000_22.l3).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        ILive live = ((ILiveOuterService) aLambdaS100S0400000_22.l1).getLive();
        Intrinsics.checkNotNull(live);
        live.handleSchema((Context) aLambdaS100S0400000_22.l0, (Uri) ((Ref.ObjectRef) aLambdaS100S0400000_22.l3).element);
        ((ILiveOuterService) aLambdaS100S0400000_22.l1).LLIILZL();
        C2329561G0p.LIZ.LIZLLL((C1281390jLC) aLambdaS100S0400000_22.l2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" adsCommand subscribe in, host=");
        sb.append(((Uri) ((Ref.ObjectRef) aLambdaS100S0400000_22.l3).element).getHost());
        C1EWE.LIZIZ(4, "LiveSchemaUtils", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        long pushStatus;
        String ownerUserIdString;
        User owner;
        FollowInfo followInfo;
        Room room = ((ActionsManager) aLambdaS100S0400000_22.l3).o;
        if (room != null && (owner = room.getOwner()) != null && (followInfo = owner.getFollowInfo()) != null) {
            pushStatus = followInfo.getPushStatus();
        } else {
            pushStatus = 2;
        }
        ((Function1) aLambdaS100S0400000_22.l0).invoke(Long.valueOf(pushStatus));
        ILiveService iLiveService = (ILiveService) aLambdaS100S0400000_22.l1;
        if (iLiveService != null) {
            Room room2 = (Room) aLambdaS100S0400000_22.l2;
            if (room2 == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
                ownerUserIdString = "0";
            }
            iLiveService.logNotificationShow(pushStatus, ownerUserIdString, "long_press");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        RefreshType refreshType;
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C932530aGW.LIZLLL(((LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1) aLambdaS100S0400000_22.l3).LIZ, "doRefresh split feed failed  ", it);
        C0M4N c0m4n = (C0M4N) aLambdaS100S0400000_22.l1;
        C933170aHY c933170aHY = new C933170aHY(new C933190aHa(((LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1) aLambdaS100S0400000_22.l3).LJII, 7), null, null, null, null, 0, null, false, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
        C933520aI7 c933520aI7 = (C933520aI7) aLambdaS100S0400000_22.l0;
        if (c933520aI7 == null || (refreshType = c933520aI7.LIZIZ) == null) {
            refreshType = RefreshType.FULL;
        }
        RequestSourceType requestSourceType = RequestSourceType.SPLIT_FEED;
        c0m4n.wM(new C933530aI8(c933170aHY, refreshType, requestSourceType));
        ((LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1) aLambdaS100S0400000_22.l3).LJII = false;
        C933550aIA c933550aIA = C933550aIA.LIZ;
        C933520aI7 c933520aI72 = (C933520aI7) aLambdaS100S0400000_22.l0;
        c933550aIA.getClass();
        C933550aIA.LIZIZ(c933520aI72, it);
        InterfaceC933700aIP interfaceC933700aIPLIZ = ((LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1) aLambdaS100S0400000_22.l3).LJ().LIZ((C933520aI7) aLambdaS100S0400000_22.l0);
        if (interfaceC933700aIPLIZ != null) {
            interfaceC933700aIPLIZ.LIZJ(it);
        }
        Function3 function3 = (Function3) aLambdaS100S0400000_22.l2;
        Boolean bool = Boolean.TRUE;
        function3.invoke(requestSourceType, bool, bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        C948390ag6 tab = (C948390ag6) obj;
        Intrinsics.checkNotNullParameter(tab, "tab");
        int iLIZLLL = C948920agx.LIZLLL(((C948600agR) aLambdaS100S0400000_22.l1).LIZ.invoke(), new ALambdaS906S0100000_22(tab, 41));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = tab.LIZJ;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("tab_name", str);
        linkedHashMap.put("tab_order", Integer.valueOf(iLIZLLL + 1));
        linkedHashMap.put("switch_type", "click");
        UtilsReportKt.LIZIZ("livesdk_live_trend_page_switch_tab_page", linkedHashMap, (InterfaceC948580agP) aLambdaS100S0400000_22.l0);
        ((Function1) aLambdaS100S0400000_22.l2).invoke(AFLambdaS377S0000000_19.get$arr$(23));
        ((Function1) aLambdaS100S0400000_22.l3).invoke(new ALambdaS906S0100000_22(tab, 40));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        ViewGroup viewGroup;
        Long l = (Long) obj;
        if (l != null && l.longValue() == 0 && (viewGroup = ((CollaborateWidget) aLambdaS100S0400000_22.l3).containerView) != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(viewGroup, true);
        }
        long j = ((C2530509p6) aLambdaS100S0400000_22.l0).d;
        Intrinsics.checkNotNull(l);
        if ((j - l.longValue()) - 1 > 0) {
            TextView textView = ((CollaborateWidget) aLambdaS100S0400000_22.l3).a;
            if (textView != null) {
                textView.setText(String.valueOf((((C2530509p6) aLambdaS100S0400000_22.l0).d - l.longValue()) - 1));
            }
        } else {
            ((CollaborateWidget) aLambdaS100S0400000_22.l3).Ig(((C2530509p6) aLambdaS100S0400000_22.l0).b, (Map) aLambdaS100S0400000_22.l1, ((Room) aLambdaS100S0400000_22.l2).getOwnerUserIdString(), Long.valueOf(((Room) aLambdaS100S0400000_22.l2).getId()), true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        String nickName;
        C916140Zq5 c916140Zq5 = (C916140Zq5) ((Response) obj).data;
        if (c916140Zq5 != null) {
            Room room = (Room) aLambdaS100S0400000_22.l2;
            C916150Zq6 c916150Zq6 = (C916150Zq6) aLambdaS100S0400000_22.l1;
            LiveAvatarPreviewManager liveAvatarPreviewManager = (LiveAvatarPreviewManager) aLambdaS100S0400000_22.l3;
            InterfaceC916180Zq9 interfaceC916180Zq9 = (InterfaceC916180Zq9) aLambdaS100S0400000_22.l0;
            double dLIZJ = c916140Zq5.LIZJ() - c916140Zq5.LIZIZ();
            double dLJ = c916140Zq5.LJ() - c916140Zq5.LIZLLL();
            if (c916140Zq5.LIZ() && dLIZJ > 0.0d && dLJ > 0.0d) {
                C0ZTS c0zts = new C0ZTS(new C0ZPO((float) c916140Zq5.LIZIZ(), (float) c916140Zq5.LIZLLL(), (float) dLIZJ, (float) dLJ), c916150Zq6.LIZJ, false, c916150Zq6.LIZLLL, c916150Zq6.LJ);
                C0ZTR c0ztr = liveAvatarPreviewManager.LIZIZ;
                if (c0ztr != null) {
                    c0ztr.LIZ(room, c0zts, interfaceC916180Zq9);
                }
                if (interfaceC916180Zq9 != null) {
                    interfaceC916180Zq9.onDataReady();
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("illegal room, id: ");
                sb.append(room.getRoomId());
                sb.append(", nickName: ");
                IUser iUserAuthor = room.author();
                if (iUserAuthor != null) {
                    nickName = iUserAuthor.getNickName();
                } else {
                    nickName = null;
                }
                sb.append(nickName);
                sb.append(", liveRoomMode: ");
                sb.append(room.getLiveRoomMode());
                sb.append(", width: ");
                sb.append(dLIZJ);
                sb.append(", height: ");
                sb.append(dLJ);
                sb.append(", this.show=");
                sb.append(c916140Zq5.LIZ());
                C1EWD.LIZJ(5, "LiveAvatarPreviewManager", StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        Object obj2;
        String string;
        String string2;
        LiveSubscriberJsEvent liveSubscriberJsEvent = (LiveSubscriberJsEvent) obj;
        try {
            if (Intrinsics.areEqual("ANCHOR_JS_SUBSCRIBE_EVENT", liveSubscriberJsEvent.LIZ)) {
                Map<String, Object> params = liveSubscriberJsEvent.getParams();
                Long lValueOf = null;
                com.ss.android.ugc.aweme.profile.model.User author = null;
                if (params != null && (obj2 = params.get("appointmentid")) != null && (string = obj2.toString()) != null) {
                    LiveReverseExtra liveReverseExtra = ((LiveReserveAnchorImpl) aLambdaS100S0400000_22.l3).c;
                    if (liveReverseExtra != null) {
                        string2 = Long.valueOf(liveReverseExtra.getAppointmentId()).toString();
                    } else {
                        string2 = null;
                    }
                    if (string.equals(string2)) {
                        Map<String, Object> params2 = liveSubscriberJsEvent.getParams();
                        if (params2 != null && Intrinsics.areEqual(params2.get("is_ordered"), Boolean.TRUE)) {
                            Context context = ((VideoItemParams) aLambdaS100S0400000_22.l2).fragment.getContext();
                            if (context != null) {
                                LiveReserveAnchorImpl liveReserveAnchorImpl = (LiveReserveAnchorImpl) aLambdaS100S0400000_22.l3;
                                Aweme aweme = (Aweme) aLambdaS100S0400000_22.l1;
                                VideoItemParams videoItemParams = (VideoItemParams) aLambdaS100S0400000_22.l2;
                                if (aweme != null) {
                                    author = aweme.getAuthor();
                                }
                                liveReserveAnchorImpl.LIZJ(context, author, videoItemParams);
                            }
                            ((LiveReserveAnchorImpl) aLambdaS100S0400000_22.l3).LIZLLL(1, (VideoItemParams) aLambdaS100S0400000_22.l2, false);
                        } else {
                            Context context2 = ((VideoItemParams) aLambdaS100S0400000_22.l2).fragment.getContext();
                            if (context2 != null) {
                                LiveReserveAnchorImpl liveReserveAnchorImpl2 = (LiveReserveAnchorImpl) aLambdaS100S0400000_22.l3;
                                liveReserveAnchorImpl2.getClass();
                                C20841816aL c20841816aLLLD = LiveOuterService.LLLLLLIL().LLD();
                                LiveReverseExtra liveReverseExtra2 = liveReserveAnchorImpl2.c;
                                if (liveReverseExtra2 != null) {
                                    lValueOf = Long.valueOf(liveReverseExtra2.getAppointmentId());
                                }
                                c20841816aLLLD.LJ(context2, String.valueOf(lValueOf));
                            }
                            ((LiveReserveAnchorImpl) aLambdaS100S0400000_22.l3).LIZLLL(0, (VideoItemParams) aLambdaS100S0400000_22.l2, false);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.im.LiveReserveAnchorImpl$onAnchorClick$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        C946140acT dataModel;
        C946150acU c946150acU;
        C946150acU c946150acU2;
        ToastUtil.centerToast(R.string.__res_0x7f119177);
        PoiTagItem poiTagItem = (PoiTagItem) aLambdaS100S0400000_22.l3;
        C1442240nWd poiInfo = (C1442240nWd) aLambdaS100S0400000_22.l0;
        View view = (View) aLambdaS100S0400000_22.l2;
        NewProfileUser user = (NewProfileUser) aLambdaS100S0400000_22.l1;
        poiTagItem.getClass();
        Intrinsics.checkNotNullParameter(poiInfo, "poiInfo");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(user, "user");
        if (poiInfo.LIZ && poiInfo.LIZJ.length() > 0) {
            boolean z = view instanceof C946150acU;
            String str = null;
            if (z && (c946150acU2 = (C946150acU) view) != null) {
                dataModel = c946150acU2.getDataModel();
            } else {
                dataModel = null;
            }
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1191a5);
            if (dataModel != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJJIII);
                sb.append(user.baseProfileInfo.poiInfo.getCity());
                sb.append(" | ");
                sb.append(poiInfo.LIZIZ);
                dataModel.LIZIZ = StringBuilderCache.release(sb);
            }
            ProfilePoiInfo profilePoiInfo = user.baseProfileInfo.poiInfo;
            if (profilePoiInfo != null) {
                profilePoiInfo.setPoiId(Long.parseLong(poiInfo.LIZJ));
                profilePoiInfo.setPoiIdStr(poiInfo.LIZJ);
                if (dataModel != null) {
                    str = dataModel.LIZIZ;
                }
                profilePoiInfo.setContent(str);
            }
            if (dataModel != null && z && (c946150acU = (C946150acU) view) != null) {
                c946150acU.LIZ(dataModel, user);
            }
        } else {
            ProfilePoiInfo profilePoiInfo2 = user.baseProfileInfo.poiInfo;
            if (profilePoiInfo2 != null) {
                profilePoiInfo2.setPoiId(0L);
                profilePoiInfo2.setPoiIdStr("");
                profilePoiInfo2.setContent("");
            }
            view.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        C955810as4 it = (C955810as4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final ProfileGiftExhibitionComponent profileGiftExhibitionComponent = (ProfileGiftExhibitionComponent) aLambdaS100S0400000_22.l3;
        LinearLayout linearLayout = profileGiftExhibitionComponent.LJIIIZ;
        List list = (List) aLambdaS100S0400000_22.l2;
        final List list2 = (List) aLambdaS100S0400000_22.l1;
        final IImageModel iImageModel = ((ProfileGiftExhibitionBanner) aLambdaS100S0400000_22.l0).lightSweepAnimation;
        profileGiftExhibitionComponent.getClass();
        if (linearLayout != null) {
            float f = 0.0f;
            float fLJIIIIZZ = 0.0f;
            while (list.iterator().hasNext()) {
                fLJIIIIZZ = fLJIIIIZZ + LayoutParamExtensionsKt.LJIIIIZZ((View) r2.next()) + ProfileGiftExhibitionComponent.LJIJ;
            }
            linearLayout.setTranslationX(fLJIIIIZZ);
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            char c = 0;
            int i = 0;
            for (Object obj2 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                float[] fArr = new float[2];
                fArr[c] = f;
                fArr[1] = LayoutParamExtensionsKt.LJIIIIZZ(r13) + ProfileGiftExhibitionComponent.LJIJ;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
                valueAnimatorOfFloat.setDuration(250L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100001_1(linearLayout, 0));
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setDuration(250L);
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((View) obj2, 33));
                animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                if (i != 0) {
                    animatorSet2.setStartDelay(200L);
                }
                arrayList.add(animatorSet2);
                c = 0;
                i = i2;
                f = 0.0f;
            }
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0Bcq
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    IImageModel iImageModel2;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    if (profileGiftExhibitionComponent.LJIILL || (iImageModel2 = iImageModel) == null) {
                        return;
                    }
                    for (HSImageView hSImageView : list2) {
                        if (hSImageView != null) {
                            LayoutParamExtensionsKt.LJIILL(hSImageView, UtilityKotlinExtentionsKt.LJIIJ(iImageModel2.getWidth()));
                            LayoutParamExtensionsKt.LJIIJ(hSImageView, UtilityKotlinExtentionsKt.LJIIJ(iImageModel2.getHeight()));
                            ImageLoader.LJIILLIIL(hSImageView, iImageModel2, null, true);
                        }
                    }
                }
            });
            animatorSet.playSequentially(arrayList);
            animatorSet.start();
            profileGiftExhibitionComponent.LJIILJJIL = animatorSet;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS100S0400000_22 aLambdaS100S0400000_22, Object obj) {
        String secUid;
        TapEvent e = (TapEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = ((WeakReference) aLambdaS100S0400000_22.l2).get();
        objectRef.element = r0;
        if (r0 != 0) {
            C947180ae9 c947180ae9 = ((C947290aeK) r0).LJFF;
            if (c947180ae9 != null) {
                c947180ae9.LJFF("livesdk_live_announce_card_click");
            }
            Pair[] pairArr = new Pair[2];
            User userInvoke = ((C947290aeK) aLambdaS100S0400000_22.l1).LIZ.invoke();
            if (userInvoke == null || (secUid = userInvoke.getSecUid()) == null) {
                secUid = "";
            }
            pairArr[0] = TuplesKt.to("sec_anchor_user_id", secUid);
            pairArr[1] = TuplesKt.to("subscribed", Integer.valueOf(!((Boolean) ((Function0) aLambdaS100S0400000_22.l0).invoke()).booleanValue() ? 1 : 0));
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            C950340ajF.LIZ(new C950390ajK(null, "https://webcast.amemv.com/webcast/user/announcement/subscribe/", "post", TypeIntrinsics.asMutableMap(mapMutableMapOf), null, null, null, null, null, null, null, null), new ALambdaS495S0200000_22((Function1) aLambdaS100S0400000_22.l3, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) objectRef, (Ref.ObjectRef<C947290aeK>) 65));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x016b A[PHI: r9
      0x016b: PHI (r9v1 java.lang.Integer) = (r9v0 java.lang.Integer), (r9v4 java.lang.Integer), (r9v4 java.lang.Integer), (r9v4 java.lang.Integer) binds: [B:56:0x0168, B:28:0x00f7, B:30:0x00fd, B:32:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS100S0400000_22 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS100S0400000_22.invoke$16(kotlin.jvm.internal.ALambdaS100S0400000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S0400000_22(Function0 function0, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function02, InterfaceC948580agP interfaceC948580agP, Function0<Unit> function03, C948730age c948730age) {
        super(1);
        this.$t = c948730age;
        this.l0 = function0;
        this.l2 = function02;
        this.l3 = interfaceC948580agP;
        this.l1 = function03;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S0400000_22(WeakReference weakReference, WeakReference<C947290aeK> weakReference2, C947290aeK c947290aeK, Function0<Boolean> function0, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = weakReference;
        this.l1 = weakReference2;
        this.l0 = c947290aeK;
        this.l3 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0400000_22(Room room, C916150Zq6 c916150Zq6, LiveAvatarPreviewManager liveAvatarPreviewManager, InterfaceC916180Zq9 interfaceC916180Zq9, int i) {
        super(1);
        this.$t = i;
        this.l2 = room;
        this.l1 = c916150Zq6;
        this.l3 = liveAvatarPreviewManager;
        this.l0 = interfaceC916180Zq9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S0400000_22(ArrayList arrayList, ArrayList<Object[]> arrayList2, C949050ahA<Object> c949050ahA, Function2<Object, ? super Integer, ? extends InterfaceC500170Jci> function2, ArrayList<Object> arrayList3) {
        super(1);
        this.$t = arrayList3;
        this.l0 = arrayList;
        this.l3 = arrayList2;
        this.l2 = c949050ahA;
        this.l1 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S0400000_22(Ref.LongRef longRef, Ref.LongRef longRef2, CollaborateWidget collaborateWidget, CloudCollaborateMember cloudCollaborateMember, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l0 = longRef;
        this.l3 = longRef2;
        this.l2 = collaborateWidget;
        this.l1 = cloudCollaborateMember;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S0400000_22(LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1, LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$12, C933520aI7 c933520aI7, C0M4N c0m4n, Function3<? super RequestSourceType, ? super Boolean, ? super Boolean, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l3 = liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1;
        this.l0 = liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$12;
        this.l1 = c933520aI7;
        this.l2 = c0m4n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S0400000_22(ActionsManager actionsManager, ActionsManager actionsManager2, Function1<? super Long, Unit> function1, ILiveService iLiveService, Room room) {
        super(1);
        this.$t = room;
        this.l3 = actionsManager;
        this.l0 = actionsManager2;
        this.l1 = function1;
        this.l2 = iLiveService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S0400000_22(CollaborateWidget collaborateWidget, CollaborateWidget collaborateWidget2, C2530509p6 c2530509p6, Map<String, String> map, Room room) {
        super(1);
        this.$t = room;
        this.l3 = collaborateWidget;
        this.l0 = collaborateWidget2;
        this.l1 = c2530509p6;
        this.l2 = map;
    }
}

package kotlin.jvm.internal;

import X.AbstractC665900PxR;
import X.C0CIO;
import X.C0PVC;
import X.C0PYS;
import X.C0Q85;
import X.C12M5;
import X.C1441490nVQ;
import X.C1441540nVV;
import X.C2359291HGy;
import X.C260980A4n;
import X.C269190Aa2;
import X.C269530Aaa;
import X.C269950AbG;
import X.C307620Buv;
import X.C650040PUx;
import X.C666250Py0;
import X.C670250QAq;
import X.C671310QEs;
import X.C671380QEz;
import X.C941030aUE;
import X.InterfaceC1162704Zy;
import X.InterfaceC666300Py5;
import Y.AConsumerS102S0100000_15;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.audio.VoiceLiveThemeManager;
import com.bytedance.android.live.broadcast.widget.PreviewCustomBgWidget;
import com.bytedance.android.live.broadcast.widget.PreviewFocusWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewInteractSongDataHandler;
import com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewWindowListHelper;
import com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVideoFeedPreview;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.theme.ThemeRedDotUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.CommonLyricDisplayView;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.gl.KtvMvLyricsBitmapCache;
import com.bytedance.android.livesdk.ktvimpl.base.sei.PlayFlag;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvSingChallengeViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomAnchorController;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.message.IMicrophoneItem;
import com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2;
import com.bytedance.android.livesdkapi.depend.message.IUserMicrophoneItem;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.UploadBackgroundResponse;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class ALambdaS119S0101000_15 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0101000_15(int i, CommonLyricDisplayView commonLyricDisplayView, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = commonLyricDisplayView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS119S0101000_15(int i, int i2, Function2<? super List<? extends IVoiceLiveTheme>, ? super Boolean, Unit> function2) {
        super(1);
        this.$t = function2;
        this.i1 = i;
        this.l0 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0101000_15(MultiLinkCommonVideoFeedPreview multiLinkCommonVideoFeedPreview, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = multiLinkCommonVideoFeedPreview;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0101000_15(KtvRoomAnchorController ktvRoomAnchorController, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = ktvRoomAnchorController;
        this.i1 = i;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS119S0101000_15 aLambdaS119S0101000_15, Object obj) {
        ((Number) obj).intValue();
        ((CommonMultiLinkWindowManager) aLambdaS119S0101000_15.l0).LJJJLZIJ(aLambdaS119S0101000_15.i1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS119S0101000_15 aLambdaS119S0101000_15, Object obj) {
        IVoiceLiveTheme iVoiceLiveTheme = ((UploadBackgroundResponse) ((C941030aUE) obj).data).voiceLiveTheme;
        if (iVoiceLiveTheme != null) {
            ((VoiceLiveThemeManager) aLambdaS119S0101000_15.l0).LIZJ(iVoiceLiveTheme, aLambdaS119S0101000_15.i1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addUgcBgTheme.success,");
            sb.append(iVoiceLiveTheme);
            ALogger.d("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS119S0101000_15 aLambdaS119S0101000_15, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestThemeList.failed.bgType:");
        sb.append(aLambdaS119S0101000_15.i1);
        ALogger.i("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb));
        Function2 function2 = (Function2) aLambdaS119S0101000_15.l0;
        if (function2 != null) {
            function2.invoke(null, Boolean.FALSE);
        }
        C671380QEz.LIZLLL(th, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS119S0101000_15 aLambdaS119S0101000_15, Object obj) {
        List<Pair> list = (List) obj;
        ((KtvMvLyricsBitmapCache) aLambdaS119S0101000_15.l0).LJIIJ = false;
        Intrinsics.checkNotNull(list);
        KtvMvLyricsBitmapCache ktvMvLyricsBitmapCache = (KtvMvLyricsBitmapCache) aLambdaS119S0101000_15.l0;
        for (Pair pair : list) {
            ktvMvLyricsBitmapCache.LIZLLL.put(pair.getFirst(), pair.getSecond());
        }
        ((KtvMvLyricsBitmapCache) aLambdaS119S0101000_15.l0).LJIIJJI = (aLambdaS119S0101000_15.i1 + r2.LIZ) - 1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS119S0101000_15 aLambdaS119S0101000_15, Object obj) {
        Throwable th = (Throwable) obj;
        Function2 function2 = (Function2) aLambdaS119S0101000_15.l0;
        if (function2 != null) {
            function2.invoke(null, Boolean.FALSE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestThemeList.failed.bgType:");
        sb.append(aLambdaS119S0101000_15.i1);
        ALogger.i("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb));
        C671380QEz.LIZLLL(th, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS119S0101000_15 aLambdaS119S0101000_15, Object obj) {
        ((PreviewFocusWidget) aLambdaS119S0101000_15.l0).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set exposure: ");
        sb.append(aLambdaS119S0101000_15.i1);
        ALogger.d("PreviewFocusWidget", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS119S0101000_15 aLambdaS119S0101000_15, Object obj) {
        boolean z;
        C0PYS updateRecord = (C0PYS) obj;
        Intrinsics.checkNotNullParameter(updateRecord, "$this$updateRecord");
        if (aLambdaS119S0101000_15.i1 == 0 && ((CommonLyricDisplayView) aLambdaS119S0101000_15.l0).isShown()) {
            z = true;
        } else {
            z = false;
        }
        updateRecord.LIZIZ = Boolean.valueOf(z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS119S0101000_15 aLambdaS119S0101000_15, Object obj) {
        KtvSingChallengeViewModel ktvSingChallengeViewModel = (KtvSingChallengeViewModel) aLambdaS119S0101000_15.l0;
        int i = aLambdaS119S0101000_15.i1;
        ktvSingChallengeViewModel.pl1(4);
        if (i == 2) {
            Disposable disposable = ktvSingChallengeViewModel.e;
            if (disposable != null) {
                disposable.dispose();
            }
        } else if (!KtvSingChallengeViewModel.gl1()) {
            Disposable disposableSubscribe = Observable.timer(8000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(ktvSingChallengeViewModel, 572), 253));
            ktvSingChallengeViewModel.e = disposableSubscribe;
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, ktvSingChallengeViewModel.b);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS119S0101000_15 aLambdaS119S0101000_15, Object obj) throws JSONException {
        MusicPanel musicPanelLIZ;
        JSONObject jSONObjectLIZJ;
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
        KtvPreviewSongsViewModel value;
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
        List<MusicPanel> value2;
        C307620Buv.f.getClass();
        KtvMusic music = null;
        if (C269530Aaa.LIZLLL()) {
            C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
            if (c307620BuvLIZIZ != null && (interfaceC1162704ZyAl1 = c307620BuvLIZIZ.al1()) != null && (value2 = interfaceC1162704ZyAl1.getValue()) != null) {
                musicPanelLIZ = (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) value2);
            } else {
                musicPanelLIZ = null;
            }
        } else {
            musicPanelLIZ = C269950AbG.LIZ(((KtvRoomAnchorController) aLambdaS119S0101000_15.l0).LJIIIIZZ);
        }
        if (((Boolean) KtvSettingHelper.LJJLIIIJLJLI.getValue()).booleanValue()) {
            int i = aLambdaS119S0101000_15.i1;
            if (musicPanelLIZ != null) {
                music = musicPanelLIZ.getMusic();
            }
            jSONObjectLIZJ = C0PVC.LIZJ(i, music, ((KtvRoomAnchorController) aLambdaS119S0101000_15.l0).LJIILLIIL);
        } else {
            int i2 = aLambdaS119S0101000_15.i1;
            MusicPanel musicPanelLIZ2 = C269950AbG.LIZ(((KtvRoomAnchorController) aLambdaS119S0101000_15.l0).LJIIIIZZ);
            if (musicPanelLIZ2 != null) {
                music = musicPanelLIZ2.getMusic();
            }
            jSONObjectLIZJ = C0PVC.LIZJ(i2, music, ((KtvRoomAnchorController) aLambdaS119S0101000_15.l0).LJIILLIIL);
        }
        if (aLambdaS119S0101000_15.i1 == 0) {
            C650040PUx.o.getClass();
            C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
            if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && value.dl1()) {
                jSONObjectLIZJ.put("play_flag", PlayFlag.PREVIEW_SONG.ordinal());
            }
        }
        ((KtvRoomAnchorController) aLambdaS119S0101000_15.l0).LJIILJJIL(jSONObjectLIZJ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS119S0101000_15 aLambdaS119S0101000_15, Object obj) {
        LinkMicRecyclerView recyclerView;
        ?? fixLayoutConfig = (LinkWindowLayoutConfig) obj;
        Intrinsics.checkNotNullParameter(fixLayoutConfig, "fixLayoutConfig");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = fixLayoutConfig;
        ((MultiLinkCommonVideoFeedPreview) aLambdaS119S0101000_15.l0).getClass();
        ((MultiLinkCommonVideoFeedPreview) aLambdaS119S0101000_15.l0).setLayoutConfig((LinkWindowLayoutConfig) objectRef.element);
        final Pair<Integer, Integer> pairLJIJ = ((MultiLinkCommonVideoFeedPreview) aLambdaS119S0101000_15.l0).LJIJ(((LinkWindowLayoutConfig) objectRef.element).LJIILIIL(), ((LinkWindowLayoutConfig) objectRef.element).LJIJJ(), ((MultiLinkCommonVideoFeedPreview) aLambdaS119S0101000_15.l0).getConfigInnerProvider().LJIJJLI(), ((MultiLinkCommonVideoFeedPreview) aLambdaS119S0101000_15.l0).getConfigInnerProvider().getContainerHeight());
        AbstractC665900PxR baseWindowView = ((MultiLinkCommonVideoFeedPreview) aLambdaS119S0101000_15.l0).getBaseWindowView();
        if (baseWindowView != null) {
            baseWindowView.d2((LinkWindowLayoutConfig) objectRef.element, pairLJIJ.getFirst().intValue(), pairLJIJ.getSecond().intValue());
        }
        C666250Py0 c666250Py0 = new C666250Py0(aLambdaS119S0101000_15.i1);
        FeedViewWindowListHelper windowListHelper = ((MultiLinkCommonVideoFeedPreview) aLambdaS119S0101000_15.l0).getWindowListHelper();
        if (windowListHelper != null) {
            windowListHelper.LJIJJLI(c666250Py0, (LinkWindowLayoutConfig) objectRef.element);
        }
        AbstractC665900PxR baseWindowView2 = ((MultiLinkCommonVideoFeedPreview) aLambdaS119S0101000_15.l0).getBaseWindowView();
        if (baseWindowView2 != null && (recyclerView = baseWindowView2.getRecyclerView()) != null) {
            final MultiLinkCommonVideoFeedPreview multiLinkCommonVideoFeedPreview = (MultiLinkCommonVideoFeedPreview) aLambdaS119S0101000_15.l0;
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Q87
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    multiLinkCommonVideoFeedPreview.LJIJJLI(objectRef.element, pairLJIJ.getFirst().intValue(), pairLJIJ.getSecond().intValue());
                }
            });
        } else {
            ((MultiLinkCommonVideoFeedPreview) aLambdaS119S0101000_15.l0).LJIJJLI((LinkWindowLayoutConfig) objectRef.element, pairLJIJ.getFirst().intValue(), pairLJIJ.getSecond().intValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS119S0101000_15 aLambdaS119S0101000_15, Object obj) {
        Object obj2;
        Object obj3;
        VoiceLiveTheme voiceLiveTheme = (VoiceLiveTheme) obj;
        PreviewCustomBgWidget previewCustomBgWidget = (PreviewCustomBgWidget) aLambdaS119S0101000_15.l0;
        int i = aLambdaS119S0101000_15.i1;
        previewCustomBgWidget.getClass();
        boolean zDh = PreviewCustomBgWidget.Dh(i, voiceLiveTheme);
        PreviewCustomBgWidget previewCustomBgWidget2 = (PreviewCustomBgWidget) aLambdaS119S0101000_15.l0;
        previewCustomBgWidget2.v = zDh;
        C1441490nVQ c1441490nVQ = previewCustomBgWidget2.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIILL(zDh, true);
        }
        boolean zBooleanValue = C1441540nVV.LIZ().booleanValue();
        String str = "";
        String str2 = ProfileManager.VERSION;
        if (zBooleanValue) {
            int i2 = aLambdaS119S0101000_15.i1;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            linkedHashMap.put("anchor_id", currentUserIdStr);
            linkedHashMap.put("event_page", "live_take_page");
            if (i2 == 1) {
                obj2 = "ktv";
            } else if (i2 != 2) {
                if (i2 == 5) {
                    obj2 = "live";
                } else if (i2 != 100) {
                    obj2 = "";
                } else {
                    obj2 = "chorus";
                }
            } else if (C671310QEs.LIZ()) {
                obj2 = "party";
            } else {
                obj2 = "radio";
            }
            linkedHashMap.put("function_type", obj2);
            linkedHashMap.put("live_type", "voice_live");
            if (!zDh) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            linkedHashMap.put("if_dot", obj3);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_theme_entrance_show", linkedHashMap, new Object[0]);
        }
        Map<String, String> map = ((PreviewCustomBgWidget) aLambdaS119S0101000_15.l0).A;
        int i3 = aLambdaS119S0101000_15.i1;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (i3 == 1) {
            str = "ktv";
        } else if (i3 != 2) {
            if (i3 == 5) {
                str = "live";
            } else if (i3 == 100) {
                str = "chorus";
            }
        } else if (C671310QEs.LIZ()) {
            str = "party";
        } else {
            str = "radio";
        }
        linkedHashMap2.put("function_type", str);
        if (!zDh) {
            str2 = "0";
        }
        linkedHashMap2.put("if_dot", str2);
        map.putAll(linkedHashMap2);
        PreviewCustomBgWidget previewCustomBgWidget3 = (PreviewCustomBgWidget) aLambdaS119S0101000_15.l0;
        int i4 = aLambdaS119S0101000_15.i1;
        if (voiceLiveTheme == null) {
            previewCustomBgWidget3.getClass();
            voiceLiveTheme = new VoiceLiveTheme();
        }
        previewCustomBgWidget3.w.put(Integer.valueOf(i4), voiceLiveTheme);
        if (!TextUtils.isEmpty(voiceLiveTheme.imageUri)) {
            ThemeRedDotUtilKt.increaseThemeRedDotCount("pre", i4, voiceLiveTheme.imageUri, 1.0d);
        }
        previewCustomBgWidget3.Ch(i4, voiceLiveTheme);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS119S0101000_15 aLambdaS119S0101000_15, Object obj) {
        Long lValueOf;
        LinkmicPlayModeInfo linkmicPlayModeInfo;
        IOrderSingInfoV2 orderSingInfo;
        List<IUserMicrophoneItem> userMicrophoneList;
        String idString;
        int microPhoneNum;
        String idString2;
        LinkmicPlayModeInfo linkmicPlayModeInfo2;
        IOrderSingInfoV2 orderSingInfo2;
        List<IUserMicrophoneItem> userMicrophoneList2;
        LinkmicPlayModeInfo linkmicPlayModeInfo3;
        IOrderSingInfoV2 orderSingInfo3;
        LinkmicPlayModeInfo linkmicPlayModeInfo4;
        IOrderSingInfoV2 orderSingInfo4;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 == null) {
            ((FeedViewInteractSongDataHandler) aLambdaS119S0101000_15.l0).LJII(false);
        } else {
            FeedViewInteractSongDataHandler feedViewInteractSongDataHandler = (FeedViewInteractSongDataHandler) aLambdaS119S0101000_15.l0;
            IPlayModeInfoResponse iPlayModeInfoResponse = (IPlayModeInfoResponse) c12m5.LIZJ;
            if (iPlayModeInfoResponse != null && (linkmicPlayModeInfo4 = iPlayModeInfoResponse.getLinkmicPlayModeInfo()) != null && (orderSingInfo4 = linkmicPlayModeInfo4.getOrderSingInfo()) != null) {
                orderSingInfo4.getMvInfo();
            }
            feedViewInteractSongDataHandler.getClass();
            if (C670250QAq.LJFF(aLambdaS119S0101000_15.i1)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("当前礼物ID");
                IPlayModeInfoResponse iPlayModeInfoResponse2 = (IPlayModeInfoResponse) c12m5.LIZJ;
                if (iPlayModeInfoResponse2 != null && (linkmicPlayModeInfo3 = iPlayModeInfoResponse2.getLinkmicPlayModeInfo()) != null && (orderSingInfo3 = linkmicPlayModeInfo3.getOrderSingInfo()) != null) {
                    lValueOf = Long.valueOf(orderSingInfo3.getGiftId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                ALogger.i("InteractiveSongWidget", StringBuilderCache.release(sb));
                ((FeedViewInteractSongDataHandler) aLambdaS119S0101000_15.l0).LJII(true);
                IPlayModeInfoResponse iPlayModeInfoResponse3 = (IPlayModeInfoResponse) c12m5.LIZJ;
                if (iPlayModeInfoResponse3 != null && (linkmicPlayModeInfo2 = iPlayModeInfoResponse3.getLinkmicPlayModeInfo()) != null && (orderSingInfo2 = linkmicPlayModeInfo2.getOrderSingInfo()) != null && (userMicrophoneList2 = orderSingInfo2.getUserMicrophoneList()) != null) {
                    FeedViewInteractSongDataHandler feedViewInteractSongDataHandler2 = (FeedViewInteractSongDataHandler) aLambdaS119S0101000_15.l0;
                    feedViewInteractSongDataHandler2.getClass();
                    if (feedViewInteractSongDataHandler2.b) {
                        feedViewInteractSongDataHandler2.c = userMicrophoneList2;
                        C0Q85 c0q85LIZJ = feedViewInteractSongDataHandler2.LIZJ(feedViewInteractSongDataHandler2.LJ().LJJLJ());
                        if (c0q85LIZJ.LIZ) {
                            feedViewInteractSongDataHandler2.LJ().LJLIIL(c0q85LIZJ);
                        }
                    }
                }
                IPlayModeInfoResponse iPlayModeInfoResponse4 = (IPlayModeInfoResponse) c12m5.LIZJ;
                if (iPlayModeInfoResponse4 != null && (linkmicPlayModeInfo = iPlayModeInfoResponse4.getLinkmicPlayModeInfo()) != null && (orderSingInfo = linkmicPlayModeInfo.getOrderSingInfo()) != null && (userMicrophoneList = orderSingInfo.getUserMicrophoneList()) != null) {
                    FeedViewInteractSongDataHandler feedViewInteractSongDataHandler3 = (FeedViewInteractSongDataHandler) aLambdaS119S0101000_15.l0;
                    for (IUserMicrophoneItem iUserMicrophoneItem : userMicrophoneList) {
                        IBaseUser orderUser = iUserMicrophoneItem.getOrderUser();
                        if (orderUser != null) {
                            idString = orderUser.getIdString();
                        } else {
                            idString = null;
                        }
                        IMicrophoneItem iMicrophoneItemLIZ = C260980A4n.LIZ(iUserMicrophoneItem.getMicrophoneList());
                        if (iMicrophoneItemLIZ != null) {
                            microPhoneNum = iMicrophoneItemLIZ.getMicroPhoneNum();
                        } else {
                            microPhoneNum = 0;
                        }
                        C0CIO c0cio = new C0CIO(idString, microPhoneNum, null, null, null, 28);
                        InterfaceC666300Py5 interfaceC666300Py5LJ = feedViewInteractSongDataHandler3.LJ();
                        IBaseUser orderUser2 = iUserMicrophoneItem.getOrderUser();
                        if (orderUser2 == null || (idString2 = orderUser2.getIdString()) == null) {
                            idString2 = "";
                        }
                        interfaceC666300Py5LJ.LJLJJI(idString2, c0cio);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS119S0101000_15 r22, java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 709
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS119S0101000_15.invoke$6(kotlin.jvm.internal.ALambdaS119S0101000_15, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0101000_15(PreviewFocusWidget previewFocusWidget, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = previewFocusWidget;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0101000_15(VoiceLiveThemeManager voiceLiveThemeManager, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = voiceLiveThemeManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0101000_15(FeedViewInteractSongDataHandler feedViewInteractSongDataHandler, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = feedViewInteractSongDataHandler;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0101000_15(PreviewCustomBgWidget previewCustomBgWidget, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = previewCustomBgWidget;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0101000_15(CommonMultiLinkWindowManager commonMultiLinkWindowManager, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = commonMultiLinkWindowManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0101000_15(KtvMvLyricsBitmapCache ktvMvLyricsBitmapCache, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = ktvMvLyricsBitmapCache;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0101000_15(KtvSingChallengeViewModel ktvSingChallengeViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = ktvSingChallengeViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS119S0101000_15(Function2 function2, Function2<? super List<? extends IVoiceLiveTheme>, ? super Boolean, Unit> function22, int i) {
        super(1);
        this.$t = i;
        this.l0 = function2;
        this.i1 = function22;
    }
}

package kotlin.jvm.internal;

import X.C04DF;
import X.C0P1L;
import X.C0P1M;
import X.C0P1O;
import X.C0P1Y;
import X.C0P20;
import X.C0P2V;
import X.C0P9S;
import X.C0PR0;
import X.C0PR1;
import X.C0PSC;
import X.C0PVZ;
import X.C0PW9;
import X.C0PWP;
import X.C268450AXg;
import X.C309360Bxj;
import X.C642180P0r;
import X.C651350PZy;
import X.C651380Pa1;
import X.C651400Pa3;
import X.C651420Pa5;
import X.C652520Pbr;
import X.C653560PdX;
import X.C655520Pgh;
import X.C660000Pnv;
import X.InterfaceC1591810rPs;
import X.InterfaceC316300CLh;
import X.InterfaceC642710P2s;
import X.InterfaceC642720P2t;
import X.InterfaceC650650PXg;
import X.InterfaceC651360PZz;
import X.InterfaceC654820PfZ;
import X.InterfaceC657690PkC;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.model.bean.ChallengeChangeType;
import com.bytedance.android.live.ktv.common.model.bean.SwitchStatus;
import com.bytedance.android.live.ktv.common.ordersong.feedback.KtvMusicFeedbackDialog;
import com.bytedance.android.live.soloktv.activity.SoloKtvTemplateActivity;
import com.bytedance.android.live.soloktv.controller.PlayRecordHandler;
import com.bytedance.android.live.soloktv.floatwindow.SaveProgressFloatWindowManager;
import com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager;
import com.bytedance.android.live.soloktv.viewmodel.SoloKtvEditViewModel;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.MineFirstLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.OrderedFirstLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.PlayListContainerView;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.CloseChallengeType;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.KSongSettingDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.SwitchItemType;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvViewModel;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvWidget;
import com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.dialog.RTChorusFirstLevelTabManager;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiRecorderCallbackRegistry;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.live.livelink.kmp.impl.core.instance.AndroidClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.tabs.TabLayout;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.type.MediaStreamType;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;

/* loaded from: classes8.dex */
public class ALambdaS1002S0100000_15 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1002S0100000_15(C0P1L c0p1l, int i) {
        super(3);
        this.$t = i;
        this.l0 = c0p1l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1002S0100000_15(KtvMusicFeedbackDialog ktvMusicFeedbackDialog, int i) {
        super(3);
        this.$t = i;
        this.l0 = ktvMusicFeedbackDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1002S0100000_15(PlayRecordHandler playRecordHandler, int i) {
        super(3);
        this.$t = i;
        this.l0 = playRecordHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1002S0100000_15(BaseFirstLevelTabManager baseFirstLevelTabManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = baseFirstLevelTabManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1002S0100000_15(KSongSettingDialog kSongSettingDialog, int i) {
        super(3);
        this.$t = i;
        this.l0 = kSongSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1002S0100000_15(RTChorusFirstLevelTabManager rTChorusFirstLevelTabManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = rTChorusFirstLevelTabManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1002S0100000_15(AndroidClient androidClient, int i) {
        super(3);
        this.$t = i;
        this.l0 = androidClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1002S0100000_15(ObservableEmitter observableEmitter, ObservableEmitter<Boolean> observableEmitter2) {
        super(3);
        this.$t = observableEmitter2;
        this.l0 = observableEmitter;
    }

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
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            case 16:
                return invoke$16(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2, obj3);
            case 18:
                return invoke$18(this, obj, obj2, obj3);
            case 19:
                return invoke$19(this, obj, obj2, obj3);
            case 20:
                return invoke$20(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1002S0100000_15(SaveProgressFloatWindowManager saveProgressFloatWindowManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = saveProgressFloatWindowManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1002S0100000_15(KtvMvViewModel ktvMvViewModel, int i) {
        super(3);
        this.$t = i;
        this.l0 = ktvMvViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1002S0100000_15(KtvStageWidget ktvStageWidget, int i) {
        super(3);
        this.$t = i;
        this.l0 = ktvStageWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1002S0100000_15(SoloKtvTemplateActivity soloKtvTemplateActivity, int i) {
        super(3);
        this.$t = i;
        this.l0 = soloKtvTemplateActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1002S0100000_15(MineFirstLevelTabFragment mineFirstLevelTabFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = mineFirstLevelTabFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1002S0100000_15(OrderedFirstLevelTabFragment orderedFirstLevelTabFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = orderedFirstLevelTabFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1002S0100000_15(BizApiRecorderCallbackRegistry bizApiRecorderCallbackRegistry, int i) {
        super(3);
        this.$t = i;
        this.l0 = bizApiRecorderCallbackRegistry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1002S0100000_15(MvPlayController mvPlayController, int i) {
        super(3);
        this.$t = i;
        this.l0 = mvPlayController;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        ((Boolean) obj).booleanValue();
        ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        ((KtvMusicFeedbackDialog) aLambdaS1002S0100000_15.l0).checkSubmitEnable();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        Long l = (Long) obj2;
        String str2 = (String) obj3;
        Function5<? super String, ? super Long, ? super String, ? super String, ? super Integer, Unit> function5 = ((MvPlayController) aLambdaS1002S0100000_15.l0).LJIIJJI;
        if (function5 != null) {
            function5.invoke(str, l, str2, "fetch video info error", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        Long l = (Long) obj2;
        String str2 = (String) obj3;
        Function3<? super String, ? super Long, ? super String, Boolean> function3 = ((MvPlayController) aLambdaS1002S0100000_15.l0).LJIIL;
        if (function3 != null) {
            return function3.invoke(str, l, str2);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((SaveProgressFloatWindowManager) aLambdaS1002S0100000_15.l0).LIZJ((String) obj2, (String) obj3, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnniX load fail, url=");
        sb.append((String) obj2);
        sb.append(", reason=");
        sb.append((String) obj3);
        ALogger.i("GameHonorEffectWidget", StringBuilderCache.release(sb));
        ((ObservableEmitter) aLambdaS1002S0100000_15.l0).onNext(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) throws Throwable {
        Fragment fragment = (Fragment) obj;
        FrameLayout frameLayout = (FrameLayout) obj2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Context context = ((OrderedFirstLevelTabFragment) aLambdaS1002S0100000_15.l0).getContext();
        if (context != null) {
            OrderedFirstLevelTabFragment orderedFirstLevelTabFragment = (OrderedFirstLevelTabFragment) aLambdaS1002S0100000_15.l0;
            PlayListContainerView playListContainerView = new PlayListContainerView(orderedFirstLevelTabFragment.getCommonOrderSongViewModel(), orderedFirstLevelTabFragment.baseOrderSongViewModel, context);
            playListContainerView.LJIIJJI();
            orderedFirstLevelTabFragment.playListView = playListContainerView;
            if (frameLayout != null) {
                frameLayout.addView(playListContainerView);
            }
            orderedFirstLevelTabFragment.onFirstLevelTabSelectStateChange(KSongOrderSongUtilKt.LJIIIZ(orderedFirstLevelTabFragment.getCommonOrderSongViewModel(), orderedFirstLevelTabFragment.getFirstLevelTab()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        ViewGroup container = (ViewGroup) obj2;
        InterfaceC650650PXg interfaceC650650PXg = (InterfaceC650650PXg) obj3;
        Intrinsics.checkNotNullParameter(container, "container");
        KtvStageWidget ktvStageWidget = (KtvStageWidget) aLambdaS1002S0100000_15.l0;
        Intrinsics.checkNotNull(interfaceC650650PXg, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.mv.IMvRunContext");
        KtvMvWidget ktvMvWidget = new KtvMvWidget(ktvStageWidget, container, (InterfaceC657690PkC) interfaceC650650PXg);
        ((KtvStageWidget) aLambdaS1002S0100000_15.l0).getClass();
        return ktvMvWidget;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String str = (String) obj3;
        Iterator<Function3<Integer, Integer, String, Unit>> it = ((BizApiRecorderCallbackRegistry) aLambdaS1002S0100000_15.l0).LJIIIIZZ.iterator();
        while (it.hasNext()) {
            it.next().invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        C0PW9 c0pw9;
        MusicPanel musicPanel;
        KtvMusic music;
        Long l = (Long) obj2;
        String str = (String) obj3;
        C0PVZ c0pvz = ((KtvMvViewModel) aLambdaS1002S0100000_15.l0).r;
        if (c0pvz instanceof C0PW9) {
            c0pw9 = (C0PW9) c0pvz;
        } else {
            c0pw9 = null;
        }
        boolean z = false;
        if (c0pw9 != null && (musicPanel = c0pw9.LIZIZ) != null && (music = musicPanel.getMusic()) != null) {
            KtvMvViewModel ktvMvViewModel = (KtvMvViewModel) aLambdaS1002S0100000_15.l0;
            long jLJIILIIL = music.LJIILIIL();
            if ((l != null && jLJIILIIL == l.longValue() && Intrinsics.areEqual(str, music.LJJIFFI())) || (music.LJIILIIL() == 0 && Intrinsics.areEqual(str, music.LJJIFFI()))) {
                ktvMvViewModel.o.LIZLLL();
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS1002S0100000_15 r4, java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            X.0AYt r5 = (X.C268840AYt) r5
            java.lang.Number r6 = (java.lang.Number) r6
            r6.intValue()
            java.lang.String r7 = (java.lang.String) r7
            if (r5 != 0) goto L13
            java.lang.String r0 = "get mvInfo fail is null"
            X.C652010Pb2.LIZJ(r0)
        L10:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L13:
            java.lang.String r0 = "startPlayForSinger"
            r5.LJII = r0
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController r0 = (com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController) r0
            kotlin.jvm.functions.Function0<X.0AYr> r0 = r0.LJ
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L4a
            java.lang.Object r1 = r0.invoke()
            X.0AYr r1 = (X.C268820AYr) r1
            if (r1 == 0) goto L4a
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController r0 = (com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController) r0
            r0.getClass()
            boolean r0 = com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController.LIZ(r5, r1)
            if (r0 != 0) goto L4a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkMvInfoValid fail,"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C652010Pb2.LIZJ(r0)
            goto L10
        L4a:
            java.lang.Object r1 = r4.l0
            com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController r1 = (com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController) r1
            java.lang.Integer r0 = r5.LJFF
            boolean r0 = com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController.LJ(r1, r5, r3, r0, r2)
            if (r0 != r2) goto L10
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController r0 = (com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController) r0
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r1 = r0.LJIILL
            if (r1 == 0) goto L10
            java.lang.String r0 = r5.LIZ
            r1.invoke(r0)
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1002S0100000_15.invoke$16(kotlin.jvm.internal.ALambdaS1002S0100000_15, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        boolean z;
        IPlayer iPlayer;
        ArrayList paths = (ArrayList) obj;
        String category = (String) obj2;
        String id = (String) obj3;
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(id, "id");
        ArrayList arrayList = new ArrayList();
        Iterator it = paths.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            C660000Pnv c660000Pnv = new C660000Pnv();
            c660000Pnv.LIZJ(str);
            c660000Pnv.LIZLLL(1);
            arrayList.add(c660000Pnv);
        }
        SoloKtvEditViewModel soloKtvEditViewModel = ((SoloKtvTemplateActivity) aLambdaS1002S0100000_15.l0).j;
        if (soloKtvEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
            soloKtvEditViewModel = null;
        }
        SoloKtvTimelineManager soloKtvTimelineManager = soloKtvEditViewModel.b;
        if (soloKtvTimelineManager == null || (iPlayer = soloKtvTimelineManager.LJIIIZ) == null || !iPlayer.isPlaying()) {
            z = false;
        }
        ((SoloKtvTemplateActivity) aLambdaS1002S0100000_15.l0).c4(category, id, arrayList, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        C0P20 c0p20LIZJ;
        C0P20 c0p20LIZJ2;
        RemoteStreamKey streamKey = (RemoteStreamKey) obj;
        MediaStreamType mediaType = (MediaStreamType) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(streamKey, "streamKey");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        if (zBooleanValue) {
            String str = streamKey.userId;
            Intrinsics.checkNotNullExpressionValue(str, "streamKey.userId");
            if (str.length() > 0) {
                C0P1L c0p1l = (C0P1L) aLambdaS1002S0100000_15.l0;
                if (!c0p1l.LJFF) {
                    InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = c0p1l.LIZ.LJIIIIZZ();
                    if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ2 = interfaceC642710P2sLJIIIIZZ.LIZJ(((C0P1L) aLambdaS1002S0100000_15.l0).LJFF())) != null) {
                        String str2 = streamKey.userId;
                        Intrinsics.checkNotNullExpressionValue(str2, "streamKey.userId");
                        c0p20LIZJ2.LJ(str2, StreamIndex.STREAM_INDEX_SCREEN, mediaType);
                    }
                } else {
                    InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ2 = c0p1l.LIZ.LJIIIIZZ();
                    if (interfaceC642710P2sLJIIIIZZ2 != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ2.LIZJ(((C0P1L) aLambdaS1002S0100000_15.l0).LJFF())) != null) {
                        String str3 = streamKey.userId;
                        Intrinsics.checkNotNullExpressionValue(str3, "streamKey.userId");
                        c0p20LIZJ.LJIILIIL(str3, StreamIndex.STREAM_INDEX_SCREEN, mediaType);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        String str;
        C268450AXg c268450AXgLJIIIZ;
        C268450AXg c268450AXgLJIIL;
        MusicPanel panel = (MusicPanel) obj;
        int iIntValue = ((Number) obj2).intValue();
        String str2 = (String) obj3;
        Intrinsics.checkNotNullParameter(panel, "panel");
        C653560PdX.LIZ.getClass();
        boolean zLIZIZ = true ^ C653560PdX.LIZIZ(panel, true);
        ((PlayRecordHandler) aLambdaS1002S0100000_15.l0).getSoloKtvRecordManager();
        String str3 = null;
        if (zLIZIZ) {
            KtvMusic music = panel.getMusic();
            if (music != null && (c268450AXgLJIIL = music.LJIIL()) != null) {
                str3 = c268450AXgLJIIL.LIZ;
            }
            str = "full_track";
        } else {
            KtvMusic music2 = panel.getMusic();
            if (music2 != null && (c268450AXgLJIIIZ = music2.LJIIIZ()) != null) {
                str3 = c268450AXgLJIIIZ.LIZ;
            }
            str = "accompaniment_track";
        }
        C652520Pbr c652520Pbr = C652520Pbr.LIZ;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        if (str2 != null) {
            str4 = str2;
        }
        c652520Pbr.LJIIIIZZ(panel, str, str3, iIntValue, str4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        String firstLevelTabFragmentName = (String) obj;
        TabLayout tabLayout = (TabLayout) obj2;
        Context context = (Context) obj3;
        Intrinsics.checkNotNullParameter(firstLevelTabFragmentName, "firstLevelTabFragmentName");
        ((BaseFirstLevelTabManager) aLambdaS1002S0100000_15.l0).getClass();
        if (context != null && tabLayout != null) {
            C04DF c04df = new C04DF(context);
            c04df.setTabName(firstLevelTabFragmentName);
            c04df.b.setTextSize(1, 15.0f);
            c04df.D1(C655520Pgh.LIZ(context, c04df.b), "YellowDotView");
            TabLayout.Tab tabNewTab = tabLayout.newTab();
            tabNewTab.setCustomView(c04df);
            tabLayout.addTab(tabNewTab, false);
        }
        BaseFirstLevelTabManager baseFirstLevelTabManager = (BaseFirstLevelTabManager) aLambdaS1002S0100000_15.l0;
        if (baseFirstLevelTabManager.l == null) {
            baseFirstLevelTabManager.l = tabLayout;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        String str;
        int iIntValue = ((Number) obj).intValue();
        HSImageView hSImageView = (HSImageView) obj2;
        List<? extends InterfaceC654820PfZ> firstLevelTabFragmentList = (List) obj3;
        Intrinsics.checkNotNullParameter(firstLevelTabFragmentList, "firstLevelTabFragmentList");
        BaseFirstLevelTabManager baseFirstLevelTabManager = (BaseFirstLevelTabManager) aLambdaS1002S0100000_15.l0;
        baseFirstLevelTabManager.getClass();
        if (baseFirstLevelTabManager.LJI(iIntValue, firstLevelTabFragmentList)) {
            if (hSImageView != null) {
                UtilityKotlinExtentionsKt.LJIL(hSImageView);
            }
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            currentUserIdStr.toString();
            currentUserIdStr.toString();
            int value = firstLevelTabFragmentList.get(iIntValue).getFirstLevelTab().getValue();
            if (value == FirstLevelTab.OrderedSongTab.getValue()) {
                str = "banner_ready";
            } else if (value == FirstLevelTab.OrderSongTab.getValue()) {
                str = "banner_order";
            } else {
                str = "";
            }
            InterfaceC651360PZz interfaceC651360PZz = C651350PZy.LIZ;
            if (interfaceC651360PZz != null) {
                interfaceC651360PZz.LIZJ(currentUserIdStr, str);
            }
        } else if (hSImageView != null) {
            UtilityKotlinExtentionsKt.LJIJI(hSImageView);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        DataCenter dataCenter;
        Fragment fragment = (Fragment) obj;
        FrameLayout frameLayout = (FrameLayout) obj2;
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (frameLayout != null && ((MineFirstLevelTabFragment) aLambdaS1002S0100000_15.l0).isAdded()) {
            MineFirstLevelTabFragment mineFirstLevelTabFragment = (MineFirstLevelTabFragment) aLambdaS1002S0100000_15.l0;
            WidgetManager widgetManagerOf = WidgetManager.of(fragment, view);
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
            if (interfaceC1591810rPsLJIIJ != null) {
                dataCenter = interfaceC1591810rPsLJIIJ.getDataCenter();
            } else {
                dataCenter = null;
            }
            widgetManagerOf.dataCenter = dataCenter;
            mineFirstLevelTabFragment.widgetManager = widgetManagerOf;
            MineFirstLevelTabFragment mineFirstLevelTabFragment2 = (MineFirstLevelTabFragment) aLambdaS1002S0100000_15.l0;
            WidgetManager widgetManager = mineFirstLevelTabFragment2.widgetManager;
            if (widgetManager != null) {
                widgetManager.load((ViewGroup) frameLayout, (Widget) mineFirstLevelTabFragment2.getMKtvDressWidget(), false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        C651420Pa5 c651420Pa5Yc0;
        SwitchItemType type = (SwitchItemType) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        String actionType = (String) obj3;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (type == SwitchItemType.AUDIENCE_SING) {
            ((KSongSettingDialog) aLambdaS1002S0100000_15.l0).updateSettingByType.invoke(type, Boolean.valueOf(zBooleanValue), actionType);
        } else if (type == SwitchItemType.MULTI_CHORUS) {
            C0PR0.d.getClass();
            C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
            if (c0pscLIZIZ != null && (c651420Pa5Yc0 = c0pscLIZIZ.Yc0()) != null) {
                KtvContext.L1.getClass();
                C0PWP.LJI().Bl1().LIZ(new C651400Pa3(c651420Pa5Yc0.LIZJ, c651420Pa5Yc0.LIZLLL, ChallengeChangeType.SWITCH_TURN_OFF, SwitchStatus.CLOSE.getValue(), "ksong_setting_page", "", c651420Pa5Yc0.LJFF, false, CloseChallengeType.MULTI_CHORUS_CONFLICT_CHALLENGE));
            }
            Disposable disposable = ((KSongSettingDialog) aLambdaS1002S0100000_15.l0).closeChallengeDisposable;
            if (disposable == null || disposable.isDisposed()) {
                ((KSongSettingDialog) aLambdaS1002S0100000_15.l0).closeChallengeDisposable = RxBus.LIZJ().LIZIZ(C651380Pa1.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS11S1210000_15((KSongSettingDialog) aLambdaS1002S0100000_15.l0, type, zBooleanValue, actionType, 1), 226));
                CompositeDisposable compositeDisposable = ((KSongSettingDialog) aLambdaS1002S0100000_15.l0).getCompositeDisposable();
                Disposable disposable2 = ((KSongSettingDialog) aLambdaS1002S0100000_15.l0).closeChallengeDisposable;
                Intrinsics.checkNotNull(disposable2);
                compositeDisposable.add(disposable2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS1002S0100000_15 r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            java.lang.Number r3 = (java.lang.Number) r3
            int r1 = r3.intValue()
            java.util.List r4 = (java.util.List) r4
            com.google.android.material.tabs.TabLayout r5 = (com.google.android.material.tabs.TabLayout) r5
            java.lang.String r0 = "firstLevelTabFragmentList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r3 = r2.l0
            com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager r3 = (com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager) r3
            r3.getClass()
            java.lang.Object r0 = r4.get(r1)
            X.0PfZ r0 = (X.InterfaceC654820PfZ) r0
            com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab r0 = r0.getFirstLevelTab()
            int r2 = r0.getValue()
            com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab r1 = com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab.MySongTab
            int r0 = r1.getValue()
            if (r2 != r0) goto L86
            boolean r0 = r3.LJIILJJIL()
            if (r0 == 0) goto L86
            r2 = 0
            if (r5 == 0) goto L8b
            java.util.Map<com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab, java.lang.Integer> r0 = r3.j
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L89
            int r0 = r0.intValue()
        L45:
            com.google.android.material.tabs.TabLayout$Tab r0 = r5.getTabAt(r0)
            if (r0 == 0) goto L8b
            android.view.View r1 = r0.getCustomView()
        L4f:
            boolean r0 = r1 instanceof X.InterfaceC654860Pfd
            if (r0 == 0) goto L5c
            X.0Pfd r1 = (X.InterfaceC654860Pfd) r1
            if (r1 == 0) goto L5c
            r0 = 8
            r1.LLZZLLIL(r0)
        L5c:
            boolean r0 = r3.LJIILJJIL()
            if (r0 == 0) goto L86
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Long> r1 = X.C0C07.LJIIJ
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            X.04Zy r0 = r0.hl1()
            java.lang.Object r0 = r0.getValue()
            r1.getClass()
            X.C289910BHu.LJ(r1, r0)
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            X.04Zy r0 = r0.hl1()
            r0.setValue(r2)
        L86:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L89:
            r0 = -1
            goto L45
        L8b:
            r1 = r2
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1002S0100000_15.invoke$6(kotlin.jvm.internal.ALambdaS1002S0100000_15, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS1002S0100000_15 r8, java.lang.Object r9, java.lang.Object r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1002S0100000_15.invoke$17(kotlin.jvm.internal.ALambdaS1002S0100000_15, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS1002S0100000_15 aLambdaS1002S0100000_15, Object obj, Object obj2, Object obj3) {
        Boolean boolValueOf;
        C642180P0r c642180P0r;
        C642180P0r c642180P0r2;
        boolean z;
        AndroidClient androidClient;
        InterfaceC316300CLh interfaceC316300CLh;
        AndroidClient androidClient2;
        InterfaceC316300CLh interfaceC316300CLh2;
        C0P1O c0p1oLJFF;
        ConcurrentHashMap<String, C642180P0r> concurrentHashMap;
        String interactId = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnVideoFirstFrameRender isSingleMode=");
        C0P1M c0p1mLIZ = ((AndroidClient) aLambdaS1002S0100000_15.l0).LIZ.LIZ();
        Object objLIZJ = null;
        if (c0p1mLIZ != null) {
            boolValueOf = Boolean.valueOf(c0p1mLIZ.LJIIJJI());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" width=");
        sb.append(iIntValue);
        sb.append(" height=");
        sb.append(iIntValue2);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        C0P1Y c0p1yLJIJJ = ((AndroidClient) aLambdaS1002S0100000_15.l0).LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p1oLJFF = c0p1yLJIJJ.LJFF()) != null && (concurrentHashMap = c0p1oLJFF.LJI) != null) {
            c642180P0r = concurrentHashMap.get(interactId);
        } else {
            c642180P0r = null;
        }
        if (c642180P0r instanceof C642180P0r) {
            c642180P0r2 = c642180P0r;
        } else {
            c642180P0r2 = null;
        }
        C0P1M c0p1mLIZ2 = ((AndroidClient) aLambdaS1002S0100000_15.l0).LIZ.LIZ();
        if (c0p1mLIZ2 != null && !c0p1mLIZ2.LJIIJJI()) {
            z = true;
        } else {
            z = false;
        }
        int iLIZ = -1;
        if (z) {
            if (c642180P0r2 == null || (interfaceC316300CLh2 = (androidClient2 = (AndroidClient) aLambdaS1002S0100000_15.l0).LIZIZ) == null) {
                return null;
            }
            Object[] objArr = new Object[5];
            objArr[0] = interactId;
            InterfaceC642720P2t interfaceC642720P2t = c642180P0r2.h;
            if (interfaceC642720P2t != null) {
                objLIZJ = interfaceC642720P2t.getRenderView();
            }
            objArr[1] = objLIZJ;
            C0P2V c0p2vLJI = androidClient2.LIZ.LJI();
            if (c0p2vLJI != null) {
                iLIZ = (int) c0p2vLJI.LIZ(interactId);
            }
            objArr[2] = Integer.valueOf(iLIZ);
            objArr[3] = Integer.valueOf(iIntValue);
            objArr[4] = Integer.valueOf(iIntValue2);
            interfaceC316300CLh2.LJJLJLI(androidClient2, 14, 0L, objArr);
            return Unit.INSTANCE;
        }
        if (c642180P0r2 == null || (interfaceC316300CLh = (androidClient = (AndroidClient) aLambdaS1002S0100000_15.l0).LIZIZ) == null) {
            return null;
        }
        Object[] objArr2 = new Object[5];
        objArr2[0] = interactId;
        InterfaceC642720P2t interfaceC642720P2t2 = c642180P0r2.h;
        if (interfaceC642720P2t2 != null) {
            objLIZJ = interfaceC642720P2t2.LIZJ();
        }
        objArr2[1] = objLIZJ;
        C0P2V c0p2vLJI2 = androidClient.LIZ.LJI();
        if (c0p2vLJI2 != null) {
            iLIZ = (int) c0p2vLJI2.LIZ(interactId);
        }
        objArr2[2] = Integer.valueOf(iLIZ);
        objArr2[3] = Integer.valueOf(iIntValue);
        objArr2[4] = Integer.valueOf(iIntValue2);
        interfaceC316300CLh.LJJLJLI(androidClient, 14, 1L, objArr2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS1002S0100000_15 r7, java.lang.Object r8, java.lang.Object r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1002S0100000_15.invoke$7(kotlin.jvm.internal.ALambdaS1002S0100000_15, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
